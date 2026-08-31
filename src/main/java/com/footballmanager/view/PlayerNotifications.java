package com.footballmanager.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class PlayerNotifications extends Notifications {

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackMyPerformance,
            Runnable callBackAttendance,
            Runnable callBackProfile,
            Runnable callBackLogin) {
        return getNotificationsScene(callBackDashboard, callBackMyPerformance, callBackAttendance, callBackProfile, callBackLogin, () -> {});
    }

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackMyPerformance,
            Runnable callBackAttendance,
            Runnable callBackProfile,
            Runnable callBackLogin,
            Runnable callBackTournaments) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:25px;" +
                        "-fx-text-fill:white;"
        );

        Label playerTitle = new Label("Player");
        playerTitle.setStyle(
                "-fx-font-size:19px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#252531;"
        );

        Label panelLabel = new Label("Player Panel");
        panelLabel.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, playerTitle, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("▤", "My Performance", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("☰", "Attendance", false, "#EEE5DC");
        Button tournamentsButton = createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");
        Button profileButton = createSidebarButton("◉", "Profile", false, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        performanceButton.setOnAction(e -> callBackMyPerformance.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentsButton.setOnAction(e -> callBackTournaments.run());
        profileButton.setOnAction(e -> callBackProfile.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setStyle(
                "-fx-background-color: #F1DDD4;" +
                        "-fx-text-fill: #34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:#E7C7BF;" +
                        "-fx-border-width:1;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        );
        logoutButton.setOnMouseEntered(e -> logoutButton.setStyle(
                "-fx-background-color:#EED6CD;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color: #E7C7BF;" +
                        "-fx-border-width:1;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        ));
        logoutButton.setOnMouseExited(e -> logoutButton.setStyle(
                "-fx-background-color:#F1DDD4;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:  #E7C7BF;" +
                        "-fx-border-width:1;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        ));
        logoutButton.setOnAction(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                performanceButton,
                attendanceButton,
                tournamentsButton,
                notificationsButton,
                profileButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        return buildNotificationsScene(leftPanel, "Collect your latest updates, training reminders, and club notices.");
    }
}
