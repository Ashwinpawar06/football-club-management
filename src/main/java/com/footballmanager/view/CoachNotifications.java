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

public class CoachNotifications extends Notifications {

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackAttendance,
            Runnable callBackLogin) {
        return getNotificationsScene(callBackDashboard, callBackTournament, callBackPerformance, callBackAttendance, callBackLogin, () -> {});
    }

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackAttendance,
            Runnable callBackLogin,
            Runnable callBackProfile) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:25px;" +
                        "-fx-text-fill:white;"
        );

        Label coachTitle = new Label("Coach");
        coachTitle.setStyle(
                "-fx-font-size:19px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#252531;"
        );

        Label panelLabel = new Label("Coach Panel");
        panelLabel.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, coachTitle, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("✓", "Attendance", false, "#EEE5DC");
        Button tournamentButton = createSidebarButton("🏆", "Tournament", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("📈", "Performance", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");
        Button profileButton = createSidebarButton("👤", "Profile", false, "#EEE5DC");
        Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentButton.setOnAction(e -> callBackTournament.run());
        performanceButton.setOnAction(e -> callBackPerformance.run());
        profileButton.setOnAction(e -> callBackProfile.run());
        clubRequestButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(new ClubRequest().getClubRequestScene(callBackDashboard)));
        notificationsButton.setDisable(false);

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label coachAvatar = new Label("C");
        coachAvatar.setPrefSize(48, 48);
        coachAvatar.setAlignment(Pos.CENTER);
        coachAvatar.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label coachName = new Label("Coach");
        coachName.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label coachRole = new Label("Team Coach");
        coachRole.setStyle("-fx-font-size:12px;-fx-text-fill:#77727A;");

        VBox coachDetails = new VBox(3, coachName, coachRole);
        Label coachArrow = new Label("⌄");
        coachArrow.setStyle("-fx-font-size:20px;-fx-text-fill:#252531;");

        Region profileSpacer = new Region();
        HBox.setHgrow(profileSpacer, Priority.ALWAYS);

        HBox coachBox = new HBox(10, coachAvatar, coachDetails, profileSpacer, coachArrow);
        coachBox.setAlignment(Pos.CENTER_LEFT);
        coachBox.setPadding(new Insets(12));
        coachBox.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:#E5DED6;" +
                        "-fx-border-radius:12;"
        );

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setOnAction(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                attendanceButton,
                tournamentButton,
                performanceButton,
                notificationsButton,
                profileButton,
                clubRequestButton,
                sidebarSpacer,
                coachBox,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        return buildNotificationsScene(leftPanel, "Latest training, team, and schedule updates relevant to your coaching role.");
    }
}
