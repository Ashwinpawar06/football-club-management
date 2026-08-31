package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.NotificationItem;

class NotificationControllerTest {

    @Test
    void createClubDecisionNotification_should_build_approved_message() {
        NotificationItem notification = NotificationController.createClubDecisionNotification("City United", "Approved");

        assertNotNull(notification);
        assertEquals("Club Request Update", notification.getTitle());
        assertEquals("Approved", notification.getType());
        assertEquals("Club request for City United has been approved.", notification.getMessage());
    }

    @Test
    void createTournamentDeadlineNotification_should_build_reminder_message() {
        NotificationItem notification = NotificationController.createTournamentDeadlineNotification("Regional Cup", "2026-09-05");

        assertNotNull(notification);
        assertEquals("Tournament Deadline Reminder", notification.getTitle());
        assertEquals("Tournament Deadline", notification.getType());
        assertEquals("Registration for Regional Cup closes on 2026-09-05.", notification.getMessage());
    }

    @Test
    void createVerificationPendingNotification_should_build_pending_message() {
        NotificationItem notification = NotificationController.createVerificationPendingNotification("Alpha FC", "Club");

        assertNotNull(notification);
        assertEquals("Profile Verification Pending", notification.getTitle());
        assertEquals("Verification Pending", notification.getType());
        assertEquals("Alpha FC Club profile is pending verification review.", notification.getMessage());
    }

    @Test
    void createPlayerRequestReceivedNotification_should_build_player_alert() {
        NotificationItem notification = NotificationController.createPlayerRequestReceivedNotification("Marcus Lee", "City United");

        assertNotNull(notification);
        assertEquals("👤 New player request received", notification.getTitle());
        assertEquals("New Player Request", notification.getType());
        assertEquals("Marcus Lee has sent a new player request to City United.", notification.getMessage());
    }

    @Test
    void createCoachRequestReceivedNotification_should_build_coach_alert() {
        NotificationItem notification = NotificationController.createCoachRequestReceivedNotification("Coach Silva", "City United");

        assertNotNull(notification);
        assertEquals("🧑‍🏫 New coach request received", notification.getTitle());
        assertEquals("New Coach Request", notification.getType());
        assertEquals("Coach Silva has sent a new coach request to City United.", notification.getMessage());
    }

    @Test
    void createUpcomingMatchNotification_should_build_match_alert() {
        NotificationItem notification = NotificationController.createUpcomingMatchNotification("Derby Clash", "2026-09-12 18:30");

        assertNotNull(notification);
        assertEquals("📅 Upcoming match", notification.getTitle());
        assertEquals("Upcoming Match", notification.getType());
        assertEquals("Derby Clash is scheduled for 2026-09-12 18:30.", notification.getMessage());
    }

    @Test
    void createAssociationAnnouncementNotification_should_build_announcement_alert() {
        NotificationItem notification = NotificationController.createAssociationAnnouncementNotification("Player Transfer Window", "The transfer window opens next Monday.");

        assertNotNull(notification);
        assertEquals("📢 Association announcement", notification.getTitle());
        assertEquals("Association Announcement", notification.getType());
        assertEquals("Player Transfer Window: The transfer window opens next Monday.", notification.getMessage());
    }

    @Test
    void createClubAlertNotification_should_build_important_alert() {
        NotificationItem notification = NotificationController.createClubAlertNotification("Training venue change", "Training has moved to the central stadium.");

        assertNotNull(notification);
        assertEquals("⚠️ Important club alert", notification.getTitle());
        assertEquals("Club Alert", notification.getType());
        assertEquals("Training venue change: Training has moved to the central stadium.", notification.getMessage());
    }
}
