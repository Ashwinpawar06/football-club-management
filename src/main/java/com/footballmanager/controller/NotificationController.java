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
        String name = safeValue(clubName);

        if ("Approved".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association approved the club " + name + ".";
            return new NotificationItem("Club Approved", message, "Club Approved", currentTimeLabel(), "#16A34A");
        }

        if ("Rejected".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association rejected the club " + name + ".";
            return new NotificationItem("Club Rejected", message, "Club Rejected", currentTimeLabel(), "#DC2626");
        }

        String message = "Club " + name + " has a new update.";
        return new NotificationItem("Club Update", message, "Club Update", currentTimeLabel(), "#2563EB");
    }

    public static NotificationItem createClubRequestSentNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = "Your club request to " + club + " has been sent. We will notify you once it is reviewed.";
        return new NotificationItem("Club Request Sent", message, "Club Request Sent", currentTimeLabel(), "#2563EB");
    }

    public static NotificationItem createClubRequestApprovedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = "Player " + player + " has been added to " + club + ".";
        return new NotificationItem("Player Request Approved", message, "Player Request Approved", currentTimeLabel(), "#16A34A");
    }

    public static NotificationItem createClubRequestRejectedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = "Player request from " + player + " for " + club + " was rejected.";
        return new NotificationItem("Player Request Rejected", message, "Player Request Rejected", currentTimeLabel(), "#DC2626");
    }

    public static List<NotificationItem> filterPlayerNotifications(List<NotificationItem> notifications) {
        if (notifications == null || notifications.isEmpty()) {
            return new ArrayList<>();
        }

        List<NotificationItem> filtered = new ArrayList<>();
        for (NotificationItem item : notifications) {
            if (item == null) {
                continue;
            }
            String type = item.getType();
            if (type == null) {
                continue;
            }
            String normalizedType = type.trim();
            if ("Club Request Sent".equals(normalizedType)
                    || "Club Request Approved".equals(normalizedType)
                    || "Club Request Rejected".equals(normalizedType)
                    || "JOIN_REQUEST_APPROVED".equals(normalizedType)
                    || "JOIN_REQUEST_REJECTED".equals(normalizedType)) {
                filtered.add(item);
            } else if ("Player Request Approved".equals(normalizedType)) {
                filtered.add(copyWithType(item, "Club Request Approved"));
            } else if ("Player Request Rejected".equals(normalizedType)) {
                filtered.add(copyWithType(item, "Club Request Rejected"));
            }
        }
        return filtered;
    }

    public static List<NotificationItem> filterAssociationNotifications(List<NotificationItem> notifications) {
        if (notifications == null || notifications.isEmpty()) {
            return new ArrayList<>();
        }

        List<NotificationItem> filtered = new ArrayList<>();
        for (NotificationItem item : notifications) {
            if (item == null || item.getType() == null) {
                continue;
            }
            String type = item.getType().trim();
            if (
                    "Club Approved".equals(type) ||
                    "Club Rejected".equals(type) ||
                    "New Player Request".equals(type) ||
                    "New Coach Request".equals(type)
            ) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public static NotificationItem createAssociationRequestStatusNotification(String clubName, String status) {
        String normalizedStatus = status == null ? "Update" : status.trim();
        String name = safeValue(clubName);

        if ("Approved".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association approved the club " + name + ".";
            return new NotificationItem("Club Approved", message, "Club Approved", currentTimeLabel(), "#16A34A");
        }

        if ("Rejected".equalsIgnoreCase(normalizedStatus)) {
            String message = "Association rejected the club " + name + ".";
            return new NotificationItem("Club Rejected", message, "Club Rejected", currentTimeLabel(), "#DC2626");
        }

        String message = "Association updated the club " + name + ".";
        return new NotificationItem("Club Update", message, "Club Update", currentTimeLabel(), "#2563EB");
    }

    public static NotificationItem createPlayerRequestReceivedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = player + " wants to join " + club + ".";
        return new NotificationItem("New Player Request", message, "New Player Request", currentTimeLabel(), "#8B5CF6");
    }

    public static NotificationItem createCoachRequestReceivedNotification(String coachName, String clubName) {
        String coach = safeValue(coachName);
        String club = safeValue(clubName);
        String message = coach + " wants to join or be assigned to " + club + ".";
        return new NotificationItem("New Coach Request", message, "New Coach Request", currentTimeLabel(), "#F59E0B");
    }

    public static NotificationItem createCoachDecisionNotification(String coachName, String clubName, String status) {
        String normalizedStatus = status == null ? "Update" : status.trim();
        String coach = safeValue(coachName);
        String club = safeValue(clubName);

        if ("Approved".equalsIgnoreCase(normalizedStatus)) {
            String message = "Coach " + coach + " has been approved for " + club + ".";
            return new NotificationItem("Coach Approved", message, "Coach Approved", currentTimeLabel(), "#16A34A");
        }

        if ("Rejected".equalsIgnoreCase(normalizedStatus)) {
            String message = "Coach " + coach + " was rejected for " + club + ".";
            return new NotificationItem("Coach Rejected", message, "Coach Rejected", currentTimeLabel(), "#DC2626");
        }

        String message = "Coach " + coach + " has a new update for " + club + ".";
        return new NotificationItem("Coach Update", message, "Coach Update", currentTimeLabel(), "#2563EB");
    }

    public static List<NotificationItem> filterClubNotifications(List<NotificationItem> notifications) {
        if (notifications == null || notifications.isEmpty()) {
            return new ArrayList<>();
        }

        List<NotificationItem> filtered = new ArrayList<>();
        for (NotificationItem item : notifications) {
            if (item == null || item.getType() == null) {
                continue;
            }
            String type = item.getType().trim();
            if (
                    "Club Approved".equals(type) ||
                    "Club Rejected".equals(type) ||
                    "New Player Request".equals(type) ||
                    "Player Request Approved".equals(type) ||
                    "Player Request Rejected".equals(type) ||
                    "New Coach Request".equals(type) ||
                    "Coach Approved".equals(type) ||
                    "Coach Rejected".equals(type) ||
                    "Coach Assigned to Club".equals(type) ||
                    "Coach Request Approved".equals(type) ||
                    "Coach Request Rejected".equals(type) ||
                    "New Player Added".equals(type) ||
                    "Player Removed".equals(type) ||
                    "NEW_TOURNAMENT".equals(type)
            ) {
                filtered.add(item);
            }
        }
        return filtered;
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

    public static NotificationItem createCoachAssignedNotification(String coachName, String clubName) {
        String coach = safeValue(coachName);
        String club = safeValue(clubName);
        String message = "Coach " + coach + " has been assigned to " + club + ".";
        return new NotificationItem("Coach Assigned to Club", message, "Coach Assigned to Club", currentTimeLabel(), "#06B6D4");
    }

    public static NotificationItem createCoachRequestApprovedNotification(String coachName, String clubName) {
        String coach = safeValue(coachName);
        String club = safeValue(clubName);
        String message = "Coach request from " + coach + " for " + club + " has been approved.";
        return new NotificationItem("Coach Request Approved", message, "Coach Request Approved", currentTimeLabel(), "#16A34A");
    }

    public static NotificationItem createCoachRequestRejectedNotification(String coachName, String clubName) {
        String coach = safeValue(coachName);
        String club = safeValue(clubName);
        String message = "Coach request from " + coach + " for " + club + " has been rejected.";
        return new NotificationItem("Coach Request Rejected", message, "Coach Request Rejected", currentTimeLabel(), "#DC2626");
    }

    public static NotificationItem createPlayerAddedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = "Player " + player + " has been added to " + club + ".";
        return new NotificationItem("New Player Added", message, "New Player Added", currentTimeLabel(), "#8B5CF6");
    }

    public static NotificationItem createPlayerRemovedNotification(String playerName, String clubName) {
        String player = safeValue(playerName);
        String club = safeValue(clubName);
        String message = "Player " + player + " has been removed from " + club + ".";
        return new NotificationItem("Player Removed", message, "Player Removed", currentTimeLabel(), "#F97316");
    }

    private static String safeValue(String value) {
        return value == null ? "Unknown" : value.trim().isEmpty() ? "Unknown" : value.trim();
    }

    private static NotificationItem copyWithType(NotificationItem source, String type) {
        return new NotificationItem(
                source.getTitle(),
                source.getMessage(),
                type,
                source.getTime(),
                source.getAccentColor());
    }

    private static String currentTimeLabel() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM d, h:mm a"));
    }
}
