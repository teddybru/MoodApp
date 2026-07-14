package com.moodplaylist.core;

public class CursorPoint {

    private final long timestamp;
    private final int x;


    private final int y;
    private final boolean isClick;

    public CursorPoint(long timestamp, int x, int y, boolean isClick) {
        this.timestamp = timestamp;
        this.x = x;
        this.y = y;
        this.isClick = isClick;
    }



    public int getY() {
        return y;
    }

    public boolean isClick() {
        return isClick;
    }

    public int getX() {
        return x;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public int deltaX(CursorPoint other) {
        return this.x - other.x;
    }

    public int deltaY(CursorPoint other){
        return this.y - other.y;
    }

    public long deltaTime(CursorPoint other){
      return this.timestamp - other.timestamp;
    }
}
