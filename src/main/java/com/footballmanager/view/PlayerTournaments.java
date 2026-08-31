package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.controller.TournamentController;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Tournament;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class PlayerTournaments {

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

    public Scene getTournamentScene(
            Runnable callBackDashboard,
            Runnable callBackMyPerformance,
            Runnable callBackAttendance,
            Runnable callBackProfile,
            Runnable callBackLogin,
            Runnable callBackNotifications) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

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
        playerTitle.setStyle("-fx-font-size:19px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label panelLabel = new Label("Tournaments");
        panelLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#D97919;");

        VBox brandText = new VBox(2, playerTitle, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("▤", "My Performance", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("☰", "Attendance", false, "#EEE5DC");
        Button tournamentButton = createSidebarButton("🏆", "Tournaments", true, "#EEE5DC");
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
        performanceButton.setOnAction(e -> callBackMyPerformance.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentButton.setOnAction(e -> {
            // Already on the tournaments page
        });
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
                performanceButton,
                attendanceButton,
                tournamentButton,
                notificationsButton,
                profileButton,
                sidebarSpacer,
                logoutButton
        );
        leftPanel.setAlignment(Pos.TOP_CENTER);
        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        Playermodel savedPlayer = new PlayerController().getPlayerForLogin(
                AuthController.getLocalId(), AuthController.getEmail());
        String playerTeam = savedPlayer == null ? "" : valueOrDefault(savedPlayer.getTeam(), "");
        List<Tournament> visibleTournaments = new TournamentController().getTournament().stream()
                .filter(tournament -> tournament.getTeams() != null
                        && Arrays.stream(tournament.getTeams().split(","))
                        .map(String::trim)
                        .anyMatch(playerTeam::equals))
                .collect(Collectors.toList());

        Label pageTitle = new Label("My Tournaments");
        pageTitle.setStyle("-fx-font-size:34px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Region titleUnderline = new Region();
        titleUnderline.setPrefWidth(70);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMaxWidth(70);
        titleUnderline.setStyle("-fx-background-color:#D97706;-fx-background-radius:5;");

        Label subtitle = new Label("View the tournaments assigned to your team and upcoming schedule details.");
        subtitle.setStyle("-fx-text-fill:#64748B;-fx-font-size:15px;");

        VBox headerBox = new VBox(8, pageTitle, titleUnderline, subtitle);

        Label totalTitle = new Label("TOTAL TOURNAMENTS");
        totalTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#7C6F6A;" );
        Label totalValue = new Label(String.valueOf(visibleTournaments.size()));
        totalValue.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox totalBox = new VBox(6, totalTitle, totalValue);
        totalBox.setPadding(new Insets(18, 20, 18, 20));
        totalBox.setPrefWidth(200);
        totalBox.setStyle("-fx-background-color:#FFFFFF;-fx-background-radius:14;-fx-border-color:#E5DED6;-fx-border-radius:14;");

        Label upcomingTitle = new Label("UPCOMING");
        upcomingTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#7C6F6A;" );
        long upcomingCount = visibleTournaments.stream().filter(t -> t.getStatus() != null && t.getStatus().toLowerCase().contains("upcoming")).count();
        Label upcomingValue = new Label(String.valueOf(upcomingCount));
        upcomingValue.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox upcomingBox = new VBox(6, upcomingTitle, upcomingValue);
        upcomingBox.setPadding(new Insets(18, 20, 18, 20));
        upcomingBox.setPrefWidth(200);
        upcomingBox.setStyle("-fx-background-color:#FFFFFF;-fx-background-radius:14;-fx-border-color:#E5DED6;-fx-border-radius:14;");

        Label completedTitle = new Label("COMPLETED");
        completedTitle.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#7C6F6A;" );
        long completedCount = visibleTournaments.stream().filter(t -> t.getStatus() != null && t.getStatus().toLowerCase().contains("completed")).count();
        Label completedValue = new Label(String.valueOf(completedCount));
        completedValue.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        VBox completedBox = new VBox(6, completedTitle, completedValue);
        completedBox.setPadding(new Insets(18, 20, 18, 20));
        completedBox.setPrefWidth(200);
        completedBox.setStyle("-fx-background-color:#FFFFFF;-fx-background-radius:14;-fx-border-color:#E5DED6;-fx-border-radius:14;");

        HBox statsRow = new HBox(18, totalBox, upcomingBox, completedBox);
        HBox.setHgrow(totalBox, Priority.ALWAYS);
        HBox.setHgrow(upcomingBox, Priority.ALWAYS);
        HBox.setHgrow(completedBox, Priority.ALWAYS);

        Label tableIcon = new Label("🏆");
        tableIcon.setPrefSize(46, 46);
        tableIcon.setAlignment(Pos.CENTER);
        tableIcon.setStyle("-fx-background-color:#EEE4F8;-fx-background-radius:50;-fx-font-size:20px;-fx-text-fill:#56318F;");

        Label tableTitle = new Label("Tournament Schedule");
        tableTitle.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label tableSubtitle = new Label("Tournament teams and dates assigned to your club.");
        tableSubtitle.setStyle("-fx-font-size:13px;-fx-text-fill:#64748B;");

        VBox tableHeading = new VBox(4, tableTitle, tableSubtitle);
        HBox tableHeader = new HBox(12, tableIcon, tableHeading);
        tableHeader.setAlignment(Pos.CENTER_LEFT);

        TableView<Tournament> tournamentTable = new TableView<>();
        tournamentTable.setPrefHeight(370);
        tournamentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tournamentTable.setStyle(
                "-fx-background-color:white;" +
                        "-fx-border-color:#E5DED6;" +
                        "-fx-border-width:1;" +
                        "-fx-background-radius:10;" +
                        "-fx-border-radius:10;" +
                        "-fx-table-cell-border-color:#EEE9E3;"
        );
        tournamentTable.getColumns().addAll(
                column("Tournament", "tournament", 200),
                column("Start", "start", 115),
                column("End", "end", 115),
                column("Venue", "venue", 180),
                column("Participating Teams", "teams", 300),
                column("Status", "status", 130)
        );
        tournamentTable.getItems().setAll(visibleTournaments);

        Label detailsHeader = new Label("Tournament Details");
        detailsHeader.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label details = new Label("Select a tournament to view full details.");
        details.setWrapText(true);
        details.setStyle("-fx-font-size:15px;-fx-text-fill:#475569;");

        tournamentTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
            if (selected == null) {
                details.setText("Select a tournament to view full details.");
                return;
            }
            details.setText(
                    "Tournament: " + value(selected.getTournament())
                            + "    |    Dates: " + value(selected.getStart()) + " - " + value(selected.getEnd())
                            + "    |    Venue: " + value(selected.getVenue())
                            + "    |    Status: " + value(selected.getStatus())
                            + "    |    Teams: " + value(selected.getTeams())
            );
        });

        if (!visibleTournaments.isEmpty()) {
            tournamentTable.getSelectionModel().selectFirst();
        }

        VBox detailsBox = new VBox(10, detailsHeader, details);
        detailsBox.setPadding(new Insets(18));
        detailsBox.setStyle("-fx-background-color:white;-fx-background-radius:14;-fx-border-color:#E5DED6;-fx-border-width:1;-fx-border-radius:14;");

        VBox tableBox = new VBox(18, tableHeader, tournamentTable, detailsBox);
        tableBox.setPadding(new Insets(22));
        tableBox.setStyle("-fx-background-color:white;-fx-background-radius:16;-fx-border-color:#E5DED6;-fx-border-width:1;-fx-border-radius:16;");

        VBox content = new VBox(22, headerBox, statsRow, tableBox);
        content.setPadding(new Insets(28, 30, 32, 30));
        content.setStyle("-fx-background-color:#F8F3ED;");

        root.setLeft(leftPanel);
        root.setCenter(content);

        Scene scene = new Scene(root, 1920, 1080);
        Login.loginStage.setMaximized(true);
        return scene;
    }

    private <T> TableColumn<T, String> column(String title, String property, double width) {
        TableColumn<T, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

    private Set<String> participatingTeams(String teams) {
        if (teams == null || teams.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(teams.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toSet());
    }

    private String valueOrDefault(String value, String defaultValue) {
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }

    private String value(String value) {
        return value == null || value.isBlank() ? "Not available" : value;
    }
}
