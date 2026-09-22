package com.footballmanager.model;

import com.google.cloud.Timestamp;

public class NotificationItem {

    private String title;
    private String message;
    private String type;
    private String time;
    private String accentColor;
    private String notificationId;
    private String userId;
    private String clubId;
    private String targetRole;
    private String tournamentId;
    private boolean isRead;
    private Timestamp createdAt;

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
    public String getNotificationId() { return notificationId; }
    public void setNotificationId(String notificationId) { this.notificationId = notificationId; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }
    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }
    public String getTournamentId() { return tournamentId; }
    public void setTournamentId(String tournamentId) { this.tournamentId = tournamentId; }
    public boolean getIsRead() { return isRead; }
    public void setIsRead(boolean read) { isRead = read; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
