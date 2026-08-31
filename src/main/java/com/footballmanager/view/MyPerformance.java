package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.PerformanceController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.PerformanceModel;
import com.footballmanager.model.Playermodel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class MyPerformance {

    private Button createSidebarButton(String icon, String text, boolean active, String hoverColor) {
        Button button = new Button(icon + "   " + text);

        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);

        button.setStyle(
                "-fx-background-color:" + (active ? "#252531" : "transparent") + ";" +
                "-fx-text-fill:" + (active ? "white" : "#34343D") + ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e -> {
            if (!active) {
                button.setStyle(
                        "-fx-background-color:" + hoverColor + ";" +
                        "-fx-text-fill:#252531;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            if (!active) {
                button.setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
                );
            }
        });

        return button;
    }

    private VBox createStatBox(String icon, String title, Label value, String iconBackground, String accentColor) {
        Label iconLabel = new Label(icon);
        iconLabel.setPrefSize(54, 54);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setStyle(
                "-fx-background-color:" + iconBackground + ";" +
                "-fx-background-radius:28;" +
                "-fx-font-size:22px;" +
                "-fx-text-fill:" + accentColor + ";"
        );

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill:#5F5C63;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        value.setStyle(
                "-fx-font-size:29px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        VBox textBox = new VBox(3, titleLabel, value);
        textBox.setAlignment(Pos.CENTER_LEFT);

        HBox top = new HBox(13, iconLabel, textBox);
        top.setAlignment(Pos.CENTER_LEFT);

        Region accentLine = new Region();
        accentLine.setPrefHeight(3);
        accentLine.setMaxWidth(Double.MAX_VALUE);
        accentLine.setStyle(
                "-fx-background-color:" + accentColor + ";" +
                "-fx-background-radius:4;"
        );

        VBox box = new VBox(13, top, accentLine);
        box.setMinHeight(135);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setPadding(new Insets(17, 18, 15, 18));
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:14;"
        );

        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private void styleSection(VBox box) {
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;"
        );
    }

    private Scene scene;

    public Scene getMyPerformanceScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin) {
        return getMyPerformanceScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, () -> {}, () -> {}, () -> {});
    }

    public Scene getMyPerformanceScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance) {
        return getMyPerformanceScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, () -> {}, () -> {});
    }

    public Scene getMyPerformanceScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications) {
        return getMyPerformanceScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, callBackNotifications, () -> {});
    }

    public Scene getMyPerformanceScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications, Runnable callBackTournaments) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

        Playermodel savedPlayer = new PlayerController().getPlayerForLogin(
                AuthController.getLocalId(), AuthController.getEmail());
        String playerName = savedPlayer == null ? null : savedPlayer.getUsername();
        PerformanceModel performance = playerName == null
                ? null
                : new PerformanceController().getPerformance(playerName);

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label playerLabel = new Label("Player");
        playerLabel.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label panelLabel = new Label("Performance Panel");
        panelLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, playerLabel, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button myPerformanceButton = createSidebarButton("▤", "My Performance", true, "#EEE5DC");
        Button attendanceButton = createSidebarButton("☰", "Attendance", false, "#EEE5DC");
        Button tournamentsButton = createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        Button profileButton = createSidebarButton("◉", "Profile", false, "#EEE5DC");
        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setStyle(
                "-fx-background-color:#F1DDD4;" +
                "-fx-text-fill:#34343D;" +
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
                "-fx-border-color:#E7C7BF;" +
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
                "-fx-border-color:#E7C7BF;" +
                "-fx-border-width:1;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;"
        ));

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        myPerformanceButton.setOnAction(e -> callBackMyPerformance.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentsButton.setOnAction(e -> callBackTournaments.run());
        notificationsButton.setOnAction(e -> callBackNotifications.run());
        profileButton.setOnAction(e -> callBackProfile.run());
        logoutButton.setOnAction(e -> callBackLogin.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                myPerformanceButton,
                attendanceButton,
                tournamentsButton,
                notificationsButton,
                profileButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");
        root.setLeft(leftPanel);

        Label pageTitle = new Label(playerName == null ? "My Performance" : playerName + " - My Performance");
        pageTitle.setStyle("-fx-font-size:31px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Region titleLine = new Region();
        titleLine.setPrefWidth(64);
        titleLine.setPrefHeight(4);
        titleLine.setStyle("-fx-background-color:#E57B16;-fx-background-radius:3;");

        VBox titleGroup = new VBox(7, pageTitle, titleLine);

        Label subtitle = new Label("View your performance records, match statistics and coach feedback.");
        subtitle.setStyle("-fx-font-size:14px;-fx-text-fill:#66636A;");

        VBox heading = new VBox(8, titleGroup, subtitle);

        Label ratingValue = new Label(performance == null ? "0.0" : String.valueOf(performance.getRating()));
        VBox ratingBox = createStatBox("★", "MATCH RATING", ratingValue, "#FCE7F3", "#E85D75");

        Label fitnessValue = new Label(performance == null ? "Not Rated" : performance.getAttendance());
        VBox fitnessBox = createStatBox("✓", "FITNESS", fitnessValue, "#E2EFE5", "#287C4C");

        Label goalsValue = new Label(performance == null ? "0" : String.valueOf(performance.getGoals()));
        VBox goalsBox = createStatBox("⚽", "GOALS", goalsValue, "#E8F1FF", "#2563EB");

        Label assistsValue = new Label(performance == null ? "0" : String.valueOf(performance.getAssists()));
        VBox assistsBox = createStatBox("🎯", "ASSISTS", assistsValue, "#FBE6D4", "#D97919");

        HBox performanceSummary = new HBox(18, ratingBox, fitnessBox, goalsBox, assistsBox);
        performanceSummary.setMaxWidth(Double.MAX_VALUE);

        Label coachRemarksTitle = new Label("Coach Remarks");
        coachRemarksTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label remarks = new Label(performance == null || performance.getRemarks() == null || performance.getRemarks().trim().isEmpty()
                ? "No remarks yet."
                : performance.getRemarks());
        remarks.setWrapText(true);
        remarks.setStyle("-fx-font-size:15px;-fx-text-fill:#64748B;");

        VBox coachRemarksBox = new VBox(12, coachRemarksTitle, remarks);
        coachRemarksBox.setPadding(new Insets(22));
        coachRemarksBox.setPrefWidth(500);
        coachRemarksBox.setPrefHeight(170);
        styleSection(coachRemarksBox);

        Label recentMatchesTitle = new Label("Recent Matches");
        recentMatchesTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label match1 = new Label(performance == null ? "No performance record yet." : "Latest performance     Rating: " + performance.getRating());
        match1.setStyle("-fx-font-size:15px;-fx-text-fill:#475569;");

        Label match2 = new Label(performance == null ? "" : "Goals: " + performance.getGoals());
        match2.setStyle("-fx-font-size:15px;-fx-text-fill:#475569;");

        Label match3 = new Label(performance == null ? "" : "Assists: " + performance.getAssists());
        match3.setStyle("-fx-font-size:15px;-fx-text-fill:#475569;");

        VBox recentMatchesBox = new VBox(12, recentMatchesTitle, match1, match2, match3);
        recentMatchesBox.setPadding(new Insets(22));
        recentMatchesBox.setPrefWidth(600);
        recentMatchesBox.setPrefHeight(170);
        styleSection(recentMatchesBox);

        HBox lowerSection = new HBox(20, coachRemarksBox, recentMatchesBox);
        lowerSection.setMaxWidth(Double.MAX_VALUE);

        VBox mainContent = new VBox(20, heading, performanceSummary, lowerSection);
        mainContent.setPadding(new Insets(30, 28, 28, 28));
        mainContent.setAlignment(Pos.TOP_LEFT);
        mainContent.setStyle("-fx-background-color:#F8FAFC;");

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color:#F8FAFC;");

        root.setCenter(scrollPane);

        Scene myPerformanceScene = new Scene(root, 1920, 1080);
        Login.loginStage.setMaximized(true);

        scene = myPerformanceScene;
        return scene;
    }
}