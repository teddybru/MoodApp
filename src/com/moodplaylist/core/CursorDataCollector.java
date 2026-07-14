package com.moodplaylist.core;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;


public class CursorDataCollector {
    private final ConcurrentLinkedDeque<CursorPoint> buffer = new ConcurrentLinkedDeque<>();

    private volatile boolean running = true;

    public void run() throws InterruptedException {
        while(running){
            long pollTime = System.currentTimeMillis();
            PointerInfo pointerInfo = MouseInfo.getPointerInfo();
            Point location = pointerInfo.getLocation();
            CursorPoint cursorPoint = new CursorPoint(pollTime,location.x,location.y,false);
            buffer.addLast(cursorPoint);
            Thread.sleep(50);
        }
    }

    public void recordClick(int x, int y){
        long currentTime = System.currentTimeMillis();
        CursorPoint click = new CursorPoint(currentTime,x,y,true);
        buffer.addLast(click);


    }

    public List<CursorPoint> takeSnapshot(long windowMs){
        long snapshotTime = System.currentTimeMillis();
        long cutoffTime = snapshotTime- windowMs;

        ArrayList<CursorPoint> snapshot = new ArrayList<>();

        Iterator<CursorPoint> iterator = buffer.iterator();
        while(iterator.hasNext()){
            CursorPoint p = iterator.next();
            if(p.getTimestamp() < cutoffTime){
                iterator.remove();

            }else if(p.getTimestamp() <= snapshotTime){
                iterator.remove();
                snapshot.add(p);
            }
        }
        return Collections.unmodifiableList(snapshot);
    }
    public void stop(){ //limitation to stop speed. to explain breifly, if polling thread is inactive (for 50 ms) it will not update until 50ms later, when its next cycle happens. New implementaion could come in the form of Thread.interrupt() and then catch InterrupedException in run() to have an immediate exit
        running = false;
    }
}
