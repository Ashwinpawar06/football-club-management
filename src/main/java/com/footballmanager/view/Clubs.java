package com.footballmanager.view;

import java.util.List;

import com.footballmanager.controller.ClubController;
import com.footballmanager.model.Club;

import javafx.collections.FXCollections;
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

public class Clubs {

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

    private Scene scene;

    private final ClubController clubController =
            new ClubController();

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox createStatBox(
            String icon,
            String title,
            Label value,
            String iconBackground,
            String accentColor) {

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

        titleLabel.setStyle(
                "-fx-text-fill:#5F5C63;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        value.setStyle(
                "-fx-font-size:29px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        VBox textBox = new VBox(
                3,
                titleLabel,
                value
        );

        textBox.setAlignment(Pos.CENTER_LEFT);

        HBox top = new HBox(
                13,
                iconLabel,
                textBox
        );

        top.setAlignment(Pos.CENTER_LEFT);

        Region accentLine = new Region();

        accentLine.setPrefHeight(3);
        accentLine.setMaxWidth(Double.MAX_VALUE);

        accentLine.setStyle(
                "-fx-background-color:" + accentColor + ";" +
                "-fx-background-radius:4;"
        );

        VBox box = new VBox(
                13,
                top,
                accentLine
        );

        box.setMinHeight(135);
        box.setMaxWidth(Double.MAX_VALUE);

        box.setPadding(
                new Insets(17, 18, 15, 18)
        );

        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:14;"
        );

        HBox.setHgrow(box, Priority.ALWAYS);

