package com.footballmanager.view;

import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class ClubAdminNotifications extends Notifications {

    @Override
    public Scene getClubAdminNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackCoaches,
            Runnable callBackPlayers,
            Runnable callBackLogin) {

        return buildClubAdminNotificationsScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin);
    }

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackCoaches,
            Runnable callBackPlayers,
            Runnable callBackLogin) {

        return buildClubAdminNotificationsScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin);
    }

    private Scene buildClubAdminNotificationsScene(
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

            com.footballmanager.util.NavigationManager.getInstance().navigate(new ClubRequest().getClubRequestScene(callBackDashboard));
        });
        profileButton.setOnAction(e -> {
            if (approvedClub == null) {
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.WARNING,
                        "Club profile is not available until the sports association approves the club request."
                ).showAndWait();
                return;
            }

            com.footballmanager.util.NavigationManager.getInstance().navigate(new ClubAdminDashboard().buildClubProfileScene(approvedClub));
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
                profileButton,
                notificationsButton,
                clubRequestButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        return buildClubNotificationsScene(leftPanel, "Updates about your club, player status, and approval activities.");
    }

    @Override
    protected Scene buildNotificationsScene(VBox leftPanel, String subtitleText) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#F8F3ED;");
        root.setLeft(leftPanel);

        Label pageTitle = new Label("Notifications");
        pageTitle.setStyle("-fx-font-size:34px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Region titleUnderline = new Region();
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMinWidth(0);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#E88720;-fx-background-radius:5;");

        Label subtitle = new Label(subtitleText);
        subtitle.setStyle("-fx-font-size:15px;-fx-text-fill:#6B6870;");

        VBox headerBox = new VBox(8, pageTitle, titleUnderline, subtitle);
        headerBox.setFillWidth(true);

        List<com.footballmanager.model.NotificationItem> notificationItems =
                com.footballmanager.controller.NotificationController.filterClubNotifications(
                        com.footballmanager.controller.NotificationController.getNotifications()
                );

        Label totalTitle = new Label("TOTAL");
        totalTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#6B6870;");
        Label totalValue = new Label(String.valueOf(notificationItems == null ? 0 : notificationItems.size()));
        totalValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox totalBox = createStatBox("♢", totalTitle, totalValue, "#E88720", "#FCE9D3");

        Label unreadTitle = new Label("UNREAD");
        unreadTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#6B6870;");
        Label unreadValue = new Label(String.valueOf(notificationItems == null ? 0 : Math.max(0, notificationItems.size())));
        unreadValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox unreadBox = createStatBox("◉", unreadTitle, unreadValue, "#56318F", "#EEE4F8");

        Label recentTitle = new Label("RECENT");
        recentTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#6B6870;");
        Label recentValue = new Label(notificationItems == null || notificationItems.isEmpty() ? "0" : "1");
        recentValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox recentBox = createStatBox("✓", recentTitle, recentValue, "#278657", "#DDEFE5");

        HBox statsRow = new HBox(18, totalBox, unreadBox, recentBox);
        HBox.setHgrow(totalBox, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(unreadBox, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(recentBox, javafx.scene.layout.Priority.ALWAYS);

        VBox notificationList = new VBox(18);
        notificationList.setPadding(new Insets(10, 0, 0, 0));

        if (notificationItems == null || notificationItems.isEmpty()) {
            VBox emptyState = createNotificationCard(
                    "No notifications yet",
                    "New updates, reminders, and verification alerts will appear here in real time.",
                    "Now",
                    "#94A3B8"
            );
            notificationList.getChildren().add(emptyState);
        } else {
            for (com.footballmanager.model.NotificationItem item : notificationItems) {
                notificationList.getChildren().add(
                        createNotificationCard(
                                item.getTitle(),
                                item.getMessage(),
                                item.getTime(),
                                item.getAccentColor() == null ? "#2563EB" : item.getAccentColor()
                        )
                );
            }
        }

        VBox content = new VBox(24, headerBox, statsRow, notificationList);
        content.setAlignment(Pos.TOP_LEFT);
        content.setPadding(new Insets(30, 35, 35, 35));

        javafx.scene.control.ScrollPane scrollPane = new javafx.scene.control.ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(javafx.scene.control.ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(javafx.scene.control.ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color:#F8F3ED;");

        root.setCenter(scrollPane);
        return new Scene(root, 1440, 850);
    }

    private Scene buildClubNotificationsScene(VBox leftPanel, String subtitleText) {
        return buildNotificationsScene(leftPanel, subtitleText);
    }
}
