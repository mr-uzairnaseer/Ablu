package com.example.whatsapp;

public class CommunityModel {
    public static final int TYPE_NEW_COMMUNITY = 0;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_SUB_ITEM = 2;
    public static final int TYPE_VIEW_ALL = 3;
    public static final int TYPE_DIVIDER = 4;

    private int type;
    private String title;
    private String subtitle;
    private String time;
    private int imageRes;

    // Constructor for Divider / New Community / View All
    public CommunityModel(int type) {
        this.type = type;
    }

    // Constructor for Headers
    public CommunityModel(int type, String title, int imageRes) {
        this.type = type;
        this.title = title;
        this.imageRes = imageRes;
    }

    // Constructor for Sub-Items
    public CommunityModel(int type, String title, String subtitle, String time) {
        this.type = type;
        this.title = title;
        this.subtitle = subtitle;
        this.time = time;
    }

    public int getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getTime() {
        return time;
    }

    public int getImageRes() {
        return imageRes;
    }
}
