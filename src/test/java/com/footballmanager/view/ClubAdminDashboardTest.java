package com.footballmanager.view;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.Club;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

class ClubAdminDashboardTest {

    static {
        try {
            Platform.startup(() -> {
            });
        } catch (IllegalStateException ignored) {
            // Toolkit already started.
        }
    }

    @Test
    void matchesLoggedInAdmin_should_match_by_email_even_when_admin_name_is_different() {
        Club club = new Club();
        club.setClubName("City United");
        club.setAdmin("Alex Manager");
        club.setEmail("clubadmin@example.com");
        club.setStatus("Approved");

        assertTrue(ClubAdminDashboard.matchesLoggedInAdmin(club, "clubadmin@example.com"));
        assertFalse(ClubAdminDashboard.matchesLoggedInAdmin(club, "other@example.com"));
    }

    @Test
    void matchesLoggedInAdmin_should_match_by_admin_name_when_email_is_empty() {
        Club club = new Club();
        club.setClubName("City United");
        club.setAdmin("clubadmin@example.com");
        club.setEmail(null);
        club.setStatus("Approved");

        assertTrue(ClubAdminDashboard.matchesLoggedInAdmin(club, "clubadmin@example.com"));
    }

    @Test
    void buildClubProfileScene_should_enable_profile_and_notifications_actions() {
        Club club = new Club();
        club.setClubName("City United");
        club.setStatus("Approved");

        ClubAdminDashboard dashboard = new ClubAdminDashboard();
        Scene scene = dashboard.buildClubProfileScene(club);
        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        Button profileButton = (Button) leftPanel.getChildren().get(5);
        Button notificationsButton = (Button) leftPanel.getChildren().get(6);

        assertFalse(profileButton.isDisabled());
        assertNotNull(profileButton.getOnAction());
        assertFalse(notificationsButton.isDisabled());
        assertNotNull(notificationsButton.getOnAction());
    }
}
