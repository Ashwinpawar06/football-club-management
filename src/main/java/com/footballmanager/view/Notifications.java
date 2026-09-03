package com.footballmanager.view;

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

import java.util.List;

public class Notifications {

    private static final String BG_COLOR = "#F8F3ED";
    private static final String SIDEBAR_COLOR = "#F3E9DF";
    private static final String NAVY = "#252531";
    private static final String ORANGE = "#E88720";
    private static final String PURPLE = "#56318F";
    private static final String GREEN = "#278657";
    private static final String TEXT_DARK = "#252531";
    private static final String TEXT_GRAY = "#6B6870";
    private static final String BORDER = "#E5DED6";
    private static final String WHITE = "#FFFFFF";

    protected Button createSidebarButton(String icon, String text, boolean selected) {
        return createSidebarButton(icon, text, selected, "#EEE5DC");
    }

    protected List<com.footballmanager.model.NotificationItem> getFilteredNotifications() {
        com.footballmanager.util.SessionManager.Session session =
                com.footballmanager.util.SessionManager.getInstance().getCurrentSession().orElse(null);
        if (session != null && session.userId() != null && !session.userId().isBlank()) {
            return com.footballmanager.controller.NotificationController.filterPlayerNotifications(
                    new com.footballmanager.dao.NotificationDAO().getNotificationItemsForUser(session.userId())
            );
        }
        return com.footballmanager.controller.NotificationController.filterPlayerNotifications(
                com.footballmanager.controller.NotificationController.getNotifications()
        );
    }

    protected Button createSidebarButton(String icon, String text, String baseColor, String hoverColor) {
        Button button = new Button(icon + "   " + text);
        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setGraphicTextGap(8);

        String normalStyle =
                "-fx-background-color:" + baseColor + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;";

        button.setStyle(normalStyle);
        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color:" + hoverColor + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        ));
        button.setOnMouseExited(e -> button.setStyle(normalStyle));

        return button;
    }

