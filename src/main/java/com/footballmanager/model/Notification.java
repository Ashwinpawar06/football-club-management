package com.footballmanager.model;

import java.time.LocalDateTime;

/**
 * System and In-App Alert Notification Entity.
 */
public class Notification {

    private int notificationId;
    private int recipientUserId;
    private String title;
    private String message;
    private String category; // TOURNAMENT, TRAINING, PAYMENT, VENUE, ANNOUNCEMENT
    private boolean isRead;
    private LocalDateTime createdAt;

    public Notification() {
        this.category = "ANNOUNCEMENT";
        this.isRead = false;
        this.createdAt = LocalDateTime.now();
    }

    public Notification(int notificationId, int recipientUserId, String title, String message, String category, boolean isRead, LocalDateTime createdAt) {
        this.notificationId = notificationId;
        this.recipientUserId = recipientUserId;
        this.title = title;
        this.message = message;
        this.category = category;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public Notification(String title, String message, String category) {
        this();
        this.title = title;
        this.message = message;
        this.category = category;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public int getRecipientUserId() {
        return recipientUserId;
    }

    public void setRecipientUserId(int recipientUserId) {
        this.recipientUserId = recipientUserId;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return title + ": " + message;
    }
}
