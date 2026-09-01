package com.footballmanager.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import com.footballmanager.dao.NotificationDAO;
import com.footballmanager.model.NotificationItem;

public class NotificationController {

    private static final List<NotificationItem> notifications = new CopyOnWriteArrayList<>();
    private static final NotificationDAO notificationDAO = new NotificationDAO();

    public static synchronized void addNotification(NotificationItem notification) {
        if (notification == null) {
            return;
        }

        notification.setTime(notification.getTime() == null || notification.getTime().isBlank()
                ? currentTimeLabel()
                : notification.getTime());

        notifications.add(0, notification);
        // Persist to Firestore asynchronously / safely
        try {
            new Thread(() -> notificationDAO.saveNotificationItem(notification)).start();
        } catch (Exception ignored) {}
    }

    public static List<NotificationItem> getNotifications() {
        if (notifications.isEmpty()) {
            List<NotificationItem> fromDb = notificationDAO.getNotificationItems();
            if (!fromDb.isEmpty()) {
                notifications.addAll(fromDb);
            }
        }
        return new ArrayList<>(notifications);
    }

    public static NotificationItem createClubDecisionNotification(String clubName, String status) {
        String normalizedStatus = status == null ? "Update" : status.trim();
        String message;
        if ("Approved".equalsIgnoreCase(normalizedStatus)) {
            message = "Club request for " + safeValue(clubName) + " has been approved.";
            return new NotificationItem("Club Request Update", message, "Approved", currentTimeLabel(), "#16A34A");
        }

        if ("Rejected".equalsIgnoreCase(normalizedStatus)) {
            message = "Club request for " + safeValue(clubName) + " has been rejected.";
            return new NotificationItem("Club Request Update", message, "Rejected", currentTimeLabel(), "#DC2626");
        }

        message = "Club request for " + safeValue(clubName) + " has a new update.";
        return new NotificationItem("Club Request Update", message, normalizedStatus, currentTimeLabel(), "#2563EB");
    }

    public static NotificationItem createAssociationRequestStatusNotification(String clubName, String status) {
        String normalizedStatus = status == null ? "Update" : status.trim();
        String name = safeValue(clubName);

        if ("Approved".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association request for " + name + " has been approved.";
            return new NotificationItem("✅ Association request approved", message, "Association Request Approved", currentTimeLabel(), "#16A34A");
        }

        if ("Rejected".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association request for " + name + " has been rejected.";
            return new NotificationItem("❌ Association request rejected", message, "Association Request Rejected", currentTimeLabel(), "#DC2626");
        }

        String message = "Association request for " + name + " has been updated.";
        return new NotificationItem("📣 Association request update", message, "Association Request Update", currentTimeLabel(), "#2563EB");
    }

    public static NotificationItem createPlayerRequestReceivedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = player + " has sent a new player request to " + club + ".";
        return new NotificationItem("👤 New player request received", message, "New Player Request", currentTimeLabel(), "#8B5CF6");
    }

    public static NotificationItem createCoachRequestReceivedNotification(String coachName, String clubName) {
        String coach = safeValue(coachName);
        String club = safeValue(clubName);
        String message = coach + " has sent a new coach request to " + club + ".";
        return new NotificationItem("🧑‍🏫 New coach request received", message, "New Coach Request", currentTimeLabel(), "#F59E0B");
    }

    public static NotificationItem createUpcomingMatchNotification(String matchName, String matchTime) {
        String match = safeValue(matchName);
        String time = safeValue(matchTime);
        String message = match + " is scheduled for " + time + ".";
        return new NotificationItem("📅 Upcoming match", message, "Upcoming Match", currentTimeLabel(), "#3B82F6");
    }

    public static NotificationItem createAssociationAnnouncementNotification(String announcementTitle, String details) {
        String title = safeValue(announcementTitle);
        String detail = safeValue(details);
        String message = title + ": " + detail;
        return new NotificationItem("📢 Association announcement", message, "Association Announcement", currentTimeLabel(), "#0EA5E9");
    }

    public static NotificationItem createClubAlertNotification(String alertTitle, String details) {
        String title = safeValue(alertTitle);
        String detail = safeValue(details);
        String message = title + ": " + detail;
        return new NotificationItem("⚠️ Important club alert", message, "Club Alert", currentTimeLabel(), "#F97316");
    }

    public static NotificationItem createTournamentDeadlineNotification(String tournamentName, String deadlineDate) {
        String name = safeValue(tournamentName);
        String date = safeValue(deadlineDate);
        String message = "Registration for " + name + " closes on " + date + ".";
        return new NotificationItem("Tournament Deadline Reminder", message, "Tournament Deadline", currentTimeLabel(), "#F59E0B");
    }

    public static NotificationItem createVerificationPendingNotification(String targetName, String targetType) {
        String name = safeValue(targetName);
        String type = safeValue(targetType);
        String message = name + " " + type + " profile is pending verification review.";
        return new NotificationItem("Profile Verification Pending", message, "Verification Pending", currentTimeLabel(), "#F59E0B");
    }

    private static String safeValue(String value) {
        return value == null ? "Unknown" : value.trim().isEmpty() ? "Unknown" : value.trim();
    }

    private static String currentTimeLabel() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM d, h:mm a"));
    }
}
