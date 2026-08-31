package com.footballmanager.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class ClubAdminNotifications extends Notifications {

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackCoaches,
            Runnable callBackPlayers,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:25px;" +
                        "-fx-text-fill:white;"
        );

        Label clubName = new Label("Club Admin");
        clubName.setStyle(
                "-fx-font-size:19px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#252531;"
        );

        Label adminPanel = new Label("Admin Panel");
        adminPanel.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, clubName, adminPanel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button coachesButton = createSidebarButton("♧", "Coaches", false, "#EEE5DC");
        Button playersButton = createSidebarButton("⚽", "Players", false, "#EEE5DC");
        Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");
        Button profileButton = createSidebarButton("👤", "Profile", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");
        notificationsButton.setDisable(false);

        com.footballmanager.model.Club approvedClub = new ClubAdminDashboard().findApprovedClub();
        boolean clubApproved = approvedClub != null;
        clubRequestButton.setDisable(clubApproved);
        if (clubApproved) {
            clubRequestButton.setStyle(
                    "-fx-background-color:#94A3B8;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:15px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:12;" +
                            "-fx-padding:0 18 0 18;" +
                            "-fx-cursor:hand;"
            );
        }

        profileButton.setDisable(approvedClub == null);
        if (approvedClub == null) {
            profileButton.setStyle(
                    "-fx-background-color:#94A3B8;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:15px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:12;" +
                            "-fx-padding:0 18 0 18;" +
                            "-fx-cursor:hand;"
            );
        }

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        coachesButton.setOnAction(e -> callBackCoaches.run());
        playersButton.setOnAction(e -> callBackPlayers.run());
        clubRequestButton.setOnAction(e -> {
            if (clubApproved) {
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.INFORMATION,
                        "This club has already been approved. The club request form is locked."
                ).showAndWait();
                return;
            }

            Login.loginStage.setScene(new ClubRequest().getClubRequestScene(callBackDashboard));
        });
        profileButton.setOnAction(e -> {
            if (approvedClub == null) {
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.WARNING,
                        "Club profile is not available until the sports association approves the club request."
                ).showAndWait();
                return;
            }

            Login.loginStage.setScene(new ClubAdminDashboard().buildClubProfileScene(approvedClub));
        });

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, javafx.scene.layout.Priority.ALWAYS);

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setOnAction(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                coachesButton,
                playersButton,
                clubRequestButton,
                profileButton,
                notificationsButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        return buildNotificationsScene(leftPanel, "Updates about your club, player status, and approval activities.");
    }
}
