package com.footballmanager.view;

import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.view.components.AssociationSidebar;

import com.footballmanager.controller.TournamentController;
import com.footballmanager.model.Tournament;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tournaments {

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG_COLOR = "#F8F3ED";
    private static final String SIDEBAR_COLOR = "#24242E";
    private static final String NAVY = "#252531";
    private static final String ORANGE = "#E88720";
    private static final String PURPLE = "#56318F";
    private static final String GREEN = "#278657";
    private static final String TEXT_DARK = "#252531";
    private static final String TEXT_GRAY = "#6B6870";
    private static final String BORDER = "#E5DED6";
    private static final String WHITE = "#FFFFFF";

    private Scene scene;

    // =========================================================
    // SIDEBAR BUTTON
    // =========================================================

    private Button createSidebarButton(
            String icon,
            String text,
            boolean selected) {
        return createSidebarButton(icon, text, selected, "#EDE5DD");
    }

    private Button createSidebarButton(
            String icon,
            String text,
            boolean selected,
            String hoverColor) {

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

    // =========================================================
    // GET TOURNAMENT SCENE
    // =========================================================

    public Scene getTournamentsScene(
            Runnable callBackDashboard,
            Runnable callBackClubs,
            Runnable callBackNotifications,
            Runnable callBackLogin) {

        // =========================================================
        // ROOT
        // =========================================================

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:" + BG_COLOR + ";"
        );

        // =========================================================
        // LEFT SIDEBAR
        // =========================================================

        // Logo area
        Label logoIcon = new Label("⚽");

        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);

        logoIcon.setStyle(
                "-fx-background-color:" + NAVY + ";" +
                "-fx-background-radius:30;" +
                "-fx-font-size:27px;" +
                "-fx-text-fill:white;"
        );

        Label associationTitle = new Label(
                "Sports Association"
        );

        associationTitle.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label adminLabel = new Label(
                "Admin Panel"
        );

        adminLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + ORANGE + ";"
        );

        VBox logoText = new VBox(
                2,
                associationTitle,
                adminLabel
        );

        HBox logoBox = new HBox(
                12,
                logoIcon,
                logoText
        );

        logoBox.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // SIDEBAR NAVIGATION
        // =========================================================

        Button dashboardButton =
                createSidebarButton(
                        "▦",
                        "Dashboard",
                        false,
                        "#EEE5DC"
                );

        Button clubsButton =
                createSidebarButton(
                        "♧",
                        "Clubs",
                        false,
                        "#EEE5DC"
                );

        Button tournamentsButton =
                createSidebarButton(
                        "🏆",
                        "Tournaments",
                        true,
                        "#EEE5DC"
                );

        Button notificationsButton =
                createSidebarButton(
                        "♢",
                        "Notifications",
                        false,
                        "#EEE5DC"
                );

        Button logoutButton =
                createSidebarButton(
                        "🚪",
                        "Logout",
                        false,
                        "#F1DDD4"
                );

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        clubsButton.setOnAction(e -> callBackClubs.run());
        tournamentsButton.setOnAction(e -> {
            // Already on Tournaments
        });
        notificationsButton.setOnAction(e -> callBackNotifications.run());
        logoutButton.setOnAction(e -> callBackLogin.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox(
                15,
                logoBox,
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
        leftPanel.setMaxWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle(
                "-fx-background-color:#F3E9DF;"
        );

        root.setLeft(AssociationSidebar.create(AssociationRoutes.TOURNAMENTS));

        // =========================================================
        // PAGE HEADER
        // =========================================================

        Label pageTitle = new Label(
                "Tournament Management"
        );

        pageTitle.setStyle(
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_DARK + ";"
        );

        Region titleUnderline = new Region();

        titleUnderline.setPrefHeight(4);
        titleUnderline.setMinWidth(0);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(titleUnderline, Priority.ALWAYS);

        titleUnderline.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-background-radius:5;"
        );

        Label subtitle = new Label(
                "Create and monitor association tournaments."
        );

        subtitle.setStyle(
                "-fx-font-size:15px;" +
                "-fx-text-fill:" + TEXT_GRAY + ";"
        );

        VBox headerBox = new VBox(
                8,
                pageTitle,
                titleUnderline,
                subtitle
        );

        // =========================================================
        // STAT CARDS
        // =========================================================

        Label totalTitle =
                createStatTitle("TOTAL TOURNAMENTS");

        Label totalValue =
                createStatValue("0");

        VBox totalBox =
                createStatBox(
                        "🏆",
                        totalTitle,
                        totalValue,
                        ORANGE,
                        "#FCE9D3"
                );

        Label upcomingTitle =
                createStatTitle("UPCOMING");

        Label upcomingValue =
                createStatValue("0");

        VBox upcomingBox =
                createStatBox(
                        "◷",
                        upcomingTitle,
                        upcomingValue,
                        PURPLE,
                        "#EEE4F8"
                );

        Label completedTitle =
                createStatTitle("COMPLETED");

        Label completedValue =
                createStatValue("0");

        VBox completedBox =
                createStatBox(
                        "✓",
                        completedTitle,
                        completedValue,
                        GREEN,
                        "#DDEFE5"
                );

        HBox statsRow = new HBox(
                18,
                totalBox,
                upcomingBox,
                completedBox
        );

        HBox.setHgrow(
                totalBox,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                upcomingBox,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                completedBox,
                Priority.ALWAYS
        );

        // =========================================================
        // LOAD TOURNAMENT STATS
        // =========================================================

        try {

            TournamentController tourCtrl =
                    new TournamentController();

            java.util.List<Tournament> tournaments =
                    tourCtrl.getTournament();

            totalValue.setText(
                    String.valueOf(
                            tournaments.size()
                    )
            );

            long upcomingCount =
                    tournaments.stream()
                            .filter(t -> Tournament.matchesStatus(t, "upcoming"))
                            .count();

            upcomingValue.setText(
                    String.valueOf(
                            upcomingCount
                    )
            );

            long completedCnt =
                    tournaments.stream()
                            .filter(t -> Tournament.matchesStatus(t, "completed"))
                            .count();

            completedValue.setText(
                    String.valueOf(
                            completedCnt
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Error loading Tournaments stats: "
                            + e.getMessage()
            );
        }

        // =========================================================
        // TABLE HEADER
        // =========================================================

        Label tableIcon = new Label("🏆");

        tableIcon.setPrefSize(45, 45);
        tableIcon.setAlignment(Pos.CENTER);

        tableIcon.setStyle(
                "-fx-background-color:#EEE4F8;" +
                "-fx-background-radius:50;" +
                "-fx-font-size:20px;" +
                "-fx-text-fill:" + PURPLE + ";"
        );

        Label tableTitle = new Label(
                "Association Tournaments"
        );

        tableTitle.setStyle(
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_DARK + ";"
        );

        Label tableSubtitle = new Label(
                "View and monitor tournaments managed by the association."
        );

        tableSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:" + TEXT_GRAY + ";"
        );

        VBox tableHeading = new VBox(
                4,
                tableTitle,
                tableSubtitle
        );

        HBox tableHeader = new HBox(
                12,
                tableIcon,
                tableHeading
        );

        tableHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // TOURNAMENT TABLE
        // =========================================================

        TableView<Tournament> tournamentTable =
                new TableView<>();

        tournamentTable.setPrefHeight(380);
        tournamentTable.setMinHeight(300);

        tournamentTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tournamentTable.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-background-radius:10;" +
                "-fx-border-radius:10;" +
                "-fx-table-cell-border-color:#EEE9E3;"
        );

        // =========================================================
        // TABLE COLUMNS
        // =========================================================

        TableColumn<Tournament, String> tournamentColumn =
                new TableColumn<>("TOURNAMENT");

        TableColumn<Tournament, String> startColumn =
                new TableColumn<>("START");

        TableColumn<Tournament, String> endColumn =
                new TableColumn<>("END");

        TableColumn<Tournament, String> venueColumn =
                new TableColumn<>("VENUE");

        TableColumn<Tournament, String> teamsColumn =
                new TableColumn<>("TEAMS");

        TableColumn<Tournament, String> statusColumn =
                new TableColumn<>("STATUS");

        tournamentColumn.setCellValueFactory(
                new PropertyValueFactory<>("tournament")
        );

        startColumn.setCellValueFactory(
                new PropertyValueFactory<>("start")
        );

        endColumn.setCellValueFactory(
                new PropertyValueFactory<>("end")
        );

        venueColumn.setCellValueFactory(
                new PropertyValueFactory<>("venue")
        );

        teamsColumn.setCellValueFactory(
                new PropertyValueFactory<>("teams")
        );

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        // =========================================================
        // TABLE COLUMN WIDTHS
        // =========================================================

        tournamentColumn.setPrefWidth(220);
        startColumn.setPrefWidth(130);
        endColumn.setPrefWidth(130);
        venueColumn.setPrefWidth(190);
        teamsColumn.setPrefWidth(150);
        statusColumn.setPrefWidth(150);

        tournamentTable.getColumns().addAll(
                tournamentColumn,
                startColumn,
                endColumn,
                venueColumn,
                teamsColumn,
                statusColumn
        );

        // =========================================================
        // LOAD TOURNAMENT TABLE
        // =========================================================

        try {

            TournamentController tourCtrl =
                    new TournamentController();

            tournamentTable.setItems(
                    FXCollections.observableArrayList(
                            tourCtrl.getTournament()
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Error loading tournament table: "
                            + e.getMessage()
            );
        }

        // =========================================================
        // TABLE BOX
        // =========================================================

        VBox tableBox = new VBox(
                18,
                tableHeader,
                tournamentTable
        );

        tableBox.setPadding(
                new Insets(22)
        );

        tableBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        // =========================================================
        // CREATE TOURNAMENT HEADER
        // =========================================================

        Label createIcon = new Label("＋");

        createIcon.setPrefSize(45, 45);
        createIcon.setAlignment(Pos.CENTER);

        createIcon.setStyle(
                "-fx-background-color:#FCE9D3;" +
                "-fx-background-radius:50;" +
                "-fx-font-size:25px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + ORANGE + ";"
        );

        Label createTitle = new Label(
                "Create Tournament"
        );

        createTitle.setStyle(
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_DARK + ";"
        );

        Label createSubtitle = new Label(
                "Enter tournament details to create a new tournament."
        );

        createSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:" + TEXT_GRAY + ";"
        );

        VBox createHeadingText = new VBox(
                4,
                createTitle,
                createSubtitle
        );

        HBox createHeader = new HBox(
                12,
                createIcon,
                createHeadingText
        );

        createHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // INPUT FIELDS
        // =========================================================

        TextField tournamentField =
                new TextField();

        tournamentField.setPromptText(
                "Tournament Name"
        );

        styleInput(tournamentField);

        // ---------------------------------------------------------

        DatePicker startField =
                new DatePicker();

        startField.setPromptText(
                "Start Date"
        );

        startField.setEditable(false);

        styleDatePicker(startField);

        // ---------------------------------------------------------

        DatePicker endField =
                new DatePicker();

        endField.setPromptText(
                "End Date"
        );

        endField.setEditable(false);

        styleDatePicker(endField);

        // ---------------------------------------------------------

        LocalDate earliestDate =
                LocalDate.now().plusDays(1);

        startField.setDayCellFactory(
                datePicker -> new DateCell() {

                    @Override
                    public void updateItem(
                            LocalDate date,
                            boolean empty) {

                        super.updateItem(
                                date,
                                empty
                        );

                        if (!empty &&
                                date.isBefore(
                                        earliestDate)) {

                            setDisable(true);
                        }
                    }
                }
        );

        endField.setDayCellFactory(
                datePicker -> new DateCell() {

                    @Override
                    public void updateItem(
                            LocalDate date,
                            boolean empty) {

                        super.updateItem(
                                date,
                                empty
                        );

                        LocalDate selectedStartDate =
                                startField.getValue();

                        if (!empty &&
                                (date.isBefore(
                                        earliestDate) ||
                                (selectedStartDate != null &&
                                        date.isBefore(
                                                selectedStartDate)))) {

                            setDisable(true);
                        }
                    }
                }
        );

        // ---------------------------------------------------------

        TextField venueField =
                new TextField();

        venueField.setPromptText(
                "Venue"
        );

        styleInput(venueField);

        // ---------------------------------------------------------

        ComboBox<String> teamField =
                new ComboBox<>();

        teamField.getItems().addAll(
                "Male",
                "Female",
                "U-19 Male",
                "U-19 Female"
        );

        teamField.setPromptText(
                "Select Participating Team"
        );

        teamField.setPrefHeight(46);
        teamField.setMaxWidth(Double.MAX_VALUE);

        teamField.setStyle(
                "-fx-background-color:#FBF9F6;" +
                "-fx-border-color:#DCD4CB;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:14px;"
        );

        // ---------------------------------------------------------

        TextField statusField =
                new TextField();

        statusField.setPromptText(
                "Status"
        );

        styleInput(statusField);

        // =========================================================
        // FORM GRID
        // =========================================================

        GridPane formGrid =
                new GridPane();

        formGrid.setHgap(18);
        formGrid.setVgap(14);

        // Column constraints
        javafx.scene.layout.ColumnConstraints col1 =
                new javafx.scene.layout.ColumnConstraints();

        javafx.scene.layout.ColumnConstraints col2 =
                new javafx.scene.layout.ColumnConstraints();

        col1.setPercentWidth(50);
        col2.setPercentWidth(50);

        formGrid.getColumnConstraints().addAll(
                col1,
                col2
        );

        formGrid.add(
                createFieldContainer(
                        "Tournament Name",
                        tournamentField
                ),
                0,
                0
        );

        formGrid.add(
                createFieldContainer(
                        "Start Date",
                        startField
                ),
                1,
                0
        );

        formGrid.add(
                createFieldContainer(
                        "End Date",
                        endField
                ),
                0,
                1
        );

        formGrid.add(
                createFieldContainer(
                        "Venue",
                        venueField
                ),
                1,
                1
        );

        formGrid.add(
                createFieldContainer(
                        "Participating Team",
                        teamField
                ),
                0,
                2
        );

        formGrid.add(
                createFieldContainer(
                        "Status",
                        statusField
                ),
                1,
                2
        );

        // =========================================================
        // CREATE BUTTON
        // =========================================================

        Button createButton =
                new Button(
                        "Create Tournament"
                );

        createButton.setPrefWidth(220);
        createButton.setPrefHeight(46);

        createButton.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-padding:0 22;" +
                "-fx-cursor:hand;"
        );

        createButton.setOnMouseEntered(e ->
                createButton.setStyle(
                        "-fx-background-color:#D9740E;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:0 22;" +
                        "-fx-cursor:hand;"
                )
        );

        createButton.setOnMouseExited(e ->
                createButton.setStyle(
                        "-fx-background-color:" + ORANGE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:0 22;" +
                        "-fx-cursor:hand;"
                )
        );

        // =========================================================
        // VALIDATION LABEL
        // =========================================================

        Label validationLabel =
                new Label();

        validationLabel.setWrapText(true);

        validationLabel.setStyle(
                "-fx-text-fill:#C2410C;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        // =========================================================
        // CREATE TOURNAMENT BUTTON
        // =========================================================

        TournamentController controller =
                new TournamentController();

        createButton.setOnAction(e -> {

            validationLabel.setText("");

            String dateValidationMessage =
                    validateTournamentDates(
                            startField.getValue(),
                            endField.getValue()
                    );

            if (tournamentField.getText()
                    .trim().isEmpty()) {

                validationLabel.setText(
                        "Tournament name is required."
                );

            } else if (!dateValidationMessage.isEmpty()) {

                validationLabel.setText(
                        dateValidationMessage
                );

            } else if (venueField.getText()
                    .trim().isEmpty()) {

                validationLabel.setText(
                        "Venue is required."
                );

            } else if (teamField.getValue() == null) {

                validationLabel.setText(
                        "Participating team is required."
                );

            } else if (statusField.getText()
                    .trim().isEmpty()) {

                validationLabel.setText(
                        "Status is required."
                );

            } else {

                DateTimeFormatter dateFormatter =
                        DateTimeFormatter.ISO_LOCAL_DATE;

                String teams =
                        teamField.getValue();

                String startDate =
                        startField.getValue()
                                .format(dateFormatter);

                String endDate =
                        endField.getValue()
                                .format(dateFormatter);

                Tournament tournament =
                        new Tournament(
                                tournamentField.getText(),
                                startDate,
                                endDate,
                                venueField.getText(),
                                teams,
                                statusField.getText()
                        );

                controller.saveTournament(
                        tournamentField.getText(),
                        startDate,
                        endDate,
                        venueField.getText(),
                        teams,
                        statusField.getText()
                );

                tournamentTable.getItems().add(
                        tournament
                );

                totalValue.setText(
                        String.valueOf(
                                tournamentTable
                                        .getItems()
                                        .size()
                        )
                );

                tournamentField.clear();

                startField.setValue(null);

                endField.setValue(null);

                venueField.clear();

                teamField.setValue(null);

                statusField.clear();
            }
        });

        // =========================================================
        // FORM BUTTON ROW
        // =========================================================

        HBox createButtonRow =
                new HBox(
                        createButton
                );

        createButtonRow.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // CREATE BOX
        // =========================================================

        VBox createBox =
                new VBox(
                        20,
                        createHeader,
                        formGrid,
                        createButtonRow,
                        validationLabel
                );

        createBox.setPadding(
                new Insets(22)
        );

        createBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        // =========================================================
        // MATCHES SECTION
        // =========================================================

        Label matchesIcon =
                new Label("⚡");

        matchesIcon.setPrefSize(45, 45);
        matchesIcon.setAlignment(Pos.CENTER);

        matchesIcon.setStyle(
                "-fx-background-color:#FCE9D3;" +
                "-fx-background-radius:50;" +
                "-fx-font-size:20px;" +
                "-fx-text-fill:" + ORANGE + ";"
        );

        Label matchesTitle =
                new Label("Matches");

        matchesTitle.setStyle(
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_DARK + ";"
        );

        Label matchesSubtitle =
                new Label(
                        "Tournament matches will be displayed here."
                );

        matchesSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:" + TEXT_GRAY + ";"
        );

        VBox matchesText =
                new VBox(
                        4,
                        matchesTitle,
                        matchesSubtitle
                );

        HBox matchesHeader =
                new HBox(
                        12,
                        matchesIcon,
                        matchesText
                );

        matchesHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox matchesBox =
                new VBox(
                        matchesHeader
                );

        matchesBox.setPadding(
                new Insets(22)
        );

        matchesBox.setMinHeight(110);

        matchesBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        // =========================================================
        // MAIN CONTENT
        // =========================================================

        VBox mainBox =
                new VBox(
                        22,
                        headerBox,
                        statsRow,
                        tableBox,
                        createBox,
                        matchesBox
                );

        mainBox.setPadding(
                new Insets(30)
        );

        mainBox.setAlignment(
                Pos.TOP_LEFT
        );

        // =========================================================
        // SCROLL PANE
        // =========================================================

        ScrollPane scrollPane =
                new ScrollPane(
                        mainBox
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setFitToHeight(false);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color:" + BG_COLOR + ";" +
                "-fx-background-insets:0;" +
                "-fx-padding:0;"
        );

        root.setCenter(
                scrollPane
        );

        // =========================================================
        // SCENE
        // =========================================================

        Scene tournamentsScene =
                new Scene(
                        root,
                        1440,
                        850
                );

        

        scene = tournamentsScene;

        return scene;
    }

    // =========================================================
    // STAT TITLE
    // =========================================================

    private Label createStatTitle(
            String text) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_GRAY + ";"
        );

        return label;
    }

    // =========================================================
    // STAT VALUE
    // =========================================================

    private Label createStatValue(
            String text) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" + TEXT_DARK + ";"
        );

        return label;
    }

    // =========================================================
    // STAT BOX
    // =========================================================

    private VBox createStatBox(
            String icon,
            Label title,
            Label value,
            String accent,
            String iconBackground) {

        Label iconLabel =
                new Label(icon);

        iconLabel.setPrefSize(52, 52);
        iconLabel.setAlignment(Pos.CENTER);

        iconLabel.setStyle(
                "-fx-background-color:" +
                        iconBackground + ";" +
                "-fx-background-radius:50%;" +
                "-fx-font-size:22px;" +
                "-fx-text-fill:" + accent + ";"
        );

        VBox textBox =
                new VBox(
                        5,
                        title,
                        value
                );

        HBox top =
                new HBox(
                        15,
                        iconLabel,
                        textBox
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Region line =
                new Region();

        line.setPrefHeight(3);
        line.setMaxWidth(Double.MAX_VALUE);

        line.setStyle(
                "-fx-background-color:" +
                        accent + ";" +
                "-fx-background-radius:5;"
        );

        VBox box =
                new VBox(
                        15,
                        top,
                        line
                );

        box.setPadding(
                new Insets(20)
        );

        box.setMinHeight(145);

        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        return box;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    private void styleInput(
            TextField field) {

        field.setPrefHeight(46);
        field.setMaxWidth(Double.MAX_VALUE);

        field.setStyle(
                "-fx-background-color:#FBF9F6;" +
                "-fx-border-color:#DCD4CB;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:14px;" +
                "-fx-padding:0 14;"
        );
    }

    public static String validateTournamentDates(
            LocalDate startDate,
            LocalDate endDate) {

        LocalDate earliestDate =
                LocalDate.now().plusDays(1);

        if (startDate == null) {
            return "Start date is required and must be tomorrow or later.";
        }

        if (startDate.isBefore(earliestDate)) {
            return "Start date must be tomorrow or later.";
        }

        if (endDate == null) {
            return "End date is required and must be tomorrow or later.";
        }

        if (endDate.isBefore(earliestDate)) {
            return "End date must be tomorrow or later.";
        }

        if (endDate.isBefore(startDate)) {
            return "End date cannot be before the start date.";
        }

        return "";
    }

    public static boolean isValidTournamentDateRange(
            LocalDate startDate,
            LocalDate endDate) {

        return validateTournamentDates(
                startDate,
                endDate
        ).isEmpty();
    }

    // =========================================================
    // DATE PICKER STYLE
    // =========================================================

    private void styleDatePicker(
            DatePicker picker) {

        picker.setPrefHeight(46);
        picker.setMaxWidth(Double.MAX_VALUE);

        picker.setStyle(
                "-fx-background-color:#FBF9F6;" +
                "-fx-border-color:#DCD4CB;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:14px;"
        );
    }

    // =========================================================
    // FORM FIELD CONTAINER
    // =========================================================

    private VBox createFieldContainer(
            String labelText,
            javafx.scene.Node field) {

        Label label =
                new Label(labelText);

        label.setStyle(
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#403D44;"
        );

        VBox box =
                new VBox(
                        7,
                        label,
                        field
                );

        VBox.setVgrow(
                field,
                Priority.NEVER
        );

        return box;
    }
}
