package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.controller.TournamentController;
import com.footballmanager.dao.TeamDAO;
import com.footballmanager.dao.MatchDAO;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Tournament;
import com.footballmanager.model.Match;
import com.footballmanager.util.CategoryUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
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
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class CoachTournaments {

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

    private VBox createStatBox(String icon, String title, String value, String iconBackground, String accentColor) {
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
        titleLabel.setStyle("-fx-text-fill:#5F5C63;-fx-font-size:12px;-fx-font-weight:bold;");

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size:29px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        VBox textBox = new VBox(3, titleLabel, valueLabel);
        textBox.setAlignment(Pos.CENTER_LEFT);

        HBox top = new HBox(13, iconLabel, textBox);
        top.setAlignment(Pos.CENTER_LEFT);

        Region accentLine = new Region();
        accentLine.setPrefHeight(3);
        accentLine.setMaxWidth(Double.MAX_VALUE);
        accentLine.setStyle("-fx-background-color:" + accentColor + ";-fx-background-radius:4;");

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

    private void stylePanel(VBox box) {
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;"
        );
    }

    private Scene scene;

    public Scene getTournamentScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin,
            Runnable callBackAttendance) {
        return getTournamentScene(callBackDashboard, callBackTournament, callBackPerformance, callBackLogin, callBackAttendance, () -> {}, () -> {});
    }

    public Scene getTournamentScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin,
            Runnable callBackAttendance,
            Runnable callBackProfile) {
        return getTournamentScene(callBackDashboard, callBackTournament, callBackPerformance, callBackLogin, callBackAttendance, callBackProfile, () -> {});
    }

    public Scene getTournamentScene(
            Runnable callBackDashboard,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin,
            Runnable callBackAttendance,
            Runnable callBackProfile,
            Runnable callBackNotifications) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:27px;" +
                "-fx-text-fill:white;"
        );

        Label coachTitle = new Label("Coach");
        coachTitle.setStyle("-fx-font-size:19px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label panelLabel = new Label("Coach Panel");
        panelLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#D97919;");

        VBox logoText = new VBox(2, coachTitle, panelLabel);
        HBox logoBox = new HBox(12, logoIcon, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("✓", "Attendance", false, "#EEE5DC");
        Button tournamentButton = createSidebarButton("🏆", "Tournament", true, "#EEE5DC");
        Button performanceButton = createSidebarButton("📈", "Performance", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        Button profileButton = createSidebarButton("👤", "Profile", false, "#EEE5DC");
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

        Label adminCircle = new Label("C");
        adminCircle.setPrefSize(48, 48);
        adminCircle.setAlignment(Pos.CENTER);
        adminCircle.setStyle(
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

        HBox adminBox = new HBox(10, adminCircle, adminDetails, profileSpacer, adminArrow);
        adminBox.setAlignment(Pos.CENTER_LEFT);
        adminBox.setPadding(new Insets(12));
        adminBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#E5DED6;" +
                "-fx-border-radius:12;"
        );

        VBox leftPanel = new VBox(
                15,
                logoBox,
                new Region(),
                dashboardButton,
                attendanceButton,
                tournamentButton,
                performanceButton,
                notificationsButton,
                profileButton,
                clubRequestButton,
                sidebarSpacer,
                adminBox,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");
        root.setLeft(leftPanel);

        Coach coach = new CoachController().getCoachById(AuthController.getEmail());
        String coachTeam = coach == null ? "" : coach.getTeam();
        String coachCategory = new TeamDAO().findAll().stream()
            .filter(team -> team.getTeamName() != null && team.getTeamName().equalsIgnoreCase(coachTeam))
            .map(com.footballmanager.model.Team::getCategory).findFirst().orElse("");
        List<Tournament> visibleTournaments = new TournamentController().getTournament().stream()
            .filter(tournament -> matchesCategoryOrLegacyTeam(tournament, coachCategory, coachTeam))
                .collect(Collectors.toList());
        List<Match> visibleMatches = coachTeam == null || coachTeam.isBlank() ? List.of()
                : new MatchDAO().findForClub("", List.of(coachTeam));

        Label pageTitle = new Label("Tournament Schedule");
        pageTitle.setStyle("-fx-font-size:34px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Region titleUnderline = new Region();
        titleUnderline.setMinWidth(0);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setPrefWidth(9999);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#D97919;-fx-background-radius:5;");
        VBox.setVgrow(titleUnderline, Priority.ALWAYS);

        Label subtitle = new Label("View tournament details and track players from your team’s participating tournaments.");
        subtitle.setStyle("-fx-font-size:15px;-fx-text-fill:#6D6870;");

        VBox headerBox = new VBox(8, pageTitle, titleUnderline, subtitle);
        headerBox.setFillWidth(true);
        headerBox.setMaxWidth(Double.MAX_VALUE);

        long totalTournaments = visibleTournaments.size();
        long upcomingCount = visibleTournaments.stream()
                .filter(t -> Tournament.matchesStatus(t, "upcoming"))
                .count();
        long activeTeams = visibleTournaments.stream()
                .flatMap(t -> Arrays.stream(OptionalString(t.getTeams()).split(",")))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toCollection(HashSet::new)).size();

        VBox totalBox = createStatBox("🏆", "TOTAL TOURNAMENTS", String.valueOf(totalTournaments), "#EEE4F8", "#7C3AED");
        VBox upcomingBox = createStatBox("◷", "UPCOMING", String.valueOf(upcomingCount), "#E6F5EE", "#2B7A4B");
        VBox teamsBox = createStatBox("👥", "PARTICIPATING TEAMS", String.valueOf(activeTeams), "#FDE9D8", "#D97919");

        HBox statsRow = new HBox(18, totalBox, upcomingBox, teamsBox);
        HBox.setHgrow(totalBox, Priority.ALWAYS);
        HBox.setHgrow(upcomingBox, Priority.ALWAYS);
        HBox.setHgrow(teamsBox, Priority.ALWAYS);

        VBox tableSection = new VBox(16);
        stylePanel(tableSection);
        tableSection.setPadding(new Insets(18, 20, 20, 20));

        Label tableIcon = new Label("🏆");
        tableIcon.setPrefSize(45, 45);
        tableIcon.setAlignment(Pos.CENTER);
        tableIcon.setStyle("-fx-background-color:#EEE4F8;-fx-background-radius:50;-fx-font-size:20px;-fx-text-fill:#7C3AED;");

        Label tableTitle = new Label("Tournament List");
        tableTitle.setStyle("-fx-font-size:21px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label tableSubtitle = new Label("View tournaments involving your coaching team and their participating squads.");
        tableSubtitle.setStyle("-fx-font-size:13px;-fx-text-fill:#6D6870;");
        VBox tableHeading = new VBox(4, tableTitle, tableSubtitle);
        HBox tableHeader = new HBox(12, tableIcon, tableHeading);
        tableHeader.setAlignment(Pos.CENTER_LEFT);

        TableView<Tournament> tournamentTable = new TableView<>();
        tournamentTable.setPrefHeight(275);
        tournamentTable.setStyle("-fx-background-color:transparent;-fx-table-cell-border-color:transparent;-fx-border-color:transparent;");
        TableColumn<Tournament, String> nameColumn = column("Tournament", "tournament", 220);
        TableColumn<Tournament, String> startColumn = column("Start", "start", 130);
        TableColumn<Tournament, String> endColumn = column("End", "end", 130);
        TableColumn<Tournament, String> venueColumn = column("Venue", "venue", 180);
        TableColumn<Tournament, String> teamsColumn = column("Participating Teams", "teams", 360);
        TableColumn<Tournament, String> statusColumn = column("Status", "status", 130);
        tournamentTable.getColumns().addAll(nameColumn, startColumn, endColumn, venueColumn, teamsColumn, statusColumn);
        tournamentTable.getItems().setAll(visibleTournaments);

        Label details = new Label("Select a tournament to view details.");
        details.setWrapText(true);
        details.setStyle("-fx-font-size:15px;-fx-text-fill:#475569;");

        VBox playersSection = new VBox(14);
        stylePanel(playersSection);
        playersSection.setPadding(new Insets(18, 20, 20, 20));

        Label playersTitle = new Label("Players Assigned From Participating Teams");
        playersTitle.setStyle("-fx-font-size:21px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        TableView<Playermodel> playerTable = new TableView<>();
        playerTable.setPrefHeight(260);
        playerTable.setStyle("-fx-background-color:transparent;-fx-table-cell-border-color:transparent;-fx-border-color:transparent;");
        playerTable.getColumns().addAll(
                column("Player", "player", 220),
                column("Age", "age", 100),
                column("Gender", "gender", 130),
                column("Team", "team", 180),
                column("Status", "status", 130));

        List<Playermodel> allPlayers = new PlayerController().getPlayers();
        tournamentTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
            if (selected == null) {
                details.setText("Select a tournament to view details.");
                playerTable.getItems().clear();
                return;
            }
            details.setText("Tournament: " + value(selected.getTournament())
                    + "    |    Dates: " + value(selected.getStart()) + " - " + value(selected.getEnd())
                    + "    |    Venue: " + value(selected.getVenue())
                    + "    |    Status: " + value(selected.getStatus())
                    + "    |    Teams: " + value(selected.getTeams()));
            Set<String> teams = participatingTeams(selected.getTeams());
            playerTable.getItems().setAll(allPlayers.stream()
                    .filter(player -> teams.contains(value(player.getTeam())))
                    .filter(player -> "Approved".equalsIgnoreCase(player.getRequestStatus())
                            || "Active".equalsIgnoreCase(player.getStatus()))
                    .collect(Collectors.toList()));
        });
        if (!visibleTournaments.isEmpty()) {
            tournamentTable.getSelectionModel().selectFirst();
        }

        playersSection.getChildren().addAll(playersTitle, details, playerTable);
        tableSection.getChildren().addAll(tableHeader, tournamentTable);

        VBox matchSection = new VBox(14);
        stylePanel(matchSection); matchSection.setPadding(new Insets(18, 20, 20, 20));
        Label matchTitle = new Label("My Team Matches");
        matchTitle.setStyle("-fx-font-size:21px;-fx-font-weight:bold;-fx-text-fill:#252531;");
        TableView<Match> matchTable = new TableView<>();
        matchTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        matchTable.setPlaceholder(new Label("No matches scheduled for your coaching team."));
        matchTable.getColumns().addAll(
                column("Match", "matchTitle", 220), column("Tournament", "tournamentName", 180),
                column("Venue", "venueName", 180), column("Date / Time", "matchDate", 180),
                column("Status", "status", 120));
        matchTable.getItems().setAll(visibleMatches);
        matchSection.getChildren().addAll(matchTitle, matchTable);
        Tab tournamentTab = new Tab("Tournaments", new VBox(16, tableSection, playersSection)); tournamentTab.setClosable(false);
        Tab matchesTab = new Tab("My Matches", matchSection); matchesTab.setClosable(false);
        TabPane tabs = new TabPane(tournamentTab, matchesTab);
        VBox content = new VBox(22, headerBox, statsRow, tabs);
        content.setPadding(new Insets(30, 30, 35, 30));

        root.setCenter(content);
        scene = new Scene(root, 1440, 850);
        
        return scene;
    }

    private <T> TableColumn<T, String> column(String title, String property, double width) {
        TableColumn<T, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

    private boolean containsTeam(String teams, String team) {
        return !team.isBlank() && participatingTeams(teams).contains(team.trim());
    }

    private boolean matchesCategoryOrLegacyTeam(Tournament tournament, String memberCategory, String memberTeam) {
        if (tournament.getCategory() != null && !tournament.getCategory().isBlank()) {
            return sameCategory(tournament.getCategory(), memberCategory);
        }
        return containsTeam(tournament.getTeams(), memberTeam)
            || sameCategory(tournament.getTeams(), memberCategory);
    }

    private boolean sameCategory(String first, String second) { return CategoryUtil.matches(first, second); }

    private Set<String> participatingTeams(String teams) {
        if (teams == null || teams.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(teams.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toSet());
    }

    private String value(String value) {
        return value == null || value.isBlank() ? "Not available" : value;
    }

    private String OptionalString(String value) {
        return value == null ? "" : value;
    }
}
