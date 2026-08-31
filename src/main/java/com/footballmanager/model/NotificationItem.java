package com.footballmanager.model;

public class NotificationItem {

    private String title;
    private String message;
    private String type;
    private String time;
    private String accentColor;

    public NotificationItem() {
    }

    public NotificationItem(String title, String message, String type, String time, String accentColor) {
        this.title = title;
        this.message = message;
        this.type = type;
        this.time = time;
        this.accentColor = accentColor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getAccentColor() {
        return accentColor;
    }

    public void setAccentColor(String accentColor) {
        this.accentColor = accentColor;
    }
}
