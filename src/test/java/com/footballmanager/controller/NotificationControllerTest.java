package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.NotificationItem;

public class NotificationControllerTest {

    @Test
    public void playerNotificationsOnlyIncludesClubRequestStatuses() {
        NotificationItem sent = NotificationController.createClubRequestSentNotification("Alex", "Harbor FC");
        NotificationItem approved = NotificationController.createClubRequestApprovedNotification("Alex", "Harbor FC");
        NotificationItem rejected = NotificationController.createClubRequestRejectedNotification("Alex", "Harbor FC");
        NotificationItem unrelated = new NotificationItem(
                "Tournament Deadline Reminder",
                "Registration closes soon.",
                "Tournament Deadline",
                "Now",
                "#F59E0B"
        );

        List<NotificationItem> filtered = NotificationController.filterPlayerNotifications(
                Arrays.asList(sent, approved, rejected, unrelated)
        );

        assertEquals(3, filtered.size());
        assertEquals("Club Request Sent", filtered.get(0).getType());
        assertEquals("Club Request Approved", filtered.get(1).getType());
        assertEquals("Club Request Rejected", filtered.get(2).getType());
    }

    @Test
    public void clubNotificationsOnlyIncludesApprovedRejectedAndRequests() {
        List<NotificationItem> items = Arrays.asList(
                NotificationController.createAssociationRequestStatusNotification("City FC", "Approved"),
                NotificationController.createAssociationRequestStatusNotification("City FC", "Rejected"),
                NotificationController.createPlayerRequestReceivedNotification("Alice", "City FC"),
                NotificationController.createClubRequestApprovedNotification("Alice", "City FC"),
                NotificationController.createClubRequestRejectedNotification("Alice", "City FC"),
                NotificationController.createCoachRequestReceivedNotification("Bob", "City FC"),
                NotificationController.createCoachDecisionNotification("Bob", "City FC", "Approved"),
                NotificationController.createCoachDecisionNotification("Bob", "City FC", "Rejected"),
                new NotificationItem("Tournament Deadline Reminder", "Registration closes soon.", "Tournament Deadline", "Now", "#F59E0B")
        );

        List<NotificationItem> filtered = NotificationController.filterClubNotifications(items);

        assertEquals(8, filtered.size());
        assertTrue(filtered.stream().allMatch(notification -> Set.of(
                "Club Approved",
                "Club Rejected",
                "New Player Request",
                "Player Request Approved",
                "Player Request Rejected",
                "New Coach Request",
                "Coach Approved",
                "Coach Rejected"
        ).contains(notification.getType())));
    }

    @Test
    public void associationNotificationsIncludeAssociationStatusAndRequestUpdates() {
        List<NotificationItem> items = Arrays.asList(
                NotificationController.createAssociationRequestStatusNotification("City FC", "Approved"),
                NotificationController.createAssociationRequestStatusNotification("City FC", "Rejected"),
                NotificationController.createPlayerRequestReceivedNotification("Alice", "City FC"),
                NotificationController.createCoachRequestReceivedNotification("Bob", "City FC"),
                new NotificationItem("Tournament Deadline Reminder", "Registration closes soon.", "Tournament Deadline", "Now", "#F59E0B")
        );

        List<NotificationItem> filtered = NotificationController.filterAssociationNotifications(items);

        assertEquals(4, filtered.size());
        assertTrue(filtered.stream().allMatch(notification -> Set.of(
                "Club Approved",
                "Club Rejected",
                "New Player Request",
                "New Coach Request"
        ).contains(notification.getType())));
    }

    @Test
    public void clubNotificationsIncludeNewTournamentAnnouncements() {
        NotificationItem tournament = new NotificationItem(
                "New Tournament: League Cup", "Register your team.", "NEW_TOURNAMENT", "Now", "#8B5CF6");

        List<NotificationItem> filtered = NotificationController.filterClubNotifications(List.of(tournament));

        assertEquals(1, filtered.size());
        assertEquals("NEW_TOURNAMENT", filtered.get(0).getType());
    }
}
