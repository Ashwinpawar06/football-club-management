package com.footballmanager.view;

import com.footballmanager.model.Playerprofilemodel;
import com.footballmanager.model.Playermodel;
import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.PlayerController;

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

public class Profile {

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

    private void styleSection(VBox box) {
        box.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:15;" +
                        "-fx-border-color:#E7E1DB;" +
                        "-fx-border-radius:15;"
        );
    }

    private Scene scene;

    public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin) {
        return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, () -> {}, () -> {}, () -> {});
    }

    public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance) {
        return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, () -> {}, () -> {});
    }

    public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications) {
        return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, callBackNotifications, () -> {});
    }

    public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications, Runnable callBackTournaments) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

        Playermodel savedPlayer = new PlayerController().getPlayerForLogin(
                AuthController.getLocalId(), AuthController.getEmail());
        Playerprofilemodel player = new Playerprofilemodel(
                savedPlayer == null ? "Player" : savedPlayer.getUsername(),
                savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getAge(), "N/A"),
                savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getGender(), "N/A"),
                savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getTeam(), "N/A"),
                savedPlayer == null ? "Pending" : valueOrDefault(savedPlayer.getStatus(), savedPlayer.getRequestStatus())
        );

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

        Label panelLabel = new Label("Profile Panel");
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
        Button myPerformanceButton = createSidebarButton("▤", "My Performance", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("☰", "Attendance", false, "#EEE5DC");
        Button tournamentsButton = createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        Button profileButton = createSidebarButton("◉", "Profile", true, "#EEE5DC");
        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setStyle(
                "-fx-background-color:#F1DDD4;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        );
        logoutButton.setOnMouseEntered(e -> logoutButton.setStyle(
                "-fx-background-color:#EED6CD;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        ));
        logoutButton.setOnMouseExited(e -> logoutButton.setStyle(
                "-fx-background-color:#F1DDD4;" +
                        "-fx-text-fill:#34343D;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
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
        leftPanel.setStyle("-fx-background-color:#F3E9DF;-fx-border-color:transparent;-fx-border-width:0;");

        Label pageTitle = new Label("Player Profile");
        pageTitle.setStyle("-fx-font-size:32px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label subtitle = new Label("View your personal and club information.");
        subtitle.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5C63;");

        Region titleUnderline = new Region();
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMinWidth(0);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setPrefWidth(9999);
        titleUnderline.setStyle("-fx-background-color:#D97706;-fx-background-radius:5;");

        VBox titleBox = new VBox(10, pageTitle, titleUnderline);
        titleBox.setFillWidth(true);
        titleBox.setMinWidth(0);
        titleBox.setMaxWidth(Double.MAX_VALUE);
        titleBox.setPrefWidth(1000);
        VBox.setVgrow(titleUnderline, Priority.ALWAYS);

        VBox header = new VBox(8, titleBox, subtitle);
        header.setFillWidth(true);
        header.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(header, Priority.ALWAYS);

        Label playerInitial = new Label(
                player.getName() == null || player.getName().isEmpty()
                        ? "P"
                        : player.getName().substring(0, 1).toUpperCase()
        );
        playerInitial.setPrefSize(78, 78);
        playerInitial.setAlignment(Pos.CENTER);
        playerInitial.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:30px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:39;" +
                        "-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.18), 6, 0.2, 0, 2);"
        );

        Label playerName = new Label(player.getName());
        playerName.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label categoryLabel = new Label(player.getCategory());
        categoryLabel.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5C63;");

        String statusText = valueOrDefault(player.getStatus(), "Pending");
        String statusColor = statusText.equalsIgnoreCase("active") || statusText.toLowerCase().contains("active")
                ? "#0C8F6A" : statusText.equalsIgnoreCase("pending") || statusText.toLowerCase().contains("pending")
                ? "#D97919" : "#B42318";
        Label statusLabel = new Label("● " + statusText);
        statusLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:" + statusColor + ";");

        VBox profileDetails = new VBox(7, playerName, categoryLabel, statusLabel);

        HBox profileHeaderContent = new HBox(20, playerInitial, profileDetails);
        profileHeaderContent.setAlignment(Pos.CENTER_LEFT);

        VBox profileHeader = new VBox(profileHeaderContent);
        profileHeader.setPadding(new Insets(22));
        profileHeader.setStyle(
                "-fx-background-color:white;" +
                        "-fx-border-color:#E7E1DB;" +
                        "-fx-border-width:1;" +
                        "-fx-background-radius:14;" +
                        "-fx-border-radius:14;" +
                        "-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.06), 8, 0.15, 0, 2);"
        );

        Label personalTitle = new Label("Personal Information");
        personalTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        VBox personalBox = new VBox(18, personalTitle,
                createDetailRow("Player Name", player.getName()),
                createDetailRow("Username", savedPlayer == null ? "N/A" : savedPlayer.getUsername()),
                createDetailRow("Email", savedPlayer == null ? AuthController.getEmail() : savedPlayer.getEmail()),
                createDetailRow("Age", player.getAge()),
                createDetailRow("Gender", player.getGender())
        );
        personalBox.setPadding(new Insets(22));
        personalBox.setPrefWidth(430);
        styleSection(personalBox);

        Label clubTitle = new Label("Club Information");
        clubTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        VBox clubBox = new VBox(18, clubTitle,
                createDetailRow("Category", player.getCategory()),
                createDetailRow("Status", player.getStatus())
        );
        clubBox.setPadding(new Insets(22));
        clubBox.setPrefWidth(430);
        styleSection(clubBox);

        HBox informationBox = new HBox(20, personalBox, clubBox);
        informationBox.setFillHeight(true);
        HBox.setHgrow(personalBox, Priority.ALWAYS);
        HBox.setHgrow(clubBox, Priority.ALWAYS);

        Label accountTitle = new Label("Account Status");
        accountTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label accountText = new Label("Your player account is currently " + valueOrDefault(player.getStatus(), "active") + ".");
        accountText.setStyle("-fx-font-size:15px;-fx-text-fill:#5F5C63;");

        Label accountStatus = new Label("● " + valueOrDefault(player.getStatus(), "ACTIVE").toUpperCase());
        accountStatus.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:" + statusColor + ";");

        VBox accountBox = new VBox(10, accountTitle, accountText, accountStatus);
        accountBox.setPadding(new Insets(22));
        styleSection(accountBox);

        VBox mainBox = new VBox(20, header, profileHeader, informationBox, accountBox);
        mainBox.setPadding(new Insets(25, 30, 30, 30));
        mainBox.setAlignment(Pos.TOP_LEFT);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color:#FAF8F5;-fx-border-color:transparent;");

        root.setLeft(leftPanel);
        root.setCenter(scrollPane);

        Scene profileScene = new Scene(root, 1920, 1080);
        Login.loginStage.setMaximized(true);

        scene = profileScene;
        return scene;
    }

    private VBox createDetailRow(String labelText, String valueText) {
        Label title = new Label(labelText);
        title.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

        Label value = new Label(valueText == null || valueText.trim().isEmpty() ? "N/A" : valueText);
        value.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        VBox box = new VBox(5, title, value);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
}