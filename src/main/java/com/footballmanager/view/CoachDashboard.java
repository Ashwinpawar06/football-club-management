package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.ClubController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.PerformanceController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;
import com.footballmanager.view.components.CoachSidebar;

import java.util.List;
import java.util.stream.Collectors;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class CoachDashboard {

private Button createSidebarButton(String icon, String text, boolean active, String hoverColor) {
        Button button = new Button(icon + "   " + text);

        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);

        String activeStyle =
                "-fx-background-color:#252531;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;";

        String inactiveStyle =
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#34343D;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;";

        button.setStyle(active ? activeStyle : inactiveStyle);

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
                button.setStyle(inactiveStyle);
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
public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin, Runnable callBackAttendance) {
        return getDashboardScene(callBackDashboard, callBackTournament, callBackPerformance, callBackLogin, callBackAttendance, () -> {}, () -> {});
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackProfile) {
        return getDashboardScene(callBackDashboard, callBackTournament, callBackPerformance, callBackLogin, callBackAttendance, callBackProfile, () -> {});
}

public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackProfile, Runnable callBackNotifications) {

        Coach coach = new CoachController().getCoachById(AuthController.getEmail());

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

        com.footballmanager.view.components.Sidebar leftPanel = CoachSidebar.create(
                "Dashboard",
                callBackDashboard,
                callBackAttendance,
                callBackTournament,
                callBackPerformance,
                callBackNotifications,
                callBackProfile,
                callBackLogin);

        root.setLeft(leftPanel);

        Label pageTitle = new Label("Coach Dashboard");
        pageTitle.setStyle(
                "-fx-font-size:32px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#1E293B;"
        );

        Region titleUnderline = new Region();
        titleUnderline.setMinWidth(0);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#E57B16;-fx-background-radius:3;");

        Label subTitle = new Label("Overview of your team, training sessions, attendance and performance.");
        subTitle.setStyle(
                "-fx-font-size:16px;" +
                "-fx-text-fill:#64748B;"
        );

        Label coachInfo = new Label(coach == null
                ? "Coach profile is awaiting admin review."
                : "Name: " + coach.getCoach()
                        + "    |    Club: " + valueOrUnavailable(coach.getClubName())
                        + "    |    Specialization: " + valueOrUnavailable(coach.getSpecialization())
                        + "    |    Team: " + valueOrUnavailable(coach.getTeam())
                        + "    |    Status: " + valueOrUnavailable(coach.getStatus()));
        coachInfo.setWrapText(true);
        coachInfo.setStyle(
                "-fx-font-size:15px;" +
                "-fx-text-fill:#475569;"
        );

        VBox infoBar = new VBox(8, coachInfo);
        infoBar.setPadding(new Insets(18, 20, 18, 20));
        infoBar.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:14;"
        );

        List<Playermodel> teamPlayers = coach == null
                ? java.util.Collections.emptyList()
                : new PlayerController().getPlayersByTeam(coach.getTeam());
        PerformanceController performanceController = new PerformanceController();

        Label playersValue = new Label(String.valueOf(teamPlayers.size()));
        long attendanceCount = teamPlayers.stream()
                .map(player -> performanceController.getPerformance(player.getPlayer()))
                .filter(performance -> performance != null && performance.getAttendance() != null
                        && !performance.getAttendance().isBlank() && !"Not Rated".equalsIgnoreCase(performance.getAttendance()))
                .count();
        double averageRating = teamPlayers.stream()
                .map(player -> performanceController.getPerformance(player.getPlayer()))
                .filter(performance -> performance != null)
                .mapToDouble(performance -> performance.getRating())
                .average()
                .orElse(0.0);
        Label attendanceValue = new Label(attendanceCount + " / " + teamPlayers.size());
        Label trainingValue = new Label("5 This Week");
        Label ratingValue = new Label(String.format(java.util.Locale.US, "%.1f", averageRating));

        VBox playersBox = createStatCard("⚽", "PLAYERS", playersValue, "#FDE68A", "#D97706");
        VBox attendanceBox = createStatCard("✓", "ATTENDANCE", attendanceValue, "#DBEAFE", "#2563EB");
        VBox trainingBox = createStatCard("🏋", "TRAINING", trainingValue, "#EDE9FE", "#7C3AED");
        VBox ratingBox = createStatCard("★", "RATING", ratingValue, "#DCFCE7", "#15803D");

        HBox statsRow = new HBox(18, playersBox, attendanceBox, trainingBox, ratingBox);
        statsRow.setFillHeight(true);

        TableView<Playermodel> teamPlayersTable = new TableView<>();
        TableColumn<Playermodel, String> playerNameColumn = new TableColumn<>("Player");
        TableColumn<Playermodel, String> ageColumn = new TableColumn<>("Age");
        TableColumn<Playermodel, String> genderColumn = new TableColumn<>("Gender");
        TableColumn<Playermodel, String> ratingColumn = new TableColumn<>("Rating");
        TableColumn<Playermodel, String> attendanceColumn = new TableColumn<>("Attendance");
        playerNameColumn.setCellValueFactory(new PropertyValueFactory<>("player"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        ratingColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(
                String.format(java.util.Locale.US, "%.1f", performanceController.getPerformance(cell.getValue().getPlayer()).getRating())));
        attendanceColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(
                performanceController.getPerformance(cell.getValue().getPlayer()).getAttendance()));
        teamPlayersTable.getColumns().addAll(playerNameColumn, ageColumn, genderColumn, ratingColumn, attendanceColumn);
        teamPlayersTable.setPrefHeight(220);
        teamPlayersTable.getItems().setAll(teamPlayers);
        teamPlayersTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E2E8F0;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;"
        );

        Label teamPlayersTitle = new Label("Players in Your Team");
        teamPlayersTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#1E293B;");

        Label teamPlayersSubtitle = new Label("View the current players assigned to your team.");
        teamPlayersSubtitle.setStyle("-fx-text-fill:#64748B;");

        VBox teamPlayersBox = new VBox(10, teamPlayersTitle, teamPlayersSubtitle, teamPlayersTable);
        teamPlayersBox.setPadding(new Insets(18));
        styleSection(teamPlayersBox);

        Label todayTitle = new Label("Today's Training");
        todayTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#1E293B;");

        Label session1 = new Label("Morning Training     7:00 AM - 9:00 AM");
        Label session2 = new Label("Tactical Session     11:00 AM - 12:30 PM");
        Label session3 = new Label("Recovery & Stretching     4:00 PM - 5:00 PM");

        VBox todayBox = new VBox(12, todayTitle, session1, session2, session3);
        todayBox.setPadding(new Insets(18));
        todayBox.setPrefWidth(520);
        styleSection(todayBox);

        Label quickTitle = new Label("Quick Actions");
        quickTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#1E293B;");

        Button markAttendanceButton = new Button("Mark Attendance");
        markAttendanceButton.setPrefWidth(220);
        markAttendanceButton.setPrefHeight(40);
        markAttendanceButton.setStyle("-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:8;");

        Button updatePerformanceButton = new Button("Update Performance");
        updatePerformanceButton.setPrefWidth(220);
        updatePerformanceButton.setPrefHeight(40);
        updatePerformanceButton.setStyle("-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:8;");

        markAttendanceButton.setOnAction(e -> callBackAttendance.run());
        updatePerformanceButton.setOnAction(e -> callBackPerformance.run());

        VBox quickBox = new VBox(12, quickTitle, markAttendanceButton, updatePerformanceButton);
        quickBox.setPadding(new Insets(18));
        quickBox.setPrefWidth(300);
        styleSection(quickBox);

        HBox lowerSection = new HBox(20, todayBox, quickBox);

        VBox content = new VBox(20, pageTitle, titleUnderline, subTitle, infoBar, statsRow, teamPlayersBox, lowerSection);
        content.setAlignment(Pos.TOP_LEFT);
        content.setPadding(new Insets(25));
        content.setStyle("-fx-background-color:#F8FAFC;");

        root.setCenter(content);

        Scene dashboardScene = new Scene(root, 1440, 850);
        
        scene = dashboardScene;

        return scene;

}

