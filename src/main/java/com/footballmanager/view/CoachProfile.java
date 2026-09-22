package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.model.Coach;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class CoachProfile {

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

    public Scene getProfileScene(
            Runnable callBackDashboard,
            Runnable callBackAttendance,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackProfile,
            Runnable callBackLogin,
            Runnable callBackNotifications) {

        BorderPane root = new BorderPane();
        root.setUserData("Profile");
        root.setStyle("-fx-background-color:#FAF8F5;");

        Label logoIcon = new Label("⚽");
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setPrefSize(58, 58);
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
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        Button profileButton = createSidebarButton("👤", "Profile", true, "#EEE5DC");
        profileButton.setDisable(false);
        Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");
        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentButton.setOnAction(e -> callBackTournament.run());
        performanceButton.setOnAction(e -> callBackPerformance.run());
        notificationsButton.setOnAction(e -> callBackNotifications.run());
        profileButton.setOnAction(e -> callBackProfile.run());
        clubRequestButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(new ClubRequest().getClubRequestScene(callBackDashboard)));
        logoutButton.setOnAction(e -> callBackLogin.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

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
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");
        root.setLeft(leftPanel);

        Coach coach = new CoachController().getCoachById(AuthController.getEmail());
        String coachName = coach == null || coach.getCoach() == null || coach.getCoach().isBlank() ? "Coach" : coach.getCoach();
        String status = coach == null || coach.getStatus() == null || coach.getStatus().isBlank() ? "Pending" : coach.getStatus();
        String team = coach == null || coach.getTeam() == null || coach.getTeam().isBlank() ? "Not assigned" : coach.getTeam();
        String specialization = coach == null || coach.getSpecialization() == null || coach.getSpecialization().isBlank() ? "Not assigned" : coach.getSpecialization();
        String club = coach == null || coach.getClubName() == null || coach.getClubName().isBlank() ? "Not assigned" : coach.getClubName();
        String email = coach == null || coach.getEmail() == null || coach.getEmail().isBlank() ? AuthController.getEmail() : coach.getEmail();
        String phone = coach == null || coach.getPhone() == null || coach.getPhone().isBlank() ? "Not provided" : coach.getPhone();

        Label pageTitle = new Label("Coach Profile");
        pageTitle.setStyle("-fx-font-size:32px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label subtitle = new Label("View your personal, club, and team information.");
        subtitle.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5A57;");

        String initial = coachName.isEmpty() ? "C" : coachName.substring(0, 1).toUpperCase();
        Label initialBadge = new Label(initial);
        initialBadge.setPrefWidth(96);
        initialBadge.setPrefHeight(96);
        initialBadge.setAlignment(Pos.CENTER);
        initialBadge.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:48;"
        );

        Label nameLabel = new Label(coachName);
        nameLabel.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label roleLabel = new Label("Team Coach");
        roleLabel.setStyle("-fx-font-size:15px;-fx-text-fill:#5F5A57;");

        Label statusLabel = new Label("Status: " + status);
        statusLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#166534;" +
                "-fx-background-color:#DCFCE7;" +
                "-fx-background-radius:20;" +
                "-fx-padding:8 12 8 12;"
        );

        HBox profileHeader = new HBox(22, initialBadge, new VBox(8, nameLabel, roleLabel, statusLabel));
        profileHeader.setAlignment(Pos.CENTER_LEFT);
        profileHeader.setPadding(new Insets(24));
        profileHeader.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:16;" +
                "-fx-border-radius:16;"
        );

        Label personalTitle = new Label("Personal Information");
        personalTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(24);
        infoGrid.setVgap(20);
        infoGrid.setPadding(new Insets(10, 0, 0, 0));

        addInfoRow(infoGrid, 0, 0, "Coach Name", coachName);
        addInfoRow(infoGrid, 1, 0, "Email", email);
        addInfoRow(infoGrid, 0, 1, "Phone", phone);
        addInfoRow(infoGrid, 1, 1, "Specialization", specialization);
        addInfoRow(infoGrid, 0, 2, "Team", team);
        addInfoRow(infoGrid, 1, 2, "Club", club);
        addInfoRow(infoGrid, 0, 3, "Status", status);

        VBox content = new VBox(22, pageTitle, subtitle, profileHeader, personalTitle, infoGrid);
        content.setPadding(new Insets(25));

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color:#FAF8F5;-fx-padding:0;");
        root.setCenter(scrollPane);

        return new Scene(root, 1440, 850);
    }

    private void addInfoRow(GridPane infoGrid, int col, int row, String labelText, String valueText) {
        VBox fieldBox = new VBox(6);
        fieldBox.setPrefWidth(250);
        fieldBox.setPadding(new Insets(18));
        fieldBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;"
        );

        Label title = new Label(labelText);
        title.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#6B7280;");

        Label value = new Label(valueText == null || valueText.isBlank() ? "Not available" : valueText);
        value.setWrapText(true);
        value.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        fieldBox.getChildren().addAll(title, value);
        infoGrid.add(fieldBox, col, row);
    }
}
