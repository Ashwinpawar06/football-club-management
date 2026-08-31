package com.footballmanager.view;

import com.footballmanager.model.Club;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.concurrent.Task;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SportsAssociationDashboard {

    private Scene scene;

    // =========================================================
    // SIDEBAR BUTTON
    // =========================================================

    private Button createSidebarButton(
            String icon,
            String text,
            boolean active,
            String hoverColor) {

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

    // =========================================================
    // STAT CARD
    // =========================================================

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

    // =========================================================
    // SECTION CARD
    // =========================================================

    private void styleSection(VBox box) {
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;"
        );
    }

    // =========================================================
    // DASHBOARD
    // =========================================================

    public Scene getDashboardScene(
            Runnable callBackLogin,
            Runnable callBackClubs,
            Runnable callBackTournaments,
            Runnable callBackNotifications) {

        // =====================================================
        // LEFT SIDEBAR
        // =====================================================

        Label logoIcon = new Label("⚽");
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setPrefSize(58, 58);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label associationName = new Label("Sports Association");
        associationName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label adminLabel = new Label("Admin Panel");
        adminLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, associationName, adminLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton =
                createSidebarButton("▦", "Dashboard", true, "#EEE5DC");

        Button clubsButton =
                createSidebarButton("♧", "Clubs", false, "#EEE5DC");

        Button tournamentsButton =
                createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");

        Button notificationsButton =
                createSidebarButton("♢", "Notifications", false, "#EEE5DC");

        clubsButton.setOnAction(e -> callBackClubs.run());
        tournamentsButton.setOnAction(e -> callBackTournaments.run());
        notificationsButton.setOnAction(e -> callBackNotifications.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setOnAction(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                clubsButton,
                tournamentsButton,
                notificationsButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle(
                "-fx-background-color:#F3E9DF;"
        );

        // =====================================================
        // MAIN ROOT
        // =====================================================

        BorderPane root = new BorderPane();
        root.setLeft(leftPanel);
        root.setStyle("-fx-background-color:#FAF8F5;");

        // =====================================================
        // TOP HEADER
        // =====================================================

        Label pageTitle = new Label("Association Dashboard");
        pageTitle.setStyle(
                "-fx-font-size:31px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Region titleUnderline = new Region();
        titleUnderline.setPrefWidth(64);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setStyle(
                "-fx-background-color:#E57B16;" +
                "-fx-background-radius:3;"
        );

        VBox titleBox = new VBox(7, pageTitle, titleUnderline);

        Label subtitle = new Label(
                "Overview of clubs, requests, tournaments and players."
        );
        subtitle.setStyle(
                "-fx-font-size:14px;" +
                "-fx-text-fill:#66636A;"
        );

        VBox heading = new VBox(8, titleBox, subtitle);

        // Date card
        Label calendarIcon = new Label("▣");
        calendarIcon.setStyle(
                "-fx-font-size:22px;" +
                "-fx-text-fill:#252531;"
        );

        Label dateValue = new Label(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("dd MMM yyyy")
                )
        );
        dateValue.setStyle(
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label dayValue = new Label(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("EEEE")
                )
        );
        dayValue.setStyle(
                "-fx-font-size:12px;" +
                "-fx-text-fill:#66636A;"
        );

        VBox dateText = new VBox(3, dateValue, dayValue);

        HBox dateCard = new HBox(12, calendarIcon, dateText);
        dateCard.setAlignment(Pos.CENTER_LEFT);
        dateCard.setPadding(new Insets(11, 18, 11, 14));
        dateCard.setStyle(
                "-fx-background-color:#FFFDF9;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:12;"
        );

        Button notificationButton = new Button("♢");
        notificationButton.setPrefSize(55, 55);
        notificationButton.setStyle(
                "-fx-background-color:#FFFDF9;" +
                "-fx-text-fill:#252531;" +
                "-fx-font-size:24px;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:12;" +
                "-fx-cursor:hand;"
        );
        notificationButton.setOnAction(e -> callBackNotifications.run());

        HBox headerRight = new HBox(12, dateCard, notificationButton);
        headerRight.setAlignment(Pos.CENTER_RIGHT);

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        HBox header = new HBox(20, heading, headerSpacer, headerRight);
        header.setAlignment(Pos.TOP_LEFT);

        // =====================================================
        // STAT CARDS
        // =====================================================

        Label totalClubsValue = new Label("0");
        Label pendingValue = new Label("0");
        Label tournamentValue = new Label("0");
        Label playersValue = new Label("0");

        VBox totalClubsBox = createStatCard(
                "♧",
                "TOTAL CLUBS",
                totalClubsValue,
                "#FBE6D4",
                "#E97816"
        );

        VBox pendingBox = createStatCard(
                "▤",
                "PENDING REQUESTS",
                pendingValue,
                "#E4F0E7",
                "#287C4C"
        );

        VBox tournamentBox = createStatCard(
                "🏆",
                "TOURNAMENTS",
                tournamentValue,
                "#EAE1F5",
                "#65419A"
        );

        VBox playersBox = createStatCard(
                "♧",
                "TOTAL PLAYERS",
                playersValue,
                "#FBE6D4",
                "#E97816"
        );

        HBox statsRow = new HBox(
                18,
                totalClubsBox,
                pendingBox,
                tournamentBox,
                playersBox
        );

        statsRow.setFillHeight(true);

        // =====================================================
        // LOAD DATA - FUNCTIONALITY UNCHANGED
        // =====================================================

        Task<Void> loadDashboardTask = new Task<>() {
            @Override
            protected Void call() {

                com.footballmanager.controller.ClubController clubCtrl =
                        new com.footballmanager.controller.ClubController();

                java.util.List<com.footballmanager.model.Club> clubs =
                        clubCtrl.getClubs();

                com.footballmanager.controller.TournamentController tournCtrl =
                        new com.footballmanager.controller.TournamentController();

                java.util.List<com.footballmanager.model.Tournament> tournaments =
                        tournCtrl.getTournament();

                com.footballmanager.controller.PlayerController playerCtrl =
                        new com.footballmanager.controller.PlayerController();

                java.util.List<com.footballmanager.model.Playermodel> players =
                        playerCtrl.getPlayers();

                javafx.application.Platform.runLater(() -> {

                    totalClubsValue.setText(
                            String.valueOf(clubs.size())
                    );

                    pendingValue.setText(
                            String.valueOf(
                                    clubs.stream()
                                            .filter(c -> "Pending".equals(c.getStatus()))
                                            .count()
                            )
                    );

                    tournamentValue.setText(
                            String.valueOf(tournaments.size())
                    );

                    playersValue.setText(
                            String.valueOf(players.size())
                    );
                });

                return null;
            }
        };

        loadDashboardTask.setOnFailed(e ->
                System.out.println(
                        "Error loading dashboard data: " +
                        loadDashboardTask.getException().getMessage()
                )
        );

        Thread loadDashboardThread =
                new Thread(loadDashboardTask, "load-association-dashboard");

        loadDashboardThread.setDaemon(true);
        loadDashboardThread.start();

        // =====================================================
        // RECENT CLUB REQUESTS
        // =====================================================

        Label requestsIcon = new Label("▤");
        requestsIcon.setAlignment(Pos.CENTER);
        requestsIcon.setPrefSize(45, 45);
        requestsIcon.setStyle(
                "-fx-background-color:#EAE1F5;" +
                "-fx-background-radius:23;" +
                "-fx-font-size:20px;" +
                "-fx-text-fill:#65419A;"
        );

        Label requestsTitle = new Label("Recent Club Requests");
        requestsTitle.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label requestsSubtitle = new Label(
                "View recent club registration requests."
        );
        requestsSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:#77737A;"
        );

        VBox requestsHeadingText =
                new VBox(3, requestsTitle, requestsSubtitle);

        HBox requestsHeading =
                new HBox(12, requestsIcon, requestsHeadingText);

        requestsHeading.setAlignment(Pos.CENTER_LEFT);

        Button filterButton = new Button("⌕  Filter");
        filterButton.setPrefHeight(42);
        filterButton.setStyle(
                "-fx-background-color:#FFFDF9;" +
                "-fx-text-fill:#44305F;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:10;" +
                "-fx-padding:0 18;" +
                "-fx-cursor:hand;"
        );

        Region requestSpacer = new Region();
        HBox.setHgrow(requestSpacer, Priority.ALWAYS);

        HBox requestTop =
                new HBox(requestsHeading, requestSpacer, filterButton);

        requestTop.setAlignment(Pos.CENTER_LEFT);

        // =====================================================
        // TABLE - SAME DATA AND COLUMNS
        // =====================================================

        TableView<Club> clubTable = new TableView<>();

        TableColumn<Club, String> clubColumn =
                new TableColumn<>("CLUB");

        TableColumn<Club, String> locationColumn =
                new TableColumn<>("LOCATION");

        TableColumn<Club, String> adminColumn =
                new TableColumn<>("ADMIN");

        TableColumn<Club, String> statusColumn =
                new TableColumn<>("STATUS");

        clubColumn.setCellValueFactory(
                new PropertyValueFactory<>("clubName")
        );

        locationColumn.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        adminColumn.setCellValueFactory(
                new PropertyValueFactory<>("admin")
        );

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        clubColumn.setPrefWidth(235);
        locationColumn.setPrefWidth(235);
        adminColumn.setPrefWidth(235);
        statusColumn.setPrefWidth(180);

        clubTable.getColumns().addAll(
                clubColumn,
                locationColumn,
                adminColumn,
                statusColumn
        );

        clubTable.setPrefHeight(235);
        clubTable.setMinHeight(220);
        clubTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        clubTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:10;" +
                "-fx-border-radius:10;" +
                "-fx-font-size:13px;"
        );

        // Load club data - functionality unchanged
        try {

            com.footballmanager.controller.ClubController clubCtrl =
                    new com.footballmanager.controller.ClubController();

            clubTable.setItems(
                    javafx.collections.FXCollections.observableArrayList(
                            clubCtrl.getClubs()
                    )
            );

        } catch (Exception e) {
            System.out.println(
                    "Error loading club table: " + e.getMessage()
            );
        }

        VBox requestBox = new VBox(
                16,
                requestTop,
                clubTable
        );

        requestBox.setPadding(new Insets(20));
        styleSection(requestBox);

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        Label quickIcon = new Label("ϟ");
        quickIcon.setAlignment(Pos.CENTER);
        quickIcon.setPrefSize(45, 45);
        quickIcon.setStyle(
                "-fx-background-color:#F3D8E1;" +
                "-fx-background-radius:23;" +
                "-fx-font-size:25px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#9B3154;"
        );

        Label quickTitle = new Label("Quick Actions");
        quickTitle.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label quickSubtitle = new Label(
                "Perform common administrative tasks."
        );
        quickSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:#77737A;"
        );

        VBox quickText =
                new VBox(3, quickTitle, quickSubtitle);

        HBox quickHeading =
                new HBox(12, quickIcon, quickText);

        quickHeading.setAlignment(Pos.CENTER_LEFT);

        Button manageClubsButton =
                new Button("♧   Manage Clubs   ›");

        manageClubsButton.setPrefHeight(64);
        manageClubsButton.setMaxWidth(Double.MAX_VALUE);
        manageClubsButton.setStyle(
                "-fx-background-color:#FBE9D8;" +
                "-fx-text-fill:#4A3A2B;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:11;" +
                "-fx-border-color:#EED5BC;" +
                "-fx-border-radius:11;" +
                "-fx-cursor:hand;" +
                "-fx-alignment:CENTER_LEFT;" +
                "-fx-padding:0 18;"
        );

        Button manageTournamentButton =
                new Button("🏆   Manage Tournaments   ›");

        manageTournamentButton.setPrefHeight(64);
        manageTournamentButton.setMaxWidth(Double.MAX_VALUE);
        manageTournamentButton.setStyle(
                "-fx-background-color:#EAE1F5;" +
                "-fx-text-fill:#44305F;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:11;" +
                "-fx-border-color:#D9CBE9;" +
                "-fx-border-radius:11;" +
                "-fx-cursor:hand;" +
                "-fx-alignment:CENTER_LEFT;" +
                "-fx-padding:0 18;"
        );

        Button viewClubsButton =
                new Button("♧   View All Clubs   ›");

        viewClubsButton.setPrefHeight(64);
        viewClubsButton.setMaxWidth(Double.MAX_VALUE);
        viewClubsButton.setStyle(
                "-fx-background-color:#E2EFE5;" +
                "-fx-text-fill:#2E6245;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:11;" +
                "-fx-border-color:#CFE0D3;" +
                "-fx-border-radius:11;" +
                "-fx-cursor:hand;" +
                "-fx-alignment:CENTER_LEFT;" +
                "-fx-padding:0 18;"
        );

        Button viewReportsButton =
                new Button("▥   View Reports   ›");

        viewReportsButton.setPrefHeight(64);
        viewReportsButton.setMaxWidth(Double.MAX_VALUE);
        viewReportsButton.setStyle(
                "-fx-background-color:#FBE9D8;" +
                "-fx-text-fill:#4A3A2B;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:11;" +
                "-fx-border-color:#EED5BC;" +
                "-fx-border-radius:11;" +
                "-fx-cursor:hand;" +
                "-fx-alignment:CENTER_LEFT;" +
                "-fx-padding:0 18;"
        );

        // Preserve existing quick-action functionality.
        manageClubsButton.setOnAction(e -> callBackClubs.run());
        manageTournamentButton.setOnAction(e -> callBackTournaments.run());

        // The original dashboard did not have actions for these two buttons.
        // They remain visual-only so no existing functionality is changed.

        HBox.setHgrow(manageClubsButton, Priority.ALWAYS);
        HBox.setHgrow(manageTournamentButton, Priority.ALWAYS);
        HBox.setHgrow(viewClubsButton, Priority.ALWAYS);
        HBox.setHgrow(viewReportsButton, Priority.ALWAYS);

        HBox actionButtons = new HBox(
                15,
                manageClubsButton,
                manageTournamentButton,
                viewClubsButton,
                viewReportsButton
        );

        actionButtons.setAlignment(Pos.CENTER);
        actionButtons.setFillHeight(true);

        VBox quickBox = new VBox(
                16,
                quickHeading,
                actionButtons
        );

        quickBox.setPadding(new Insets(20));
        styleSection(quickBox);

        // =====================================================
        // MAIN CONTENT
        // =====================================================

        VBox content = new VBox(
                22,
                header,
                statsRow,
                requestBox,
                quickBox
        );

        content.setPadding(new Insets(28, 30, 30, 30));
        content.setAlignment(Pos.TOP_LEFT);
        content.setFillWidth(true);

        // =====================================================
        // SCROLL PANE
        // =====================================================

        ScrollPane scrollPane = new ScrollPane(content);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );
        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color:#FAF8F5;" +
                "-fx-background-insets:0;"
        );

        root.setCenter(scrollPane);

        // =====================================================
        // SCENE
        // =====================================================

        Scene dashboardScene =
                new Scene(root, 1920, 1080);

        Login.loginStage.setScene(dashboardScene);
        Login.loginStage.setMaximized(true);

        scene = dashboardScene;

        return scene;
    }
}
