package com.example.crud.dto;

public class RequestInfo {

    private int count;
    private long startTime;

    public RequestInfo(int count, long startTime) {
        this.count = count;
        this.startTime = startTime;
    }

    public int getCount() {
        return count;
    }

    public void increment() {
        count++;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
