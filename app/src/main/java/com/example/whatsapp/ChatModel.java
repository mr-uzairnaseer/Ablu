package com.example.whatsapp;

public class ChatModel {
    private String name;
    private String message;
    private String time;
    private int imageId;

    public ChatModel(String name, String message, String time, int imageId) {
        this.name = name;
        this.message = message;
        this.time = time;
        this.imageId = imageId;
    }

    public String getName() {
        return name;
    }

    public String getMessage() {
        return message;
    }

    public String getTime() {
        return time;
    }

    public int getImageId() {
        return imageId;
    }
}
