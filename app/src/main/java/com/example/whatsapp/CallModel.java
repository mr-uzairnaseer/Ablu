package com.example.whatsapp;

public class CallModel {
    public enum CallType {
        INCOMING,
        OUTGOING,
        MISSED
    }

    private String name;
    private String time;
    private int imageId;
    private CallType callType;

    public CallModel(String name, String time, int imageId, CallType callType) {
        this.name = name;
        this.time = time;
        this.imageId = imageId;
        this.callType = callType;
    }

    public String getName() {
        return name;
    }

    public String getTime() {
        return time;
    }

    public int getImageId() {
        return imageId;
    }

    public CallType getCallType() {
        return callType;
    }
}
