package com.footballmanager.view;

import com.footballmanager.controller.AttendanceController;
import com.footballmanager.controller.ClubController;
import com.footballmanager.controller.PerformanceController;
import com.footballmanager.model.Club;
import com.footballmanager.model.PerformanceModel;
import com.footballmanager.controller.TournamentController;
import com.footballmanager.model.Tournament;

import com.footballmanager.model.PlayerDashboardModel;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.Playermodel;
import com.footballmanager.controller.AuthController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerDashboard {

private Button createSidebarButton(String icon, String text, String baseColor, String hoverColor) {
    Button button = new Button(icon + "   " + text);
    button.setPrefWidth(265);
    button.setMinWidth(265);
    button.setPrefHeight(56);
    button.setAlignment(Pos.CENTER_LEFT);
    button.setContentDisplay(ContentDisplay.LEFT);
    boolean active = "#252531".equals(baseColor);
    String textColor = active ? "white" : "#34343D";
    button.setStyle(
            "-fx-background-color:" + baseColor + ";" +
            "-fx-text-fill:" + textColor + ";" +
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

private VBox createStatCard(
        String icon,
        String title,
        Label value,
        String iconBackground,
        String iconColor) {

    Label iconLabel = new Label(icon);
    iconLabel.setAlignment(Pos.CENTER);
    iconLabel.setPrefSize(58, 58);
    iconLabel.setStyle(
            "-fx-background-color:" + iconBackground + ";" +
            "-fx-background-radius:30;" +
            "-fx-font-size:25px;" +
            "-fx-text-fill:" + iconColor + ";"
    );

    Label titleLabel = new Label(title);
    titleLabel.setStyle(
            "-fx-text-fill:#50505A;" +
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

    HBox top = new HBox(15, iconLabel, textBox);
    top.setAlignment(Pos.CENTER_LEFT);

    Region line = new Region();
    line.setPrefHeight(3);
    line.setMaxWidth(Double.MAX_VALUE);
    line.setStyle(
            "-fx-background-color:" + iconColor + ";" +
            "-fx-background-radius:4;"
    );

    VBox card = new VBox(13, top, line);
    card.setPadding(new Insets(18, 18, 16, 18));
    card.setMinHeight(145);
    card.setMaxWidth(Double.MAX_VALUE);
    card.setStyle(
            "-fx-background-color:white;" +
            "-fx-background-radius:14;" +
            "-fx-border-color:#E7E1DB;" +
            "-fx-border-radius:14;"
    );

    HBox.setHgrow(card, Priority.ALWAYS);
    return card;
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

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin) {
    return getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, () -> {} , "Overview", () -> {});
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance) {
    return getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, "Overview", () -> {});
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications) {
    return getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, "Overview", callBackNotifications);
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, String defaultTab) {
    return getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, defaultTab, () -> {});
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, String defaultTab, Runnable callBackNotifications) {
        return getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, defaultTab, callBackNotifications, () -> {});
    }

    public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, String defaultTab, Runnable callBackNotifications, Runnable callBackTournaments) {
////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL

    Label logoIcon = new Label("⚽");
    logoIcon.setAlignment(Pos.CENTER);
    logoIcon.setPrefSize(58, 58);
    logoIcon.setStyle(
            "-fx-background-color:#252531;" +
            "-fx-background-radius:30;" +
            "-fx-font-size:25px;" +
            "-fx-text-fill:white;"
    );

    Label playerName = new Label("Player");
    playerName.setStyle(
            "-fx-font-size:19px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#252531;"
    );

    String selectedPanelTitle = "Dashboard";
    if ("Attendance".equalsIgnoreCase(defaultTab)) {
        selectedPanelTitle = "Attendance";
    } else if ("Performance".equalsIgnoreCase(defaultTab) || "My Performance".equalsIgnoreCase(defaultTab)) {
        selectedPanelTitle = "Performance";
    } else if ("Tournaments".equalsIgnoreCase(defaultTab)) {
        selectedPanelTitle = "Tournaments";
    } else if ("Notifications".equalsIgnoreCase(defaultTab)) {
        selectedPanelTitle = "Notifications";
    } else if ("Profile".equalsIgnoreCase(defaultTab)) {
        selectedPanelTitle = "Profile";
    }

    Label panelLabel = new Label(selectedPanelTitle);
    panelLabel.setStyle(
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#D97919;"
    );

    VBox brandText = new VBox(2, playerName, panelLabel);
    brandText.setAlignment(Pos.CENTER_LEFT);

    HBox brand = new HBox(12, logoIcon, brandText);
    brand.setAlignment(Pos.CENTER_LEFT);

    boolean dashboardTabActive = "Dashboard".equalsIgnoreCase(defaultTab) || "Overview".equalsIgnoreCase(defaultTab);
    boolean performanceTabActive = "Performance".equalsIgnoreCase(defaultTab) || "My Performance".equalsIgnoreCase(defaultTab);
    boolean attendanceTabActive = "Attendance".equalsIgnoreCase(defaultTab);
    boolean tournamentsTabActive = "Tournaments".equalsIgnoreCase(defaultTab);
    boolean notificationsTabActive = "Notifications".equalsIgnoreCase(defaultTab);
    boolean profileTabActive = "Profile".equalsIgnoreCase(defaultTab);

    Button dashboardButton = createSidebarButton(
            "▦",
            "Dashboard",
            dashboardTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button myPerformanceButton = createSidebarButton(
            "▤",
            "My Performance",
            performanceTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button attendanceButton = createSidebarButton(
            "☰",
            "Attendance",
            attendanceTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button tournamentsButton = createSidebarButton(
            "🏆",
            "Tournaments",
            tournamentsTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button notificationsButton = createSidebarButton(
            "♢",
            "Notifications",
            notificationsTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button profileButton = createSidebarButton(
            "◉",
            "Profile",
            profileTabActive ? "#252531" : "transparent",
            "#EEE5DC"
    );

    Button logoutButton = createSidebarButton("🚪", "Logout", "transparent", "#F1DDD4");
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

    dashboardButton.setOnAction(e -> {
        callBackDashboard.run();
    });

    myPerformanceButton.setOnAction(e -> {
        callBackMyPerformance.run();
    });

    attendanceButton.setOnAction(e -> {
        callBackAttendance.run();
    });

    tournamentsButton.setOnAction(e -> {
        callBackTournaments.run();
    });

    notificationsButton.setOnAction(e -> {
        callBackNotifications.run();
    });

    profileButton.setOnAction(e -> {
        callBackProfile.run();
    });

    logoutButton.setOnAction(e -> {
        callBackLogin.run();
    });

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

    BorderPane root = new BorderPane();
    root.setLeft(leftPanel);
    root.setStyle("-fx-background-color:#FAF8F5;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PLAYER DATA

            Playermodel savedPlayer = new PlayerController().getPlayerForLogin(
                    AuthController.getLocalId(), AuthController.getEmail());
    PlayerDashboardModel player = new PlayerDashboardModel(
            savedPlayer == null ? "Player" : savedPlayer.getUsername(),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getAge(), "N/A"),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getGender(), "N/A"),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getTeam(), "N/A"),
            savedPlayer == null ? "Pending" : valueOrDefault(savedPlayer.getStatus(), savedPlayer.getRequestStatus()),
            "N/A", "N/A", "N/A", "N/A"
    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// HEADER

    Label pageTitle = new Label("Player Dashboard");
    pageTitle.setStyle("-fx-font-size:31px;-fx-font-weight:bold;-fx-text-fill:#252531;");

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

    Label subtitle = new Label(
            "Welcome back, " + player.getName() + "! Here's your player overview."
    );
    subtitle.setStyle("-fx-font-size:14px;-fx-text-fill:#66636A;");

    VBox heading = new VBox(10, titleBox, subtitle);
    heading.setFillWidth(true);
    heading.setMaxWidth(Double.MAX_VALUE);
    HBox.setHgrow(heading, Priority.ALWAYS);
    HBox.setHgrow(titleBox, Priority.ALWAYS);

    Label calendarIcon = new Label("▣");
    calendarIcon.setStyle("-fx-font-size:22px;-fx-text-fill:#252531;");

    Label dateValue = new Label(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")));
    dateValue.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label dayValue = new Label(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("EEEE")));
    dayValue.setStyle("-fx-font-size:12px;-fx-text-fill:#66636A;");

    VBox dateText = new VBox(3, dateValue, dayValue);

    HBox dateCard = new HBox(12, calendarIcon, dateText);
    dateCard.setAlignment(Pos.CENTER_LEFT);
    dateCard.setPadding(new Insets(11, 18, 11, 14));
    dateCard.setStyle("-fx-background-color:#FFFDF9;-fx-background-radius:12;-fx-border-color:#E7E1DB;-fx-border-radius:12;");

    Button notificationButton = new Button("♢");
    notificationButton.setPrefSize(55, 55);
    notificationButton.setStyle("-fx-background-color:#FFFDF9;-fx-text-fill:#252531;-fx-font-size:24px;-fx-background-radius:12;-fx-border-color:#E7E1DB;-fx-border-radius:12;-fx-cursor:hand;");
    notificationButton.setOnAction(e -> callBackNotifications.run());

    HBox headerRight = new HBox(12, dateCard, notificationButton);
    headerRight.setAlignment(Pos.CENTER_RIGHT);
    headerRight.setTranslateY(8);

    Region headerSpacer = new Region();
    HBox.setHgrow(headerSpacer, Priority.ALWAYS);

    HBox header = new HBox(20, heading, headerSpacer, headerRight);
    header.setAlignment(Pos.TOP_LEFT);
    header.setMaxWidth(Double.MAX_VALUE);
    header.setPrefWidth(Double.MAX_VALUE);
    titleUnderline.prefWidthProperty().bind(header.widthProperty().subtract(headerRight.widthProperty()).subtract(58));

    Label welcomeTitle = new Label("Welcome, " + player.getName() + "!");
    welcomeTitle.setStyle("-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label welcomeText = new Label("Keep working hard and stay consistent with your performance.");
    welcomeText.setStyle("-fx-font-size:15px;-fx-text-fill:#66636A;");
    VBox welcomeBox = new VBox(8, welcomeTitle, welcomeText);
    welcomeBox.setPadding(new Insets(22));
    styleSection(welcomeBox);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PERFORMANCE CARDS

    PerformanceModel performance = player.getName().equals("Player")
            ? null
            : new PerformanceController().getPerformance(player.getName());

    Label ratingValue = new Label(performance == null ? "0.00" : performance.getFormattedRating());
    ratingValue.setStyle("-fx-font-size:29px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox ratingBox = createStatCard("★", "RATING", ratingValue, "#FBE6D4", "#E97816");

    Label fitnessValue = new Label(performance == null ? "Not Rated" : performance.getAttendance());
    fitnessValue.setStyle("-fx-font-size:29px;-fx-font-weight:bold;-fx-text-fill:#287C4C;");
    VBox fitnessBox = createStatCard("▣", "FITNESS", fitnessValue, "#E4F0E7", "#287C4C");

    Label goalsValue = new Label(performance == null ? "0" : String.valueOf(performance.getGoals()));
    goalsValue.setStyle("-fx-font-size:29px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox goalsBox = createStatCard("⚽", "GOALS", goalsValue, "#EAE1F5", "#65419A");

    Label assistsValue = new Label(performance == null ? "0" : String.valueOf(performance.getAssists()));
    assistsValue.setStyle("-fx-font-size:29px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox assistsBox = createStatCard("✦", "ASSISTS", assistsValue, "#FDE7E7", "#C13A3A");

    HBox performanceBox = new HBox(18, ratingBox, fitnessBox, goalsBox, assistsBox);
    performanceBox.setFillHeight(true);
    performanceBox.setPrefWidth(1200);
    performanceBox.setMaxWidth(Double.MAX_VALUE);
    HBox.setHgrow(ratingBox, Priority.ALWAYS);
    HBox.setHgrow(fitnessBox, Priority.ALWAYS);
    HBox.setHgrow(goalsBox, Priority.ALWAYS);
    HBox.setHgrow(assistsBox, Priority.ALWAYS);
    ratingBox.setMaxWidth(Double.MAX_VALUE);
    fitnessBox.setMaxWidth(Double.MAX_VALUE);
    goalsBox.setMaxWidth(Double.MAX_VALUE);
    assistsBox.setMaxWidth(Double.MAX_VALUE);
    ratingBox.setPrefWidth(250);
    fitnessBox.setPrefWidth(250);
    goalsBox.setPrefWidth(250);
    assistsBox.setPrefWidth(250);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PLAYER INFORMATION

    Label informationTitle = new Label("Player Information");
    informationTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label nameTitle = new Label("Player Name");
    nameTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#66636A;");
    Label nameValue = new Label(player.getName());
    nameValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox nameBox = new VBox(5, nameTitle, nameValue);

    Label ageTitle = new Label("Age");
    ageTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#66636A;");
    Label ageValue = new Label(player.getAge());
    ageValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox ageBox = new VBox(5, ageTitle, ageValue);

    Label genderTitle = new Label("Gender");
    genderTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#66636A;");
    Label genderValue = new Label(player.getGender());
    genderValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox genderBox = new VBox(5, genderTitle, genderValue);

    Label categoryTitle = new Label("Category");
    categoryTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#66636A;");
    Label categoryValue = new Label(player.getCategory());
    categoryValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox categoryBox = new VBox(5, categoryTitle, categoryValue);

    Label statusTitle = new Label("Status");
    statusTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#66636A;");
    Label statusValue = new Label(player.getStatus());
    statusValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#287C4C;");
    VBox statusBox = new VBox(5, statusTitle, statusValue);

    HBox informationRow = new HBox(45, nameBox, ageBox, genderBox, categoryBox, statusBox);
    VBox informationBox = new VBox(18, informationTitle, informationRow);
    informationBox.setPadding(new Insets(22));
    styleSection(informationBox);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// ATTENDANCE HISTORY

    Label attendanceTitle = new Label("Attendance Overview");
    attendanceTitle.setStyle("-fx-font-size:31px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Region attendanceLine = new Region();
    attendanceLine.setPrefWidth(64);
    attendanceLine.setPrefHeight(4);
    attendanceLine.setStyle("-fx-background-color:#E57B16;-fx-background-radius:3;");

    VBox attendanceHeader = new VBox(7, attendanceTitle, attendanceLine);

    Label attendanceSubtitle = new Label("Track your attendance history and keep up with every training session.");
    attendanceSubtitle.setStyle("-fx-font-size:14px;-fx-text-fill:#66636A;");

    Label attendanceHistoryTitle = new Label("Attendance History");
    attendanceHistoryTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    ComboBox<String> monthFilter = new ComboBox<>();
    monthFilter.getItems().addAll(
            "All Months",
            "January",
            "February",
            "March",
            "April",
            "May",
            "June",
            "July",
            "August",
            "September",
            "October",
            "November",
            "December"
    );
    monthFilter.setValue("All Months");
    monthFilter.setPrefWidth(190);
    monthFilter.setPrefHeight(46);
    monthFilter.setStyle(
            "-fx-background-color:#F7F3EF;" +
            "-fx-border-color:#D6CDBF;" +
            "-fx-border-width:1.3;" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:normal;" +
            "-fx-text-fill:#2D2D2D;" +
            "-fx-padding:0 12 0 12;"
    );
    monthFilter.setVisibleRowCount(12);
    monthFilter.setOnShown(e -> monthFilter.setStyle(
            "-fx-background-color:#F7F3EF;" +
            "-fx-border-color:#C9BFAF;" +
            "-fx-border-width:1.3;" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;" +
            "-fx-font-size:15px;" +
            "-fx-text-fill:#2D2D2D;" +
            "-fx-padding:0 12 0 12;"
    ));

    List<java.util.Map<String, String>> allAttendanceRecords = player.getName().equals("Player")
            ? java.util.Collections.emptyList()
            : new AttendanceController().getAttendanceByPlayer(player.getName());

    GridPane attendanceTable = new GridPane();
    attendanceTable.setHgap(24);
    attendanceTable.setVgap(10);
    attendanceTable.setPadding(new Insets(10, 0, 0, 0));

    Label dateHeader = new Label("Date");
    dateHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");
    Label statusHeader = new Label("Status");
    statusHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");
    attendanceTable.add(dateHeader, 0, 0);
    attendanceTable.add(statusHeader, 1, 0);

    Runnable refreshAttendanceTable = new Runnable() {
        @Override
        public void run() {
            attendanceTable.getChildren().clear();
            attendanceTable.add(dateHeader, 0, 0);
            attendanceTable.add(statusHeader, 1, 0);

            String selectedMonth = monthFilter.getValue();
            List<java.util.Map<String, String>> filteredRecords = allAttendanceRecords.stream()
                    .filter(record -> {
                        String date = record.get("date");
                        if (date == null || date.trim().isEmpty() || "All Months".equals(selectedMonth)) {
                            return true;
                        }
                        try {
                            java.time.LocalDate localDate = java.time.LocalDate.parse(date);
                            String monthName = localDate.getMonth().name();
                            return monthName.equalsIgnoreCase(selectedMonth);
                        } catch (Exception e) {
                            return false;
                        }
                    })
                    .collect(Collectors.toList());

            int total = filteredRecords.size();
            int present = 0;
            int absent = 0;
            int late = 0;

            for (java.util.Map<String, String> record : filteredRecords) {
                String status = valueOrDefault(record.get("status"), "").trim();
                if ("Present".equalsIgnoreCase(status)) {
                    present++;
                } else if ("Absent".equalsIgnoreCase(status)) {
                    absent++;
                } else if ("Late".equalsIgnoreCase(status)) {
                    late++;
                }
            }

            double presentPercent = total == 0 ? 0.0 : (present * 100.0) / total;
            double absentPercent = total == 0 ? 0.0 : (absent * 100.0) / total;

            for (int i = 0; i < filteredRecords.size(); i++) {
                java.util.Map<String, String> record = filteredRecords.get(i);
                int rowIndex = i + 1;
                Label dateCell = new Label(valueOrDefault(record.get("date"), "N/A"));
                Label statusCell = new Label(valueOrDefault(record.get("status"), "N/A"));
                dateCell.setStyle("-fx-text-fill:#475569;-fx-font-size:15px;");
                statusCell.setStyle("-fx-text-fill:#475569;-fx-font-size:15px;");
                attendanceTable.add(dateCell, 0, rowIndex);
                attendanceTable.add(statusCell, 1, rowIndex);
            }

            if (filteredRecords.isEmpty()) {
                Label emptyAttendance = new Label("No attendance records for the selected month.");
                emptyAttendance.setStyle("-fx-text-fill:#64748B;-fx-font-size:15px;");
                attendanceTable.add(emptyAttendance, 0, 1, 2, 1);
            }

            java.util.List<Label> summaryLabels = new java.util.ArrayList<>();
            summaryLabels.add(new Label("Total: " + total));
            summaryLabels.add(new Label("Present: " + present));
            summaryLabels.add(new Label("Absent: " + absent));
            summaryLabels.add(new Label("Late: " + late));
            summaryLabels.add(new Label("Present %: " + String.format("%.1f%%", presentPercent)));
            summaryLabels.add(new Label("Absent %: " + String.format("%.1f%%", absentPercent)));

            for (int i = 0; i < summaryLabels.size(); i++) {
                Label summaryLabel = summaryLabels.get(i);
                String bgColor;
                String borderColor;
                String textColor = "#1F2937";

                if (i == 0) {
                    bgColor = "#E8F8EE";
                    borderColor = "#7BCFA8";
                } else if (i == 1) {
                    bgColor = "#E8F0FF";
                    borderColor = "#7DA7FF";
                } else if (i == 2) {
                    bgColor = "#FDECEC";
                    borderColor = "#F29A9A";
                } else if (i == 3) {
                    bgColor = "#FFF3DD";
                    borderColor = "#F5C76A";
                } else if (i == 4) {
                    bgColor = "#EAF7FF";
                    borderColor = "#7CC9F5";
                } else {
                    bgColor = "#FCECEC";
                    borderColor = "#E8A0A0";
                }

                summaryLabel.setStyle(
                        "-fx-background-color:" + bgColor + ";" +
                        "-fx-border-color:" + borderColor + ";" +
                        "-fx-border-width:1.5;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:14 18;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:" + textColor + ";"
                );
            }

            HBox summaryRow = new HBox(14, summaryLabels.toArray(new Label[0]));
            summaryRow.setAlignment(Pos.CENTER_LEFT);
            summaryRow.setPadding(new Insets(16, 0, 0, 0));
            attendanceTable.add(summaryRow, 0, filteredRecords.size() + 2, 2, 1);
        }
    };

    monthFilter.setOnAction(e -> refreshAttendanceTable.run());
    refreshAttendanceTable.run();

    Label totalValue = new Label(String.valueOf(allAttendanceRecords.size()));
    VBox totalCard = createStatCard("✓", "TOTAL", totalValue, "#DFF5E8", "#1C9C58");

    Label presentValue = new Label(String.valueOf(allAttendanceRecords.stream().filter(record -> "Present".equalsIgnoreCase(valueOrDefault(record.get("status"), "").trim())).count()));
    VBox presentCard = createStatCard("✅", "PRESENT", presentValue, "#DDEBFF", "#1D4ED8");

    Label absentValue = new Label(String.valueOf(allAttendanceRecords.stream().filter(record -> "Absent".equalsIgnoreCase(valueOrDefault(record.get("status"), "").trim())).count()));
    VBox absentCard = createStatCard("✕", "ABSENT", absentValue, "#FDE3E3", "#DC2626");

    double attendancePercent = allAttendanceRecords.isEmpty() ? 0.0 : (allAttendanceRecords.stream().filter(record -> "Present".equalsIgnoreCase(valueOrDefault(record.get("status"), "").trim())).count() * 100.0) / allAttendanceRecords.size();
    Label attendanceRateValue = new Label(String.format("%.1f%%", attendancePercent));
    VBox attendanceRateCard = createStatCard("★", "ATTENDANCE", attendanceRateValue, "#FEE7C0", "#D97706");

    HBox attendanceStats = new HBox(18, totalCard, presentCard, absentCard, attendanceRateCard);
    attendanceStats.setMaxWidth(Double.MAX_VALUE);
    HBox.setHgrow(totalCard, Priority.ALWAYS);
    HBox.setHgrow(presentCard, Priority.ALWAYS);
    HBox.setHgrow(absentCard, Priority.ALWAYS);
    HBox.setHgrow(attendanceRateCard, Priority.ALWAYS);
    totalCard.setPrefHeight(130);
    presentCard.setPrefHeight(130);
    absentCard.setPrefHeight(130);
    attendanceRateCard.setPrefHeight(130);

    VBox monthBox = new VBox(8, monthFilter);
    monthBox.setPadding(new Insets(0, 0, 4, 0));

    VBox attendanceHistoryPanel = new VBox(16, attendanceHistoryTitle, monthBox, attendanceTable);
    attendanceHistoryPanel.setPadding(new Insets(24));
    attendanceHistoryPanel.setPrefHeight(420);
    styleSection(attendanceHistoryPanel);

    VBox attendanceBox = new VBox(22, attendanceHeader, attendanceSubtitle, attendanceStats, attendanceHistoryPanel);
    attendanceBox.setPadding(new Insets(28));
    attendanceBox.setAlignment(Pos.TOP_LEFT);
    attendanceBox.setStyle("-fx-background-color:#F8F5F2;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// QUICK ACCESS

    VBox clubRequestBox;
    if (savedPlayer != null && PlayerController.hasApprovedClubAssignment(savedPlayer)) {
        String assignedClubName = valueOrDefault(savedPlayer.getClubName(), "N/A");
        String selectedTeamName = valueOrDefault(savedPlayer.getTeam(), assignedClubName);
        Club assignedClub = new ClubController().getClubs().stream()
                .filter(club -> club != null && assignedClubName.equalsIgnoreCase(club.getClubName()))
                .findFirst()
                .orElse(null);

        Label assignedClubTitle = new Label("Approved Club");
        assignedClubTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label assignedName = new Label(assignedClub != null ? assignedClub.getClubName() : assignedClubName);
        assignedName.setStyle("-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label selectedTeamTitle = new Label("Selected Team");
        selectedTeamTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label selectedTeamNameLabel = new Label(selectedTeamName);
        selectedTeamNameLabel.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#287C4C;");

        VBox approvedClubBox = new VBox(8, assignedClubTitle, assignedName);
        approvedClubBox.setPrefWidth(300);
        approvedClubBox.setPadding(new Insets(10, 12, 10, 12));
        approvedClubBox.setStyle("-fx-background-color:#F8F4F1;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:12;-fx-border-radius:12;");

        VBox selectedTeamBox = new VBox(8, selectedTeamTitle, selectedTeamNameLabel);
        selectedTeamBox.setPrefWidth(260);
        selectedTeamBox.setPadding(new Insets(10, 12, 10, 12));
        selectedTeamBox.setStyle("-fx-background-color:#F8F4F1;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:12;-fx-border-radius:12;");

        Label assignedLocation = new Label("Location: " + (assignedClub != null && assignedClub.getLocation() != null ? assignedClub.getLocation() : "N/A"));
        Label assignedAdmin = new Label("Admin: " + (assignedClub != null && assignedClub.getAdmin() != null ? assignedClub.getAdmin() : "N/A"));
        Label assignedStatus = new Label("Status: " + (savedPlayer.getRequestStatus() == null ? savedPlayer.getStatus() : savedPlayer.getRequestStatus()));
        assignedStatus.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#287C4C;");

        HBox assignmentRow = new HBox(18, approvedClubBox, selectedTeamBox);
        assignmentRow.setAlignment(Pos.CENTER_LEFT);

        clubRequestBox = new VBox(12, assignmentRow, assignedLocation, assignedAdmin, assignedStatus);
    } else {
        Button clubRequestButton = new Button("📩  Club Request");
        clubRequestButton.setPrefWidth(220);
        clubRequestButton.setPrefHeight(42);
        clubRequestButton.setAlignment(Pos.CENTER_LEFT);
        clubRequestButton.setContentDisplay(ContentDisplay.LEFT);
        clubRequestButton.setGraphicTextGap(10);
        clubRequestButton.setStyle("-fx-background-color:#E57B16;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;");
        clubRequestButton.setOnMouseEntered(e -> clubRequestButton.setStyle("-fx-background-color:#D97919;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;-fx-effect:dropshadow(gaussian, rgba(229,123,22,0.30), 12, 0.25, 0, 3);"));
        clubRequestButton.setOnMouseExited(e -> clubRequestButton.setStyle("-fx-background-color:#E57B16;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;"));
        clubRequestButton.setOnAction(e -> {
            com.footballmanager.util.NavigationManager.getInstance().navigate(buildClubRequestScene(
                    callBackDashboard,
                    callBackMyPerformance,
                    callBackProfile,
                    callBackLogin,
                    callBackAttendance,
                    defaultTab
            ));
        });

        Label clubRequestTitle = new Label("Club Request");
        clubRequestTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        clubRequestBox = new VBox(12, clubRequestTitle, clubRequestButton);
    }
    clubRequestBox.setPadding(new Insets(22));
    styleSection(clubRequestBox);

    Label quickAccessTitle = new Label("Quick Access");
    quickAccessTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label performanceText = new Label(
            "View your latest performance records and match statistics."
    );
    performanceText.setStyle("-fx-font-size:15px;-fx-text-fill:#66636A;");

    Button performanceButton = new Button("📊  View My Performance");
    performanceButton.setPrefWidth(220);
    performanceButton.setPrefHeight(42);
    performanceButton.setAlignment(Pos.CENTER_LEFT);
    performanceButton.setContentDisplay(ContentDisplay.LEFT);
    performanceButton.setGraphicTextGap(10);
    performanceButton.setStyle("-fx-background-color:#252531;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;");
    performanceButton.setOnMouseEntered(e -> performanceButton.setStyle("-fx-background-color:#3A3A45;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.25), 12, 0.25, 0, 3);"));
    performanceButton.setOnMouseExited(e -> performanceButton.setStyle("-fx-background-color:#252531;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:12;-fx-padding:0 18 0 18;-fx-cursor:hand;"));

    performanceButton.setOnAction(e -> {
        callBackMyPerformance.run();
    });

    VBox quickAccessBox = new VBox(
            12,
            quickAccessTitle,
            performanceText,
            performanceButton
    );

    quickAccessBox.setPadding(new Insets(22));
    styleSection(quickAccessBox);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN CONTENT

    VBox overviewContent = new VBox(
            20,
            header,
            welcomeBox,
            performanceBox,
            informationBox,
            clubRequestBox,
            quickAccessBox
    );

    overviewContent.setPadding(new Insets(25));
    overviewContent.setAlignment(Pos.TOP_LEFT);
    overviewContent.setStyle("-fx-background-color:#F8F5F2;");

    ScrollPane contentPane = new ScrollPane();
    contentPane.setContent("Attendance".equalsIgnoreCase(defaultTab) ? attendanceBox : overviewContent);
    contentPane.setFitToWidth(true);
    contentPane.setFitToHeight(false);
    contentPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    contentPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    contentPane.setStyle("-fx-background-color:#F8F5F2;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN LAYOUT

    root.setCenter(contentPane);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN SCENE

    Scene dashboardScene = new Scene(root,1440,850);

    

    scene = dashboardScene;

    return scene;

}

private Scene buildClubRequestScene(
        Runnable callBackDashboard,
        Runnable callBackMyPerformance,
        Runnable callBackProfile,
        Runnable callBackLogin,
        Runnable callBackAttendance,
        String defaultTab) {

    BorderPane root = new BorderPane();
    root.setStyle("-fx-background-color:#F8FAFC;");

    Button backButton = new Button("← Back");
    backButton.setPrefWidth(130);
    backButton.setPrefHeight(42);
    backButton.setStyle("-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:8;");
    backButton.setOnAction(e -> {
        com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                callBackDashboard,
                callBackMyPerformance,
                callBackProfile,
                callBackLogin,
                callBackAttendance,
                defaultTab
        ));
    });

    Label pageTitle = new Label("Club Requests");
    pageTitle.setStyle("-fx-font-size:32px;-fx-font-weight:bold;-fx-text-fill:#1E293B;");

    VBox header = new VBox(5, pageTitle);

    VBox cards = new VBox(16);
    cards.setPadding(new Insets(10, 0, 0, 0));

    List<Club> clubs = new ClubController().getClubs();
    List<Club> approvedClubs = clubs == null ? java.util.Collections.emptyList() : clubs.stream()
            .filter(club -> club != null && "Approved".equalsIgnoreCase(club.getStatus()))
            .collect(Collectors.toList());

    if (approvedClubs.isEmpty()) {
        Label empty = new Label("No approved clubs are available right now.");
        empty.setStyle("-fx-font-size:15px;-fx-text-fill:#64748B;");
        cards.getChildren().add(empty);
    } else {
        for (Club club : approvedClubs) {
            VBox card = new VBox(12);
            card.setPadding(new Insets(20));
            card.setStyle("-fx-background-color:white;-fx-border-color:#E2E8F0;-fx-border-width:1;-fx-background-radius:10;-fx-border-radius:10;");

            Label clubName = new Label(club.getClubName());
            clubName.setStyle("-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:#1E293B;");

            Label location = new Label("Location: " + valueOrDefault(club.getLocation(), "N/A"));
            Label admin = new Label("Admin: " + valueOrDefault(club.getAdmin(), "N/A"));
            Label status = new Label("Status: " + valueOrDefault(club.getStatus(), "Approved"));
            status.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#16A34A;");

            Button requestButton = new Button("Send Request");
            requestButton.setPrefWidth(180);
            requestButton.setPrefHeight(38);
            requestButton.setStyle("-fx-background-color:#16A34A;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:6;");
            requestButton.setOnAction(e -> {
                Playermodel currentPlayer = new PlayerController().getPlayerForLogin(AuthController.getLocalId(), AuthController.getEmail());
                if (currentPlayer == null) {
                    new Alert(Alert.AlertType.WARNING, "Player profile not found.").showAndWait();
                    return;
                }

                boolean saved = new PlayerController().saveClubJoinRequest(
                        currentPlayer.getFirebaseUid() == null || currentPlayer.getFirebaseUid().trim().isEmpty()
                                ? currentPlayer.getPlayer() : currentPlayer.getFirebaseUid(),
                        club.getClubName()
                );

                if (saved) {
                    com.footballmanager.controller.NotificationController.addNotification(
                            com.footballmanager.controller.NotificationController.createClubRequestSentNotification(
                                    currentPlayer.getPlayer(),
                                    club.getClubName()
                            )
                    );
                    com.footballmanager.controller.NotificationController.addNotification(
                            com.footballmanager.controller.NotificationController.createPlayerRequestReceivedNotification(
                                    currentPlayer.getPlayer(),
                                    club.getClubName()
                            )
                    );
                    new Alert(Alert.AlertType.INFORMATION, "Your request has been sent to " + club.getClubName() + ".").showAndWait();
                    com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                            callBackDashboard,
                            callBackMyPerformance,
                            callBackProfile,
                            callBackLogin,
                            callBackAttendance,
                            defaultTab
                    ));
                } else {
                    new Alert(Alert.AlertType.ERROR, "Could not send the request.").showAndWait();
                }
            });

            card.getChildren().addAll(clubName, location, admin, status, requestButton);
            cards.getChildren().add(card);
        }
    }

    VBox content = new VBox(20, backButton, header, cards);
    content.setPadding(new Insets(25));
    ScrollPane scrollPane = new ScrollPane(content);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background-color:#F8FAFC;");

    root.setCenter(scrollPane);
    return new Scene(root, 1440, 850);
}

private String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
}

}