    protected Button createSidebarButton(String icon, String text, boolean selected, String hoverColor) {
        Button button = new Button(icon + "   " + text);
        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setGraphicTextGap(8);

        String normalStyle;
        if (selected) {
            normalStyle =
                    "-fx-background-color:" + NAVY + ";" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:15px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:12;" +
                            "-fx-padding:0 18 0 20;" +
                            "-fx-cursor:hand;";
        } else {
            normalStyle =
                    "-fx-background-color:transparent;" +
                            "-fx-text-fill:#34343D;" +
                            "-fx-font-size:15px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:12;" +
                            "-fx-padding:0 18 0 20;" +
                            "-fx-cursor:hand;";
        }

        button.setStyle(normalStyle);

        if (!selected) {
            button.setOnMouseEntered(e -> button.setStyle(
                    "-fx-background-color:" + hoverColor + ";" +
                            "-fx-text-fill:#252531;" +
                            "-fx-font-size:15px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:12;" +
                            "-fx-padding:0 18 0 20;" +
                            "-fx-cursor:hand;"
            ));

            button.setOnMouseExited(e -> button.setStyle(normalStyle));
        }

        return button;
    }

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackClubs,
            Runnable callBackTournaments,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:" + NAVY + ";" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:27px;" +
                        "-fx-text-fill:white;"
        );

        Label associationTitle = new Label("Sports Association");
        associationTitle.setStyle(
                "-fx-font-size:19px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#252531;"
        );

        Label adminLabel = new Label("Admin Panel");
        adminLabel.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:" + ORANGE + ";"
        );

        VBox logoText = new VBox(2, associationTitle, adminLabel);
        HBox logoBox = new HBox(12, logoIcon, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button clubsButton = createSidebarButton("♧", "Clubs", false, "#EEE5DC");
        Button tournamentsButton = createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        clubsButton.setOnAction(e -> callBackClubs.run());
        tournamentsButton.setOnAction(e -> callBackTournaments.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label adminAvatar = new Label("A");
        adminAvatar.setPrefSize(48, 48);
        adminAvatar.setAlignment(Pos.CENTER);
        adminAvatar.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label adminName = new Label("Admin");
        adminName.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#252531;"
        );

        Label adminRole = new Label("Super Admin");
        adminRole.setStyle(
                "-fx-font-size:12px;" +
                        "-fx-text-fill:#77727A;"
        );

        VBox adminDetails = new VBox(3, adminName, adminRole);
        Label adminArrow = new Label("⌄");
        adminArrow.setStyle("-fx-font-size:20px;-fx-text-fill:#252531;");

        Region profileSpacer = new Region();
        HBox.setHgrow(profileSpacer, Priority.ALWAYS);

        HBox adminBox = new HBox(10, adminAvatar, adminDetails, profileSpacer, adminArrow);
        adminBox.setAlignment(Pos.CENTER_LEFT);
        adminBox.setPadding(new Insets(12));
        adminBox.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;"
        );
        adminBox.setOnMouseClicked(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                logoBox,
                new Region(),
                dashboardButton,
                clubsButton,
                tournamentsButton,
                notificationsButton,
                sidebarSpacer,
                adminBox
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:" + SIDEBAR_COLOR + ";");

        return buildNotificationsScene(
                leftPanel,
                "Latest updates, alerts, and team notices for the association."
        );
    }

    public Scene getClubAdminNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackCoaches,
            Runnable callBackPlayers,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:" + NAVY + ";" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:27px;" +
                        "-fx-text-fill:white;"
        );

        Label clubLabel = new Label("Club Admin");
        clubLabel.setStyle("-fx-font-size:19px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label panelLabel = new Label("Management");
        panelLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:" + ORANGE + ";");

        VBox logoText = new VBox(2, clubLabel, panelLabel);
        HBox logoBox = new HBox(12, logoIcon, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button coachesButton = createSidebarButton("👥", "Coaches", false, "#EEE5DC");
        Button playersButton = createSidebarButton("⚽", "Players", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        coachesButton.setOnAction(e -> callBackCoaches.run());
        playersButton.setOnAction(e -> callBackPlayers.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label adminAvatar = new Label("A");
        adminAvatar.setPrefSize(48, 48);
        adminAvatar.setAlignment(Pos.CENTER);
        adminAvatar.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label adminName = new Label("Club Admin");
        adminName.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        Label adminRole = new Label("Team Manager");
        adminRole.setStyle("-fx-font-size:12px;-fx-text-fill:#77727A;");

        VBox adminDetails = new VBox(3, adminName, adminRole);
        Label adminArrow = new Label("⌄");
        adminArrow.setStyle("-fx-font-size:20px;-fx-text-fill:#252531;");

        Region profileSpacer = new Region();
        HBox.setHgrow(profileSpacer, Priority.ALWAYS);

        HBox adminBox = new HBox(10, adminAvatar, adminDetails, profileSpacer, adminArrow);
        adminBox.setAlignment(Pos.CENTER_LEFT);
        adminBox.setPadding(new Insets(12));
        adminBox.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;"
        );
        adminBox.setOnMouseClicked(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                logoBox,
                new Region(),
                dashboardButton,
                coachesButton,
                playersButton,
                notificationsButton,
                sidebarSpacer,
                adminBox
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:" + SIDEBAR_COLOR + ";");

        return buildNotificationsScene(
                leftPanel,
                "Updates about your club, player status, and approval activities."
        );
    }

    public Scene getCoachNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackAttendance,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:" + NAVY + ";" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:27px;" +
                        "-fx-text-fill:white;"
        );

        Label coachTitle = new Label("Coach Portal");
        coachTitle.setStyle("-fx-font-size:19px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label panelLabel = new Label("Performance");
        panelLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:" + ORANGE + ";");

        VBox logoText = new VBox(2, coachTitle, panelLabel);
        HBox logoBox = new HBox(12, logoIcon, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("▣", "Attendance", false, "#EEE5DC");
        Button tournamentButton = createSidebarButton("🏆", "Tournament", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("◫", "Performance", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentButton.setOnAction(e -> callBackTournament.run());
        performanceButton.setOnAction(e -> callBackPerformance.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label adminAvatar = new Label("C");
        adminAvatar.setPrefSize(48, 48);
        adminAvatar.setAlignment(Pos.CENTER);
        adminAvatar.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label adminName = new Label("Coach");
        adminName.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        Label adminRole = new Label("Team Coach");
        adminRole.setStyle("-fx-font-size:12px;-fx-text-fill:#77727A;");

        VBox adminDetails = new VBox(3, adminName, adminRole);
        Label adminArrow = new Label("⌄");
        adminArrow.setStyle("-fx-font-size:20px;-fx-text-fill:#252531;");

        Region profileSpacer = new Region();
        HBox.setHgrow(profileSpacer, Priority.ALWAYS);

        HBox adminBox = new HBox(10, adminAvatar, adminDetails, profileSpacer, adminArrow);
        adminBox.setAlignment(Pos.CENTER_LEFT);
        adminBox.setPadding(new Insets(12));
        adminBox.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;"
        );
        adminBox.setOnMouseClicked(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                logoBox,
                new Region(),
                dashboardButton,
                attendanceButton,
                tournamentButton,
                performanceButton,
                notificationsButton,
                sidebarSpacer,
                adminBox
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:" + SIDEBAR_COLOR + ";");

        return buildNotificationsScene(
                leftPanel,
                "Latest training, team, and schedule updates relevant to your coaching role."
        );
    }

    public Scene getPlayerNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackMyPerformance,
            Runnable callBackAttendance,
            Runnable callBackProfile,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:" + NAVY + ";" +
                        "-fx-background-radius:30;" +
                        "-fx-font-size:27px;" +
                        "-fx-text-fill:white;"
        );

        Label playerTitle = new Label("Player Portal");
        playerTitle.setStyle("-fx-font-size:19px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label panelLabel = new Label("Profile");
        panelLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:" + ORANGE + ";");

        VBox logoText = new VBox(2, playerTitle, panelLabel);
        HBox logoBox = new HBox(12, logoIcon, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("◫", "My Performance", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("▣", "Attendance", false, "#EEE5DC");
        Button profileButton = createSidebarButton("◉", "Profile", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        performanceButton.setOnAction(e -> callBackMyPerformance.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        profileButton.setOnAction(e -> callBackProfile.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Label adminAvatar = new Label("P");
        adminAvatar.setPrefSize(48, 48);
        adminAvatar.setAlignment(Pos.CENTER);
        adminAvatar.setStyle(
                "-fx-background-color:#252531;" +
                        "-fx-background-radius:50;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label adminName = new Label("Player");
        adminName.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        Label adminRole = new Label("Member");
        adminRole.setStyle("-fx-font-size:12px;-fx-text-fill:#77727A;");

        VBox adminDetails = new VBox(3, adminName, adminRole);
        Label adminArrow = new Label("⌄");
        adminArrow.setStyle("-fx-font-size:20px;-fx-text-fill:#252531;");

        Region profileSpacer = new Region();
        HBox.setHgrow(profileSpacer, Priority.ALWAYS);

        HBox adminBox = new HBox(10, adminAvatar, adminDetails, profileSpacer, adminArrow);
        adminBox.setAlignment(Pos.CENTER_LEFT);
        adminBox.setPadding(new Insets(12));
        adminBox.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;"
        );
        adminBox.setOnMouseClicked(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                logoBox,
                new Region(),
                dashboardButton,
                performanceButton,
                attendanceButton,
                profileButton,
                notificationsButton,
                sidebarSpacer,
                adminBox
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:" + SIDEBAR_COLOR + ";");

        return buildNotificationsScene(
                leftPanel,
                "Collect your latest updates, training reminders, and club notices."
        );
    }

    protected VBox buildSidebarPanel(String titleText, Button... navButtons) {
        Label title = new Label(titleText);
        title.setStyle("-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:white;");

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox();
        leftPanel.setSpacing(18);
        leftPanel.setAlignment(Pos.TOP_CENTER);
        leftPanel.setStyle("-fx-background-color:#1E3A8A;-fx-padding:35px 20px;");
        leftPanel.getChildren().add(title);

        boolean hasLogout = false;
        for (Button button : navButtons) {
            if (button == null) {
                continue;
            }

            boolean isLogoutButton = button.getText() != null && button.getText().contains("Logout");
            if (isLogoutButton) {
                hasLogout = true;
                leftPanel.getChildren().add(sidebarSpacer);
            }

            leftPanel.getChildren().add(button);
        }

        if (!hasLogout) {
            leftPanel.getChildren().add(sidebarSpacer);
        }

        return leftPanel;
    }

    private boolean hasLogoutButton(Button... navButtons) {
        for (Button button : navButtons) {
            if (button.getText() != null && button.getText().contains("Logout")) {
                return true;
            }
        }
        return false;
    }

    protected Scene buildNotificationsScene(VBox leftPanel, String subtitleText) {
        BorderPane root = new BorderPane();
        root.setUserData("Notifications");
        root.setStyle("-fx-background-color:" + BG_COLOR + ";");
        root.setLeft(leftPanel);

        Label pageTitle = new Label("Notifications");
        pageTitle.setStyle("-fx-font-size:34px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_DARK + ";");

        Region titleUnderline = new Region();
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMinWidth(0);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(titleUnderline, Priority.ALWAYS);
        titleUnderline.setStyle("-fx-background-color:" + ORANGE + ";-fx-background-radius:5;");

        Label subtitle = new Label(subtitleText);
        subtitle.setStyle("-fx-font-size:15px;-fx-text-fill:" + TEXT_GRAY + ";");

        VBox headerBox = new VBox(8, pageTitle, titleUnderline, subtitle);
        headerBox.setFillWidth(true);

        List<com.footballmanager.model.NotificationItem> notificationItems = getFilteredNotifications();

        Label totalTitle = new Label("TOTAL");
        totalTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_GRAY + ";");
        Label totalValue = new Label(String.valueOf(notificationItems == null ? 0 : notificationItems.size()));
        totalValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_DARK + ";");
        VBox totalBox = createStatBox("♢", totalTitle, totalValue, ORANGE, "#FCE9D3");

        Label unreadTitle = new Label("UNREAD");
        unreadTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_GRAY + ";");
        Label unreadValue = new Label(String.valueOf(notificationItems == null ? 0 : Math.max(0, notificationItems.size())));
        unreadValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_DARK + ";");
        VBox unreadBox = createStatBox("◉", unreadTitle, unreadValue, PURPLE, "#EEE4F8");

        Label recentTitle = new Label("RECENT");
        recentTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_GRAY + ";");
        Label recentValue = new Label(notificationItems == null || notificationItems.isEmpty() ? "0" : "1");
        recentValue.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:" + TEXT_DARK + ";");
        VBox recentBox = createStatBox("✓", recentTitle, recentValue, GREEN, "#DDEFE5");

        HBox statsRow = new HBox(18, totalBox, unreadBox, recentBox);
        HBox.setHgrow(totalBox, Priority.ALWAYS);
        HBox.setHgrow(unreadBox, Priority.ALWAYS);
        HBox.setHgrow(recentBox, Priority.ALWAYS);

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

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color:" + BG_COLOR + ";");

        root.setCenter(scrollPane);
        return new Scene(root, 1440, 850);
    }

    protected VBox createStatBox(String icon, Label title, Label value, String accentColor, String iconBgColor) {
        Label iconLabel = new Label(icon);
        iconLabel.setPrefSize(44, 44);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setStyle(
                "-fx-background-color:" + iconBgColor + ";" +
                        "-fx-background-radius:14;" +
                        "-fx-text-fill:" + accentColor + ";" +
                        "-fx-font-size:18px;"
        );

        VBox textBox = new VBox(6, title, value);
        textBox.setAlignment(Pos.CENTER_LEFT);

        HBox card = new HBox(14, iconLabel, textBox);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(16, 18, 16, 18));
        card.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:14;" +
                        "-fx-border-color:#E8DFD7;" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:14;" +
                        "-fx-effect:dropshadow(gaussian, rgba(24,34,51,0.06), 8, 0.25, 0, 1);"
        );

        return new VBox(card);
    }

    protected VBox createNotificationCard(String titleText, String messageText, String timeText, String accentColor) {
        Label title = new Label(titleText);
        title.setStyle("-fx-font-size:17px;-fx-font-weight:bold;-fx-text-fill:#0F172A;");

        Label message = new Label(messageText);
        message.setWrapText(true);
        message.setMaxWidth(720);
        message.setStyle("-fx-font-size:14px;-fx-text-fill:#475569;-fx-line-spacing:1px;");

        Label time = new Label(timeText);
        time.setStyle("-fx-font-size:11px;-fx-text-fill:#64748B;-fx-font-weight:bold;-fx-padding:4 8 4 8;-fx-background-color:#F3F4F6;-fx-background-radius:999; ");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox header = new HBox(10, title, spacer, time);
        header.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(10, header, message);
        card.setPadding(new Insets(18, 18, 18, 18));
        card.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:14;" +
                        "-fx-border-color:#E5DED6;" +
                        "-fx-border-radius:14;" +
                        "-fx-border-width:1;" +
                        "-fx-padding:18;" +
                        "-fx-effect:dropshadow(gaussian, rgba(24,34,51,0.05), 8, 0.2, 0, 2);"
        );

        Region accent = new Region();
        accent.setPrefWidth(7);
        accent.setPrefHeight(80);
        accent.setStyle("-fx-background-color:" + accentColor + ";-fx-background-radius:4 0 0 4;");

        HBox content = new HBox(10, accent, card);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setFillHeight(true);
        return new VBox(content);
    }
}