private Scene buildClubRequestScene(
        Runnable callBackDashboard,
        Runnable callBackTournament,
        Runnable callBackPerformance,
        Runnable callBackLogin,
        Runnable callBackAttendance) {

    BorderPane root = new BorderPane();
    root.setStyle("-fx-background-color:#F8FAFC;");

    Button backButton = new Button("← Back");
    backButton.setPrefWidth(130);
    backButton.setPrefHeight(42);
    backButton.setStyle("-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:8;");
    backButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
            callBackDashboard,
            callBackTournament,
            callBackPerformance,
            callBackLogin,
            callBackAttendance
    )));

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

            Label location = new Label("Location: " + valueOrUnavailable(club.getLocation()));
            Label admin = new Label("Admin: " + valueOrUnavailable(club.getAdmin()));
            Label status = new Label("Status: " + valueOrUnavailable(club.getStatus()));
            status.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#16A34A;");

            Button requestButton = new Button("Send Request");
            requestButton.setPrefWidth(180);
            requestButton.setPrefHeight(38);
            requestButton.setStyle("-fx-background-color:#16A34A;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:6;");
            requestButton.setOnAction(e -> {
                Coach currentCoach = new CoachController().getCoachById(AuthController.getEmail());
                if (currentCoach == null) {
                    new Alert(Alert.AlertType.WARNING, "Coach profile not found.").showAndWait();
                    return;
                }

                boolean saved = new CoachController().saveClubJoinRequest(
                        currentCoach.getEmail() == null || currentCoach.getEmail().trim().isEmpty()
                                ? currentCoach.getCoach() : currentCoach.getEmail(),
                        club.getClubName()
                );

                if (saved) {
                    com.footballmanager.controller.NotificationController.addNotification(
                            com.footballmanager.controller.NotificationController.createCoachRequestReceivedNotification(
                                    currentCoach.getCoach(),
                                    club.getClubName()
                            )
                    );
                    new Alert(Alert.AlertType.INFORMATION, "Your club request has been sent to " + club.getClubName() + ".").showAndWait();
                    com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                            callBackDashboard,
                            callBackTournament,
                            callBackPerformance,
                            callBackLogin,
                            callBackAttendance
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

private String valueOrUnavailable(String value) {
        return value == null || value.isBlank() ? "Not assigned" : value;
}

}