package com.footballmanager.view;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.ClubController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.controller.NotificationController;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.concurrent.Task;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class ClubAdminDashboard {

    private Button createSidebarButton(String icon, String text, String baseColor, String hoverColor) {
        Button button = new Button(icon + "  " + text);
        button.setPrefWidth(220);
        button.setPrefHeight(45);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setGraphicTextGap(10);
        button.setStyle(
                "-fx-background-color:" + baseColor + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 18;" +
                "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color:" + hoverColor + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 18;" +
                "-fx-cursor:hand;" +
                "-fx-effect:dropshadow(gaussian, rgba(59,130,246,0.35), 12, 0.25, 0, 3);"
        ));

        button.setOnMouseExited(e -> button.setStyle(
                "-fx-background-color:" + baseColor + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 18;" +
                "-fx-cursor:hand;"
        ));

        return button;
    }

    private Button createSidebarButton(
            String icon,
            String text,
            boolean active,
            String hoverColor) {
        return createSidebarButton(icon, text, active, false, hoverColor);
    }

    private Button createSidebarButton(
            String icon,
            String text,
            boolean active,
            boolean disabled,
            String hoverColor) {

        Button button = new Button(icon + "   " + text);

        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setDisable(disabled);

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
                "-fx-text-fill:#403D3A;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;";

        String disabledStyle =
                "-fx-background-color:#F0E5DB;" +
                "-fx-text-fill:#8B817A;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:default;" +
                "-fx-opacity:1;";

        button.setStyle(disabled ? disabledStyle : (active ? activeStyle : inactiveStyle));

        button.setOnMouseEntered(e -> {
            if (!button.isDisabled() && !active) {
                button.setStyle(
                        "-fx-background-color:" + hoverColor + ";" +
                        "-fx-text-fill:#6B5240;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            if (!button.isDisabled() && !active) {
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
                "-fx-background-color:#FFFDFC;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#EBDCCE;" +
                "-fx-border-radius:14;"
        );

        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private void styleSection(VBox box) {
        box.setStyle(
                "-fx-background-color:#FFFDFC;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#EBDCCE;" +
                "-fx-border-radius:15;"
        );
    }

    // =============================================================
    // CONSTANTS
    // =============================================================

    private static final int FEE_PER_PLAYER = 5000;

    private Scene scene;

    // =============================================================
    // DASHBOARD
    // =============================================================

    public Scene getDashboardScene(
            Runnable callBackDashboard,
            Runnable callBackLogin,
            Runnable callBackCoaches,
            Runnable callBackPlayers) {
        return getDashboardScene(callBackDashboard, callBackLogin, callBackCoaches, callBackPlayers, () -> {});
    }

    public Scene getDashboardScene(
            Runnable callBackDashboard,
            Runnable callBackLogin,
            Runnable callBackCoaches,
            Runnable callBackPlayers,
            Runnable callBackNotifications) {

        // =========================================================
        // MAIN LAYOUT
        // =========================================================

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:#FFF9F4;"
        );

        // =========================================================
        // LEFT PANEL
        // =========================================================

        Label logoIcon = new Label("⚽");
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setPrefSize(58, 58);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label clubName = new Label("Club Admin");
        clubName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#2D303B;"
        );

        Label adminLabel = new Label("Admin Panel");
        adminLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#E97808;"
        );

        VBox brandText = new VBox(2, clubName, adminLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", true, "#EEE5DC");
        Button coachesButton = createSidebarButton("♧", "Coaches", false, "#EEE5DC");
        Button playersButton = createSidebarButton("⚽", "Players", false, "#EEE5DC");
        boolean clubApproved = findApprovedClub() != null;
        Button clubRequestButton = createSidebarButton("✉", "Club Request", false, clubApproved, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        notificationsButton.setDisable(false);

        Club approvedClub = findApprovedClub();
        Button profileButton = createSidebarButton("👤", "Profile", false, approvedClub == null, "#EEE5DC");

        profileButton.setOnAction(e -> {
            Club club = findApprovedClub();

            if (club == null) {
                new Alert(
                        Alert.AlertType.WARNING,
                        "Club profile is not available until the sports association approves the club request."
                ).showAndWait();
                return;
            }

            com.footballmanager.util.NavigationManager.getInstance().navigate(buildClubProfileScene(club));
        });

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        coachesButton.setOnAction(e -> callBackCoaches.run());
        playersButton.setOnAction(e -> callBackPlayers.run());
        notificationsButton.setOnAction(e -> callBackNotifications.run());
        logoutButton.setOnAction(e -> callBackLogin.run());

        clubRequestButton.setOnAction(e -> {

            if (findApprovedClub() != null) {
                new Alert(
                        Alert.AlertType.INFORMATION,
                        "This club has already been approved. The club request form is locked."
                ).showAndWait();
                return;
            }

            ClubRequest clubRequest = new ClubRequest();
            Scene requestScene = clubRequest.getClubRequestScene(callBackDashboard);
            com.footballmanager.util.NavigationManager.getInstance().navigate(requestScene);
        });

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                coachesButton,
                playersButton,
                profileButton,
                notificationsButton,
                clubRequestButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#FFF4EA;-fx-border-color:#ECDDD0;-fx-border-width:0 1 0 0;");

        root.setLeft(leftPanel);

        // =========================================================
        // PAGE TITLE
        // =========================================================

        Label pageTitle = new Label("Club Dashboard");
        pageTitle.setStyle(
                "-fx-font-size:32px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#1E293B;"
        );

        Region titleUnderline = new Region();
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMinWidth(0);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#E88720;-fx-background-radius:5;");

        Label subTitle = new Label("Manage members, teams, coaches, players and payments.");
        subTitle.setStyle(
                "-fx-font-size:16px;" +
                "-fx-text-fill:#64748B;"
        );

        Label playerValue = new Label("0");
        Label teamValue = new Label("0");
        Label coachValue = new Label("0");
        Label feeValue = new Label("₹0");

        VBox playerBox = createStatCard("⚽", "PLAYERS", playerValue, "#FDE68A", "#D97706");
        VBox teamBox = createStatCard("🏟", "TEAMS", teamValue, "#DBEAFE", "#2563EB");
        VBox coachBox = createStatCard("🧑‍🏫", "COACHES", coachValue, "#EDE9FE", "#7C3AED");
        VBox feeBox = createStatCard("₹", "FEES", feeValue, "#DCFCE7", "#15803D");

        HBox statsRow = new HBox(18, playerBox, teamBox, coachBox, feeBox);
        statsRow.setFillHeight(true);

        // =========================================================
        // PLAYER TABLE
        // =========================================================

        Label tableTitle =
                new Label("Players Overview");

        tableTitle.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#1E293B;"
        );

        Label tableSubtitle =
                new Label(
                        "View the current players registered under the club."
                );

        tableSubtitle.setStyle(
                "-fx-text-fill:#64748B;"
        );

        TableView<Playermodel> clubTable =
                new TableView<>();

        clubTable.setPrefHeight(350);

        clubTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E2E8F0;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;"
        );

        // =========================================================
        // TABLE COLUMNS
        // =========================================================

        TableColumn<Playermodel, String> playerCol =
                new TableColumn<>("Player");

        TableColumn<Playermodel, String> ageCol =
                new TableColumn<>("Age");

        TableColumn<Playermodel, String> genderCol =
                new TableColumn<>("Gender");

        TableColumn<Playermodel, String> clubNameCol =
                new TableColumn<>("Club");

        TableColumn<Playermodel, String> teamCol =
                new TableColumn<>("Team");

        TableColumn<Playermodel, String> statusCol =
                new TableColumn<>("Status");

        TableColumn<Playermodel, String> actionCol =
                new TableColumn<>("Action");

        playerCol.setPrefWidth(220);
        ageCol.setPrefWidth(150);
        genderCol.setPrefWidth(150);
        clubNameCol.setPrefWidth(180);
        teamCol.setPrefWidth(220);
        statusCol.setPrefWidth(180);
        actionCol.setPrefWidth(180);

        // =========================================================
        // CELL VALUE FACTORIES
        // =========================================================

        playerCol.setCellValueFactory(
                new PropertyValueFactory<>("player")
        );

        ageCol.setCellValueFactory(
                new PropertyValueFactory<>("age")
        );

        genderCol.setCellValueFactory(
                new PropertyValueFactory<>("gender")
        );

        clubNameCol.setCellValueFactory(
                new PropertyValueFactory<>("clubName")
        );

        teamCol.setCellValueFactory(
                new PropertyValueFactory<>("team")
        );

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        actionCol.setCellValueFactory(
                new PropertyValueFactory<>("action")
        );

        actionCol.setCellFactory(column -> new TableCell<>() {
            private final Button approveButton = new Button("Approve");
            private final Button rejectButton = new Button("Reject");
            private final HBox actions = new HBox(6, approveButton, rejectButton);

            {
                actions.setAlignment(Pos.CENTER_LEFT);
                approveButton.setStyle("-fx-background-color:#E97808;-fx-text-fill:white;-fx-font-size:11px;-fx-font-weight:bold;-fx-background-radius:8;-fx-cursor:hand;");
                rejectButton.setStyle("-fx-background-color:#FFF4EA;-fx-text-fill:#B64D26;-fx-font-size:11px;-fx-font-weight:bold;-fx-background-radius:8;-fx-border-color:#EACDBB;-fx-border-radius:8;-fx-cursor:hand;");
                approveButton.setOnAction(e -> updateRequest(true));
                rejectButton.setOnAction(e -> updateRequest(false));
            }

            private void updateRequest(boolean approved) {
                Playermodel player = getTableView().getItems().get(getIndex());
                Club club = findApprovedClub();
                if (player == null || club == null) return;
                if (approved) {
                    player.setClubName(club.getClubName());
                    player.setRequestStatus("Approved");
                    player.setStatus("Active");
                    NotificationController.addNotification(NotificationController.createClubRequestApprovedNotification(
                            player.getPlayer(),
                            club.getClubName()
                    ));
                } else {
                    player.setClubName("");
                    player.setRequestStatus("Rejected");
                    player.setStatus("Inactive");
                    NotificationController.addNotification(NotificationController.createClubRequestRejectedNotification(
                            player.getPlayer(),
                            club.getClubName()
                    ));
                }
                if (new PlayerController().updatePlayer(player)) {
                    getTableView().getItems().remove(player);
                } else {
                    new Alert(Alert.AlertType.ERROR, "Could not update the player request. Please try again.").showAndWait();
                }
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getIndex() < 0 || getIndex() >= getTableView().getItems().size()) {
                    setGraphic(null);
                    return;
                }
                Playermodel player = getTableView().getItems().get(getIndex());
                boolean pending = "Pending".equalsIgnoreCase(player.getRequestStatus())
                        || "Pending".equalsIgnoreCase(player.getStatus());
                setGraphic(pending ? actions : null);
            }
        });

        clubTable.getColumns().addAll(
                playerCol,
                ageCol,
                genderCol,
                clubNameCol,
                teamCol,
                statusCol,
                actionCol
        );

        // =========================================================
        // CONTROLLERS
        // =========================================================

        PlayerController playerController =
                new PlayerController();

        CoachController coachController =
                new CoachController();

        // =========================================================
        // LOAD PLAYERS
        // =========================================================

        Task<List<Playermodel>> loadPlayersTask =
                new Task<>() {

                    @Override
                    protected List<Playermodel> call() {

                        return playerController.getPlayers();
                    }
                };

        loadPlayersTask.setOnSucceeded(e -> {

            List<Playermodel> players =
                    loadPlayersTask.getValue();

            if (players == null) {

                players =
                        new java.util.ArrayList<>();
            }

            // -----------------------------------------------------
            // PUT PLAYERS IN TABLE
            // -----------------------------------------------------

            List<Playermodel> clubPlayers = filterClubPlayersForCurrentClub(players);

            clubTable.getItems().setAll(clubPlayers);

            updatePlayerStats(
                    clubPlayers,
                    playerValue,
                    teamValue,
                    feeValue
            );
        });

        loadPlayersTask.setOnFailed(e -> {

            new Alert(
                    Alert.AlertType.ERROR,
                    "Players could not be loaded from Firebase."
            ).showAndWait();
        });

        Thread loadPlayersThread =
                new Thread(
                        loadPlayersTask,
                        "load-club-admin-players"
                );

        loadPlayersThread.setDaemon(true);

        loadPlayersThread.start();

        // =========================================================
        // LOAD COACHES
        // =========================================================

        TableView<Coach> coachOverviewTable = new TableView<>();
        coachOverviewTable.setPrefHeight(220);
        coachOverviewTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E2E8F0;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;"
        );

        TableColumn<Coach, String> coachOverviewNameCol = new TableColumn<>("Coach");
        TableColumn<Coach, String> coachOverviewClubCol = new TableColumn<>("Club");
        TableColumn<Coach, String> coachOverviewTeamCol = new TableColumn<>("Team");
        TableColumn<Coach, String> coachOverviewStatusCol = new TableColumn<>("Status");

        coachOverviewNameCol.setCellValueFactory(new PropertyValueFactory<>("coach"));
        coachOverviewClubCol.setCellValueFactory(new PropertyValueFactory<>("clubName"));
        coachOverviewTeamCol.setCellValueFactory(new PropertyValueFactory<>("team"));
        coachOverviewStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        coachOverviewTable.getColumns().addAll(
                coachOverviewNameCol,
                coachOverviewClubCol,
                coachOverviewTeamCol,
                coachOverviewStatusCol
        );

        Task<List<Coach>> loadCoachesTask =
                new Task<>() {

                    @Override
                    protected List<Coach> call() {

                        return coachController.getCoaches();
                    }
                };

        loadCoachesTask.setOnSucceeded(e -> {

            List<Coach> coaches =
                    loadCoachesTask.getValue();

            if (coaches == null) {

                coachValue.setText("0");
                coachOverviewTable.getItems().clear();
                return;
            }

            List<Coach> clubCoaches = filterClubCoachesForCurrentClub(coaches);
            coachOverviewTable.getItems().setAll(clubCoaches);
            coachValue.setText(String.valueOf(clubCoaches.size()));
        });

        loadCoachesTask.setOnFailed(e -> {

            coachValue.setText("0");

            new Alert(
                    Alert.AlertType.ERROR,
                    "Coaches could not be loaded from Firebase."
            ).showAndWait();
        });

        Thread loadCoachesThread =
                new Thread(
                        loadCoachesTask,
                        "load-club-admin-coaches"
                );

        loadCoachesThread.setDaemon(true);

        loadCoachesThread.start();

        // =========================================================
        // SELECT PLAYER
        // =========================================================

        /* Direct player creation is intentionally disabled; players arrive through registration requests. */
        /*

            if (
                    playerField.getText()
                            .trim().isEmpty()
                    ||
                    ageField.getText()
                            .trim().isEmpty()
                    ||
                    genderField.getText()
                            .trim().isEmpty()
                    ||
                    teamField.getValue() == null
                    ||
                    statusField.getText()
                            .trim().isEmpty()
                    ||
                    actionField.getText()
                            .trim().isEmpty()
            ) {

                new Alert(
                        Alert.AlertType.WARNING,
                        "Please fill in all player fields."
                ).showAndWait();

                return;
            }

            boolean saved =
                    playerController.savePlayer(
                            playerField.getText().trim(),
                            ageField.getText().trim(),
                            genderField.getText().trim(),
                            teamField.getValue(),
                            statusField.getText().trim(),
                            actionField.getText().trim()
                    );

            if (saved) {

                List<Playermodel> players =
                        playerController.getPlayers();

                if (players == null) {

                    players =
                            new java.util.ArrayList<>();
                }

                clubTable.getItems().setAll(
                        players
                );

                updatePlayerStats(
                        players,
                        playerValue,
                        teamValue,
                        feeValue
                );

                clearFields(
                        playerField,
                        ageField,
                        genderField,
                        teamField,
                        statusField,
                        actionField
                );

            } else {

                new Alert(
                        Alert.AlertType.ERROR,
                        "Player could not be saved to Firebase."
                ).showAndWait();
            }
        }); */

        // =========================================================
        // TABLE BOX
        // =========================================================

        VBox tableBox =
                new VBox(
                        10,
                        tableTitle,
                        tableSubtitle,
                        clubTable
                );

        tableBox.setPadding(
                new Insets(20)
        );

        styleSection(tableBox);

        Label coachOverviewTitle = new Label("Coach Overview");
        coachOverviewTitle.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#1E293B;"
        );

        Label coachOverviewSubtitle = new Label(
                "Review coaches assigned to the club, their teams, and approval status."
        );
        coachOverviewSubtitle.setStyle("-fx-text-fill:#64748B;");

        VBox coachOverviewBox = new VBox(10, coachOverviewTitle, coachOverviewSubtitle, coachOverviewTable);
        coachOverviewBox.setPadding(new Insets(20));
        styleSection(coachOverviewBox);

        // =========================================================
        // MAIN CONTENT
        // =========================================================

        VBox mainContent =
                new VBox(
                        20,
                        pageTitle,
                        titleUnderline,
                        subTitle,
                        statsRow,
                        tableBox,
                        coachOverviewBox
                );

        mainContent.setPadding(
                new Insets(25)
        );

        mainContent.setAlignment(
                Pos.TOP_LEFT
        );

        // =========================================================
        // SCROLL PANE
        // =========================================================

        ScrollPane scrollPane =
                new ScrollPane(
                        mainContent
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
                "-fx-background-color:#F8FAFC;"
        );

        root.setCenter(
                scrollPane
        );

        // =========================================================
        // SCENE
        // =========================================================

        scene =
                new Scene(
                        root,
                        1440,
                        850
                );

        

        return scene;
    }

    // =============================================================
    // UPDATE PLAYER / TEAM / FEE COUNTS
    // =============================================================

    private void updatePlayerStats(
            List<Playermodel> players,
            Label playerValue,
            Label teamValue,
            Label feeValue) {

        if (players == null) {

            playerValue.setText("0");
            teamValue.setText("0");
            feeValue.setText("₹0");

            return;
        }

        // ---------------------------------------------------------
        // TOTAL PLAYERS
        // ---------------------------------------------------------

        int totalPlayers =
                players.size();

        // ---------------------------------------------------------
        // UNIQUE TEAMS
        // ---------------------------------------------------------

        Set<String> teams =
                new HashSet<>();

        for (Playermodel player : players) {

            if (
                    player != null
                    &&
                    player.getTeam() != null
                    &&
                    !player.getTeam()
                            .trim()
                            .isEmpty()
            ) {

                teams.add(
                        player.getTeam()
                                .trim()
                );
            }
        }

        int totalTeams =
                teams.size();

        // ---------------------------------------------------------
        // TOTAL FEES
        // ---------------------------------------------------------

        int totalFees =
                totalPlayers *
                FEE_PER_PLAYER;

        // ---------------------------------------------------------
        // UPDATE CARDS
        // ---------------------------------------------------------

        playerValue.setText(
                String.valueOf(totalPlayers)
        );

        teamValue.setText(
                String.valueOf(totalTeams)
        );

        feeValue.setText(
                "₹" + totalFees
        );
    }

    // =============================================================
    // CLEAR PLAYER FORM
    // =============================================================

    private void clearFields(
            TextField playerField,
            TextField ageField,
            TextField genderField,
            ComboBox<String> teamField,
            TextField statusField,
            TextField actionField) {

        playerField.clear();

        ageField.clear();

        genderField.clear();

        teamField.setValue(null);

        statusField.clear();

        actionField.clear();
    }

    public static boolean matchesLoggedInAdmin(Club club, String currentEmail) {
        if (club == null || currentEmail == null) {
            return false;
        }

        String trimmedEmail = currentEmail.trim();
        if (trimmedEmail.isEmpty()) {
            return false;
        }

        String clubEmail = club.getEmail();
        String adminName = club.getAdmin();

        return (clubEmail != null && clubEmail.equalsIgnoreCase(trimmedEmail))
                || (adminName != null && adminName.equalsIgnoreCase(trimmedEmail));
    }

    public Club findClubForCurrentAdmin() {
        String currentEmail = AuthController.getEmail();
        if (currentEmail == null) {
            return null;
        }

        String trimmedEmail = currentEmail.trim();
        if (trimmedEmail.isEmpty()) {
            return null;
        }

        List<Club> clubs = new ClubController().getClubs();
        if (clubs == null) {
            return null;
        }

        return clubs.stream()
                .filter(club -> matchesLoggedInAdmin(club, trimmedEmail))
                .findFirst()
                .orElse(null);
    }

    public Club findApprovedClub() {
        Club currentClub = findClubForCurrentAdmin();

        if (currentClub != null && "Approved".equalsIgnoreCase(currentClub.getStatus())) {
            return currentClub;
        }

        return null;
    }

    private List<Playermodel> filterClubPlayersForCurrentClub(List<Playermodel> players) {
        Club currentClub = findApprovedClub();
        if (players == null || currentClub == null || currentClub.getClubName() == null || currentClub.getClubName().trim().isEmpty()) {
            return java.util.Collections.emptyList();
        }

        String currentClubName = currentClub.getClubName().trim();

        return players.stream()
                .filter(player -> player != null && player.getClubName() != null && !player.getClubName().trim().isEmpty())
                .filter(player -> currentClubName.equalsIgnoreCase(player.getClubName().trim()))
                .filter(player -> "Pending".equalsIgnoreCase(player.getRequestStatus())
                        || "Approved".equalsIgnoreCase(player.getRequestStatus())
                        || "Pending".equalsIgnoreCase(player.getStatus())
                        || "Active".equalsIgnoreCase(player.getStatus()))
                .toList();
    }

    private List<Coach> filterClubCoachesForCurrentClub(List<Coach> coaches) {
        Club currentClub = findApprovedClub();
        if (coaches == null || currentClub == null || currentClub.getClubName() == null || currentClub.getClubName().trim().isEmpty()) {
            return java.util.Collections.emptyList();
        }

        String currentClubName = currentClub.getClubName().trim();

        return coaches.stream()
                .filter(coach -> coach != null && coach.getClubName() != null && !coach.getClubName().trim().isEmpty())
                .filter(coach -> currentClubName.equalsIgnoreCase(coach.getClubName().trim()))
                .filter(coach -> "Pending".equalsIgnoreCase(coach.getRequestStatus())
                        || "Approved".equalsIgnoreCase(coach.getRequestStatus())
                        || "Pending".equalsIgnoreCase(coach.getStatus())
                        || "Active".equalsIgnoreCase(coach.getStatus()))
                .toList();
    }

    public Scene buildClubProfileScene(Club club) {
        BorderPane root = new BorderPane();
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

        Label clubTitle = new Label("Club Admin");
        clubTitle.setStyle(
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

        VBox brandText = new VBox(2, clubTitle, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        dashboardButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
        )));

        Button coachesButton = createSidebarButton("♧", "Coaches", false, "#EEE5DC");
        coachesButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Coaches().getCoachesScene(
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Coaches().getCoachesScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Players().getPlayersScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                                )),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Players().getPlayersScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
        )));

        Button playersButton = createSidebarButton("⚽", "Players", false, "#EEE5DC");
        playersButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Players().getPlayersScene(
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Coaches().getCoachesScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
        )));

        Button clubRequestButton = createSidebarButton("📩", "Club Request", false, "#EEE5DC");
        clubRequestButton.setDisable(true);

        Button profileButton = createSidebarButton("👤", "Profile", true, "#EEE5DC");
        profileButton.setDisable(false);
        profileButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(buildClubProfileScene(club)));

        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        notificationsButton.setDisable(false);
        notificationsButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(new ClubAdminNotifications().getClubAdminNotificationsScene(
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Coaches().getCoachesScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Players().getPlayersScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                                )),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(new Players().getPlayersScene(
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(getDashboardScene(
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                        )),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene),
                        () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
                )),
                () -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene)
        )));

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setOnAction(e -> com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene));

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                coachesButton,
                playersButton,
                profileButton,
                notificationsButton,
                clubRequestButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");
        root.setLeft(leftPanel);

        Label pageTitle = new Label("Club Profile");
        pageTitle.setStyle("-fx-font-size:32px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Region titleUnderline = new Region();
        titleUnderline.setMinWidth(0);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#E57B16;-fx-background-radius:3;");

        Label subtitle = new Label("Approved club information");
        subtitle.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5A57;");

        VBox header = new VBox(8, pageTitle, titleUnderline, subtitle);
        header.setFillWidth(true);

        Label clubName = new Label(club.getClubName() == null ? "N/A" : club.getClubName());
        clubName.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label status = new Label("Status: " + (club.getStatus() == null ? "Approved" : club.getStatus()));
        status.setStyle(
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#166534;" +
                "-fx-background-color:#DCFCE7;" +
                "-fx-background-radius:20;" +
                "-fx-padding:8 12 8 12;"
        );

        String clubNameValue = club.getClubName() == null ? "" : club.getClubName();
        List<com.footballmanager.model.Playermodel> clubPlayers = new PlayerController().getPlayersByClub(clubNameValue);
        List<com.footballmanager.model.Coach> clubCoaches = new CoachController().getCoachesByClub(clubNameValue);
        int playerCount = clubPlayers == null ? 0 : clubPlayers.size();
        int coachCount = clubCoaches == null ? 0 : clubCoaches.size();
        int teamCount = clubPlayers == null ? 0 : new java.util.HashSet<>(clubPlayers.stream()
                .filter(p -> p != null && p.getTeam() != null && !p.getTeam().trim().isEmpty())
                .map(p -> p.getTeam().trim())
                .collect(java.util.stream.Collectors.toList())).size();

        Label playersValue = new Label(String.valueOf(playerCount));
        Label coachesValue = new Label(String.valueOf(coachCount));
        Label teamsValue = new Label(String.valueOf(teamCount));

        VBox playerSummary = createStatCard("⚽", "PLAYERS", playersValue, "#FDE68A", "#D97706");
        VBox coachSummary = createStatCard("🧑‍🏫", "COACHES", coachesValue, "#EDE9FE", "#7C3AED");
        VBox teamSummary = createStatCard("🏟", "TEAMS", teamsValue, "#DBEAFE", "#2563EB");

        HBox statRow = new HBox(18, playerSummary, coachSummary, teamSummary);
        statRow.setFillHeight(true);
        HBox.setHgrow(playerSummary, Priority.ALWAYS);
        HBox.setHgrow(coachSummary, Priority.ALWAYS);
        HBox.setHgrow(teamSummary, Priority.ALWAYS);

        Label location = new Label("Location: " + (club.getLocation() == null ? "N/A" : club.getLocation()));
        Label admin = new Label("Admin: " + (club.getAdmin() == null ? "N/A" : club.getAdmin()));
        Label email = new Label("Email: " + (club.getEmail() == null ? "N/A" : club.getEmail()));
        Label phone = new Label("Phone: " + (club.getPhone() == null ? "N/A" : club.getPhone()));
        Label foundedYear = new Label("Founded Year: " + (club.getFoundedYear() == null ? "N/A" : club.getFoundedYear()));
        Label description = new Label("Description: " + (club.getDescription() == null ? "N/A" : club.getDescription()));
        Label action = new Label("Action: " + (club.getAction() == null ? "Approved" : club.getAction()));

        Label[] detailLabels = {location, admin, email, phone, foundedYear, description, action};
        for (Label detail : detailLabels) {
            detail.setWrapText(true);
            detail.setStyle("-fx-font-size:15px;-fx-text-fill:#2F2F35;-fx-line-spacing:4px;");
        }

        VBox profileHeader = new VBox(10, clubName, status);
        profileHeader.setPadding(new Insets(0, 0, 10, 0));

        VBox infoBox = new VBox(12, profileHeader, location, admin, email, phone, foundedYear, description, action);
        infoBox.setPadding(new Insets(25));
        infoBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:15;" +
                "-fx-border-radius:15;"
        );

        VBox content = new VBox(20, header, statRow, infoBox);
        content.setPadding(new Insets(25));

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color:#FAF8F5;-fx-padding:0;");

        root.setCenter(scrollPane);
        return new Scene(root, 1440, 850);
    }
}
