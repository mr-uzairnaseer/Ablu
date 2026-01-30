package com.example.whatsapp;

public class SettingsItem {
    private int iconRes;
    private String title;
    private String subtitle;

    public SettingsItem(int iconRes, String title, String subtitle) {
        this.iconRes = iconRes;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getIconRes() {
        return iconRes;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