        return box;
    }

    // =========================================================
    // SECTION STYLE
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
    // CLUBS SCENE
    // =========================================================

    public Scene getClubsScene(
            Runnable callBackDashboard,
            Runnable callBackTournaments,
            Runnable callBackNotifications,
            Runnable callBackLogin) {

        // =========================================================
        // ROOT
        // =========================================================

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:#FAF8F5;"
        );

        // =========================================================
        // LEFT SIDEBAR
        // =========================================================

        Label logoIcon = new Label("⚽");

        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);

        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label associationName =
                new Label("Sports Association");

        associationName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label adminPanel =
                new Label("Admin Panel");

        adminPanel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(
                2,
                associationName,
                adminPanel
        );

        brandText.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox brand = new HBox(
                12,
                logoIcon,
                brandText
        );

        brand.setAlignment(
                Pos.CENTER_LEFT
        );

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
                        true,
                        "#EEE5DC"
                );

        Button tournamentsButton =
                createSidebarButton(
                        "🏆",
                        "Tournaments",
                        false,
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

        // =========================================================
        // NAVIGATION - FUNCTIONALITY UNCHANGED
        // =========================================================

        dashboardButton.setOnAction(e ->
                callBackDashboard.run()
        );

        tournamentsButton.setOnAction(e ->
                callBackTournaments.run()
        );

        notificationsButton.setOnAction(e ->
                callBackNotifications.run()
        );

        logoutButton.setOnAction(e ->
                callBackLogin.run()
        );

        Region sidebarSpacer = new Region();

        VBox.setVgrow(
                sidebarSpacer,
                Priority.ALWAYS
        );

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

        leftPanel.setPadding(
                new Insets(32, 18, 22, 18)
        );

        leftPanel.setStyle(
                "-fx-background-color:#F3E9DF;"
        );

        root.setLeft(leftPanel);

        // =========================================================
        // PAGE HEADER
        // =========================================================

        Label pageTitle =
                new Label("Club Approvals");

        pageTitle.setStyle(
                "-fx-font-size:31px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Region titleLine = new Region();

        titleLine.setPrefWidth(64);
        titleLine.setPrefHeight(4);

        titleLine.setStyle(
                "-fx-background-color:#E57B16;" +
                "-fx-background-radius:3;"
        );

        VBox titleGroup = new VBox(
                7,
                pageTitle,
                titleLine
        );

        Label subtitle =
                new Label(
                        "Review and manage club registration requests."
                );

        subtitle.setStyle(
                "-fx-font-size:14px;" +
                "-fx-text-fill:#66636A;"
        );

        VBox heading = new VBox(
                8,
                titleGroup,
                subtitle
        );

        // =========================================================
        // STAT CARDS
        // =========================================================

        Label totalValue =
                new Label("0");

        VBox totalBox =
                createStatBox(
                        "♧",
                        "TOTAL CLUBS",
                        totalValue,
                        "#FBE6D4",
                        "#E97816"
                );

        Label pendingValue =
                new Label("0");

        VBox pendingBox =
                createStatBox(
                        "▤",
                        "PENDING",
                        pendingValue,
                        "#F8E8D2",
                        "#D97919"
                );

        Label approvedValue =
                new Label("0");

        VBox approvedBox =
                createStatBox(
                        "✓",
                        "APPROVED",
                        approvedValue,
                        "#E2EFE5",
                        "#287C4C"
                );

        Label rejectedValue =
                new Label("0");

        VBox rejectedBox =
                createStatBox(
                        "×",
                        "REJECTED",
                        rejectedValue,
                        "#F3DDE1",
                        "#A23852"
                );

        HBox statsRow = new HBox(
                18,
                totalBox,
                pendingBox,
                approvedBox,
                rejectedBox
        );

        statsRow.setFillHeight(true);

        // =========================================================
        // TABLE HEADER
        // =========================================================

        Label tableIcon =
                new Label("▤");

        tableIcon.setPrefSize(45, 45);
        tableIcon.setAlignment(Pos.CENTER);

        tableIcon.setStyle(
                "-fx-background-color:#EAE1F5;" +
                "-fx-background-radius:23;" +
                "-fx-font-size:20px;" +
                "-fx-text-fill:#65419A;"
        );

        Label tableTitle =
                new Label(
                        "Club Registration Requests"
                );

        tableTitle.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label tableSubtitle =
                new Label(
                        "Select a club to approve or reject the request."
                );

        tableSubtitle.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:#77737A;"
        );

        VBox tableHeadingText = new VBox(
                3,
                tableTitle,
                tableSubtitle
        );

        HBox tableHeading = new HBox(
                12,
                tableIcon,
                tableHeadingText
        );

        tableHeading.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // TABLE
        // =========================================================

        TableView<Club> clubTable =
                new TableView<>();

        clubTable.setPrefHeight(390);
        clubTable.setMinHeight(300);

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

        // =========================================================
        // COLUMNS - SAME PROPERTY BINDINGS
        // =========================================================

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

        clubTable.getColumns().addAll(
                clubColumn,
                locationColumn,
                adminColumn,
                statusColumn
        );

        // =========================================================
        // SELECTED CLUB
        // =========================================================

        Label selectedIcon =
                new Label("C");

        selectedIcon.setPrefSize(45, 45);
        selectedIcon.setAlignment(Pos.CENTER);

        selectedIcon.setStyle(
                "-fx-background-color:#FBE6D4;" +
                "-fx-background-radius:23;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        Label selectedTitle =
                new Label("Selected Club");

        selectedTitle.setStyle(
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label selectedInfo =
                new Label(
                        "Select a club from the table."
                );

        selectedInfo.setWrapText(true);

        selectedInfo.setStyle(
                "-fx-font-size:13px;" +
                "-fx-text-fill:#6D6870;"
        );

        VBox selectedText = new VBox(
                4,
                selectedTitle,
                selectedInfo
        );

        HBox selectedHeader = new HBox(
                12,
                selectedIcon,
                selectedText
        );

        selectedHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // APPROVE BUTTON
        // =========================================================

        Button approveButton =
                new Button("✓   Approve");

        approveButton.setPrefWidth(140);
        approveButton.setPrefHeight(42);

        approveButton.setStyle(
                "-fx-background-color:#287C4C;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-cursor:hand;"
        );

        // =========================================================
        // REJECT BUTTON
        // =========================================================

        Button rejectButton =
                new Button("×   Reject");

        rejectButton.setPrefWidth(140);
        rejectButton.setPrefHeight(42);

        rejectButton.setStyle(
                "-fx-background-color:#A23852;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-cursor:hand;"
        );

        HBox actionButtons = new HBox(
                12,
                approveButton,
                rejectButton
        );

        actionButtons.setAlignment(
                Pos.CENTER_LEFT
        );

        // =========================================================
        // SELECT CLUB - FUNCTIONALITY UNCHANGED
        // =========================================================

        clubTable.getSelectionModel()
                .selectedItemProperty()
                .addListener(
                        (observable,
                         oldClub,
                         selectedClub) -> {

                            if (selectedClub != null) {

                                selectedInfo.setText(
                                        "Club: "
                                        + selectedClub.getClubName()
                                        + "\nLocation: "
                                        + selectedClub.getLocation()
                                        + "\nAdmin: "
                                        + selectedClub.getAdmin()
                                        + "\nStatus: "
                                        + selectedClub.getStatus()
                                );
                            }
                        }
                );

        // =========================================================
        // APPROVE ACTION - FUNCTIONALITY UNCHANGED
        // =========================================================

        approveButton.setOnAction(e -> {

            Club selectedClub =
                    clubTable.getSelectionModel()
                            .getSelectedItem();

            if (selectedClub == null) {

                showWarning(
                        "Please select a club first."
                );

                return;
            }

            if ("Approved".equalsIgnoreCase(
                    selectedClub.getStatus())) {

                showWarning(
                        "This club is already approved."
                );

                return;
            }

            boolean success =
                    clubController.updateClubStatus(
                            selectedClub,
                            "Approved"
                    );

            if (success) {

                com.footballmanager.controller.NotificationController.addNotification(
                        com.footballmanager.controller.NotificationController.createAssociationRequestStatusNotification(
                                selectedClub.getClubName(),
                                "Approved"
                        )
                );

                showInformation(
                        "Club "
                        + selectedClub.getClubName()
                        + " has been approved."
                );

                loadClubs(
                        clubTable,
                        totalValue,
                        pendingValue,
                        approvedValue,
                        rejectedValue
                );

                selectedInfo.setText(
                        "Club: "
                        + selectedClub.getClubName()
                        + "\nStatus: Approved"
                );

            } else {

                showError(
                        "Club status could not be updated."
                );
            }
        });

        // =========================================================
        // REJECT ACTION - FUNCTIONALITY UNCHANGED
        // =========================================================

        rejectButton.setOnAction(e -> {

            Club selectedClub =
                    clubTable.getSelectionModel()
                            .getSelectedItem();

            if (selectedClub == null) {

                showWarning(
                        "Please select a club first."
                );

                return;
            }

            if ("Rejected".equalsIgnoreCase(
                    selectedClub.getStatus())) {

                showWarning(
                        "This club is already rejected."
                );

                return;
            }

            boolean success =
                    clubController.updateClubStatus(
                            selectedClub,
                            "Rejected"
                    );

            if (success) {

                com.footballmanager.controller.NotificationController.addNotification(
                        com.footballmanager.controller.NotificationController.createAssociationRequestStatusNotification(
                                selectedClub.getClubName(),
                                "Rejected"
                        )
                );

                showInformation(
                        "Club "
                        + selectedClub.getClubName()
                        + " has been rejected."
                );

                loadClubs(
                        clubTable,
                        totalValue,
                        pendingValue,
                        approvedValue,
                        rejectedValue
                );

                selectedInfo.setText(
                        "Club: "
                        + selectedClub.getClubName()
                        + "\nStatus: Rejected"
                );

            } else {

                showError(
                        "Club status could not be updated."
                );
            }
        });

        // =========================================================
        // SELECTED BOX
        // =========================================================

        VBox selectedBox = new VBox(
                14,
                selectedHeader,
                actionButtons
        );

        selectedBox.setPadding(
                new Insets(18, 20, 18, 20)
        );

        styleSection(selectedBox);

        // =========================================================
        // TABLE BOX
        // =========================================================

        VBox tableBox = new VBox(
                16,
                tableHeading,
                clubTable
        );

        tableBox.setPadding(
                new Insets(20)
        );

        styleSection(tableBox);

        // =========================================================
        // LOAD FIREBASE DATA - FUNCTIONALITY UNCHANGED
        // =========================================================

        loadClubs(
                clubTable,
                totalValue,
                pendingValue,
                approvedValue,
                rejectedValue
        );

        // =========================================================
        // MAIN CONTENT
        // =========================================================

        VBox content = new VBox(
                22,
                heading,
                statsRow,
                tableBox,
                selectedBox
        );

        content.setPadding(
                new Insets(28, 30, 30, 30)
        );

        content.setAlignment(
                Pos.TOP_LEFT
        );

        content.setFillWidth(true);

        // =========================================================
        // SCROLL
        // =========================================================

        ScrollPane scrollPane =
                new ScrollPane(content);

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

        root.setCenter(
                scrollPane
        );

        // =========================================================
        // SCENE
        // =========================================================

        double sceneWidth = Login.loginStage != null && Login.loginStage.getWidth() > 0
                ? Login.loginStage.getWidth()
                : 1366;
        double sceneHeight = Login.loginStage != null && Login.loginStage.getHeight() > 0
                ? Login.loginStage.getHeight()
                : 768;

        scene = new Scene(root, sceneWidth, sceneHeight);

        Login.loginStage.setMaximized(true);

        return scene;
    }

    // =========================================================
    // LOAD CLUBS
    // =========================================================

    private void loadClubs(
            TableView<Club> clubTable,
            Label totalValue,
            Label pendingValue,
            Label approvedValue,
            Label rejectedValue) {

        try {

            System.out.println(
                    "Loading clubs from Firebase..."
            );

            List<Club> clubs =
                    clubController.getClubs();

            if (clubs == null) {

                clubs =
                        new java.util.ArrayList<>();
            }

            System.out.println(
                    "Clubs received by UI: "
                    + clubs.size()
            );

            // -----------------------------------------------------
            // PRINT EACH CLUB
            // -----------------------------------------------------

            for (Club club : clubs) {

                if (club != null) {

                    System.out.println(
                            "UI Club: "
                            + club.getClubName()
                            + " | "
                            + club.getStatus()
                    );
                }
            }

            // -----------------------------------------------------
            // PUT DATA INTO TABLE
            // -----------------------------------------------------

            clubTable.setItems(
                    FXCollections.observableArrayList(
                            clubs
                    )
            );

            // -----------------------------------------------------
            // UPDATE COUNTERS
            // -----------------------------------------------------

            int total = clubs.size();

            long pending =
                    clubs.stream()
                            .filter(c ->
                                    c != null &&
                                    "Pending".equalsIgnoreCase(
                                            safe(c.getStatus())
                                    )
                            )
                            .count();

            long approved =
                    clubs.stream()
                            .filter(c ->
                                    c != null &&
                                    "Approved".equalsIgnoreCase(
                                            safe(c.getStatus())
                                    )
                            )
                            .count();

            long rejected =
                    clubs.stream()
                            .filter(c ->
                                    c != null &&
                                    "Rejected".equalsIgnoreCase(
                                            safe(c.getStatus())
                                    )
                            )
                            .count();

            totalValue.setText(
                    String.valueOf(total)
            );

            pendingValue.setText(
                    String.valueOf(pending)
            );

            approvedValue.setText(
                    String.valueOf(approved)
            );

            rejectedValue.setText(
                    String.valueOf(rejected)
            );

            System.out.println(
                    "Club table updated successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "ERROR loading clubs in UI:"
            );

            e.printStackTrace();

            showError(
                    "Could not load clubs from Firebase.\n"
                    + e.getMessage()
            );
        }
    }

    // =========================================================
    // SAFE STRING
    // =========================================================

    private String safe(String value) {

        return value == null
                ? ""
                : value.trim();
    }

    // =========================================================
    // ALERTS
    // =========================================================

    private void showWarning(String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.WARNING
                );

        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    private void showInformation(String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    private void showError(String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
