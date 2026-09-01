package com.footballmanager.view;

import com.footballmanager.controller.CoachController;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Alert;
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

public class Coaches {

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

private Scene scene;

public Scene getCoachesScene(
        Runnable callBackDashboard,
        Runnable callBackCoaches,
        Runnable callBackPlayers,
        Runnable callBackLogin) {
    return getCoachesScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin, () -> {});
}

public Scene getCoachesScene(
        Runnable callBackDashboard,
        Runnable callBackCoaches,
        Runnable callBackPlayers,
        Runnable callBackLogin,
        Runnable callBackNotifications) {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL

    BorderPane root = new BorderPane();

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

    Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
    Button coachesButton = createSidebarButton("♧", "Coaches", true, "#EEE5DC");
    Button playersButton = createSidebarButton("⚽", "Players", false, "#EEE5DC");
    Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
    notificationsButton.setDisable(false);

    Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");

    Club approvedClub = new ClubAdminDashboard().findApprovedClub();
    boolean clubIsApproved = approvedClub != null;
    clubRequestButton.setDisable(clubIsApproved);
    if (clubIsApproved) {
        clubRequestButton.setStyle(
                "-fx-background-color:#94A3B8;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 18;" +
                "-fx-cursor:hand;"
        );
    }
    clubRequestButton.setOnAction(e -> {
        if (clubIsApproved) {
            new Alert(Alert.AlertType.INFORMATION, "This club has already been approved. The club request form is locked.").showAndWait();
            return;
        }
        Login.loginStage.setScene(new ClubRequest().getClubRequestScene(callBackDashboard));
    });

    Button profileButton = createSidebarButton("👤", "Profile", false, "#EEE5DC");

    profileButton.setDisable(approvedClub == null);
    profileButton.setOnAction(e -> {
        if (approvedClub == null) {
            new Alert(Alert.AlertType.WARNING, "Club profile is not available until the sports association approves the club request.").showAndWait();
            return;
        }
        Login.loginStage.setScene(new ClubAdminDashboard().buildClubProfileScene(approvedClub));
    });

    Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");

    ////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// NAVIGATION

    dashboardButton.setOnAction(e -> callBackDashboard.run());
    coachesButton.setOnAction(e -> callBackCoaches.run());
    playersButton.setOnAction(e -> callBackPlayers.run());
    notificationsButton.setOnAction(e -> callBackNotifications.run());
    logoutButton.setOnAction(e -> callBackLogin.run());

    Region sidebarSpacer = new Region();
    VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

    VBox leftPanel = new VBox(
            15,
            brand,
            new Region(),
            dashboardButton,
            coachesButton,
            playersButton,
            clubRequestButton,
            profileButton,
            notificationsButton,
            sidebarSpacer,
            logoutButton
    );

    leftPanel.setPrefWidth(300);
    leftPanel.setMinWidth(300);
    leftPanel.setPadding(new Insets(32, 18, 22, 18));
    leftPanel.setStyle("-fx-background-color:#F3E9DF;");


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// WRITE REMAINING UI HERE

    Label pageTitle = new Label("Coach Management");
    pageTitle.setStyle(
            "-fx-font-size:31px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#252531;"
    );

    Region titleUnderline = new Region();
    titleUnderline.setMinWidth(0);
    titleUnderline.setPrefHeight(5);
    titleUnderline.setMaxWidth(Double.MAX_VALUE);
    titleUnderline.setStyle(
            "-fx-background-color:#E57B16;" +
            "-fx-background-radius:4;"
    );

    VBox titleBox = new VBox(8, pageTitle, titleUnderline);
    titleBox.setFillWidth(true);

    Label subtitle = new Label("Assign coaches to clubs and teams.");
    subtitle.setStyle(
            "-fx-font-size:14px;" +
            "-fx-text-fill:#66636A;"
    );

    VBox heading = new VBox(8, titleBox, subtitle);
    heading.setMaxWidth(Double.MAX_VALUE);
    heading.setFillWidth(true);

    Label calendarIcon = new Label("▣");
    calendarIcon.setStyle(
            "-fx-font-size:22px;" +
            "-fx-text-fill:#252531;"
    );

    Label dateValue = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
    dateValue.setStyle(
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#252531;"
    );

    Label dayValue = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE")));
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
    HBox.setHgrow(heading, Priority.ALWAYS);


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// TABLE

    TableView<Coach> coachTable =
            new TableView<>();

    coachTable.setPrefHeight(350);

    coachTable.setStyle(
            "-fx-background-color:white;" +
            "-fx-border-color:#E2E8F0;" +
            "-fx-border-width:1;" +
            "-fx-background-radius:12;" +
            "-fx-border-radius:12;"
    );


    TableColumn<Coach, String> coachColumn =
            new TableColumn<>("Coach");

    TableColumn<Coach, String> specializationColumn =
            new TableColumn<>("Specialization");

    TableColumn<Coach, String> teamColumn =
            new TableColumn<>("Team");

    TableColumn<Coach, String> statusColumn =
            new TableColumn<>("Status");

    String currentClubName = approvedClub != null ? approvedClub.getClubName() : null;

    coachColumn.setPrefWidth(220);

    specializationColumn.setPrefWidth(220);

    teamColumn.setPrefWidth(220);

    statusColumn.setPrefWidth(180);


    coachColumn.setCellValueFactory(
            new PropertyValueFactory<>("coach")
    );


    specializationColumn.setCellValueFactory(
            new PropertyValueFactory<>("specialization")
    );


    teamColumn.setCellValueFactory(
            new PropertyValueFactory<>("team")
    );


    statusColumn.setCellValueFactory(
            new PropertyValueFactory<>("status")
    );


    coachTable.getColumns().addAll(
            coachColumn,
            specializationColumn,
            teamColumn,
            statusColumn
    );

    javafx.concurrent.Task<java.util.List<Coach>> loadCoachesTask = new javafx.concurrent.Task<>() {
        @Override
        protected java.util.List<Coach> call() {
            if (approvedClub != null && approvedClub.getClubName() != null && !approvedClub.getClubName().trim().isEmpty()) {
                return new CoachController().getCoachesByClub(approvedClub.getClubName());
            } else {
                return new CoachController().getCoaches();
            }
        }
    };
    loadCoachesTask.setOnSucceeded(e -> coachTable.getItems().setAll(loadCoachesTask.getValue()));
    Thread loadCoachesThread = new Thread(loadCoachesTask, "load-coaches");
    loadCoachesThread.setDaemon(true);
    loadCoachesThread.start();


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// TABLE BOX

    Label tableTitle = new Label(
            "Coaches"
    );

    tableTitle.setStyle(
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#1E293B;"
    );


    Label tableSubtitle = new Label(
            "View coaches currently assigned to the club."
    );

    tableSubtitle.setStyle(
            "-fx-text-fill:#64748B;"
    );


    VBox tableBox = new VBox(
            10,
            tableTitle,
            tableSubtitle,
            coachTable
    );

    tableBox.setPadding(
            new Insets(20)
    );

    tableBox.setStyle(
            "-fx-background-color:#FFFDF9;" +
            "-fx-background-radius:15;" +
            "-fx-border-color:#E7E1DB;" +
            "-fx-border-radius:15;"
    );


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// COACH FORM

    Label coachFormTitle = new Label(
            "Update Coach"
    );

    coachFormTitle.setStyle(
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#1E293B;"
    );


    Label coachFormSubtitle = new Label(
            "Select a coach, edit the details, then update or change the request status."
    );

    coachFormSubtitle.setStyle(
            "-fx-text-fill:#64748B;"
    );


    TextField coachField =
            new TextField();

    coachField.setPromptText(
            "Name"
    );


    TextField emailField =
            new TextField();

    emailField.setPromptText(
            "Email"
    );


    TextField phoneField =
            new TextField();

    phoneField.setPromptText(
            "Phone"
    );


    TextField specializationField =
            new TextField();

    specializationField.setPromptText(
            "Specialization"
    );


    ComboBox<String> teamField = new ComboBox<>();
    teamField.getItems().addAll("Male", "Female", "U-19 Male", "U-19 Female");
    teamField.setPromptText("Assigned Team");
    teamField.setMaxWidth(Double.MAX_VALUE);


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// UPDATE COACH BUTTON
    Button updateCoachButton =
            new Button("Update Coach");

    updateCoachButton.setPrefWidth(180);

    updateCoachButton.setPrefHeight(35);

    updateCoachButton.setStyle(
            "-fx-background-color:#E57B16;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:10;"
    );


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// UPDATE COACH BUTTON ACTION
    
        updateCoachButton.setOnAction(e -> {
                Coach selectedCoach = coachTable.getSelectionModel().getSelectedItem();
                if (selectedCoach == null) {
                        new Alert(Alert.AlertType.WARNING, "Select a coach from the table first.").showAndWait();
                        return;
                }
                if (coachField.getText().trim().isEmpty()
                        || emailField.getText().trim().isEmpty()
                        || phoneField.getText().trim().isEmpty()
                        || specializationField.getText().trim().isEmpty()
                        || teamField.getValue() == null) {
                        new Alert(Alert.AlertType.WARNING, "Complete all coach information before updating.").showAndWait();
                        return;
                }
               
                Coach coach = new Coach(
                        coachField.getText(),
                        emailField.getText(),
                        phoneField.getText(),
                        specializationField.getText(),
                        teamField.getValue(),
                        selectedCoach.getStatus()
                );
                coach.setClubName(selectedCoach.getClubName());
                coach.setRequestStatus(selectedCoach.getRequestStatus());
                boolean updated = new CoachController().updateCoach(selectedCoach.getEmail(), coach);
                if (!updated) {
                        new Alert(Alert.AlertType.ERROR, "Coach information could not be updated in Firebase.").showAndWait();
                        return;
                }
                coachTable.getItems().setAll(new CoachController().getCoaches());


                coachField.clear();
                emailField.clear();
                phoneField.clear();
                specializationField.clear();
                teamField.setValue(null);

    });

        coachTable.getSelectionModel().selectedItemProperty().addListener((observable, oldCoach, selectedCoach) -> {
                if (selectedCoach != null) {
                        coachField.setText(selectedCoach.getCoach());
                        emailField.setText(selectedCoach.getEmail());
                        phoneField.setText(selectedCoach.getPhone());
                        specializationField.setText(selectedCoach.getSpecialization());
                        teamField.setValue(selectedCoach.getTeam());
                }
        });

        Button approveCoachButton = new Button("Approve Coach");
        approveCoachButton.setPrefWidth(180);
        approveCoachButton.setPrefHeight(35);
        approveCoachButton.setStyle("-fx-background-color:#287C4C;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:10;");
        approveCoachButton.setOnAction(e -> {
                Coach selectedCoach = coachTable.getSelectionModel().getSelectedItem();
                if (selectedCoach != null) {
                        if (approvedClub == null) {
                                new Alert(Alert.AlertType.WARNING, "There is no approved club for this admin yet.").showAndWait();
                                return;
                        }
                        selectedCoach.setClubName(approvedClub.getClubName());
                        selectedCoach.setRequestStatus("Approved");
                        selectedCoach.setStatus("Active");
                        new CoachController().updateCoach(selectedCoach);
                        com.footballmanager.controller.NotificationController.addNotification(
                                com.footballmanager.controller.NotificationController.createCoachAssignedNotification(
                                        selectedCoach.getCoach(),
                                        approvedClub.getClubName()
                                )
                        );
                        com.footballmanager.controller.NotificationController.addNotification(
                                com.footballmanager.controller.NotificationController.createCoachRequestApprovedNotification(
                                        selectedCoach.getCoach(),
                                        approvedClub.getClubName()
                                )
                        );
                        coachTable.getItems().setAll(new CoachController().getCoachesByClub(approvedClub.getClubName()));
                }
        });

        Button rejectCoachButton = new Button("Reject Coach");
        rejectCoachButton.setPrefWidth(180);
        rejectCoachButton.setPrefHeight(35);
        rejectCoachButton.setStyle("-fx-background-color:#C93A2F;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:10;");
        rejectCoachButton.setOnAction(e -> {
                Coach selectedCoach = coachTable.getSelectionModel().getSelectedItem();
                if (selectedCoach != null) {
                        selectedCoach.setClubName("");
                        selectedCoach.setRequestStatus("Rejected");
                        selectedCoach.setStatus("Rejected");
                        new CoachController().updateCoach(selectedCoach);
                        com.footballmanager.controller.NotificationController.addNotification(
                                com.footballmanager.controller.NotificationController.createCoachRequestRejectedNotification(
                                        selectedCoach.getCoach(),
                                        approvedClub != null ? approvedClub.getClubName() : "Club"
                                )
                        );
                        coachTable.getItems().setAll(new CoachController().getCoachesByClub(approvedClub != null ? approvedClub.getClubName() : ""));
                }
        });
////////////////////////////////////////////////////////////////////////////////////////
/// FETCH ALL COACHES DATA
        Button fetchbtn = new Button("Fetch info");
        fetchbtn.setPrefWidth(180);
        fetchbtn.setPrefHeight(35);
        fetchbtn.setStyle("-fx-background-color:#65419A;-fx-text-fill:white;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:10");
        fetchbtn.setOnAction(e->{
                if (approvedClub != null && approvedClub.getClubName() != null && !approvedClub.getClubName().trim().isEmpty()) {
                        coachTable.getItems().setAll(new CoachController().getCoachesByClub(approvedClub.getClubName()));
                } else {
                        coachTable.getItems().setAll(new CoachController().getCoaches());
                }
        });
////////////////////////////////////////////////////////////////////////////////
/// CLEAR TABLE
        Button clearTableButton = new Button("Clear Table");

        clearTableButton.setPrefWidth(180);
        clearTableButton.setPrefHeight(35);

        clearTableButton.setStyle(
                "-fx-background-color:#C93A2F;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;"
        );

        clearTableButton.setOnAction(e -> {

        coachTable.getItems().clear();

        });
////////////////////////////////////////////////////////////////////////////////////////////////////////
/// COACH FORM BOX

        GridPane actionButtons = new GridPane();
        actionButtons.setHgap(10);
        actionButtons.setVgap(10);
        actionButtons.add(updateCoachButton, 0, 0);
        actionButtons.add(approveCoachButton, 1, 0);
        actionButtons.add(rejectCoachButton, 2, 0);
        actionButtons.add(fetchbtn, 0, 1);
        actionButtons.add(clearTableButton, 1, 1);

    VBox coachFormBox = new VBox(
            10,
            coachFormTitle,
            coachFormSubtitle,
            coachField,
            emailField,
            phoneField,
            specializationField,
            teamField,
            actionButtons
    );

    coachFormBox.setPadding(
            new Insets(20)
    );

    coachFormBox.setStyle(
            "-fx-background-color:#FFFDF9;" +
            "-fx-background-radius:15;" +
            "-fx-border-color:#E7E1DB;" +
            "-fx-border-radius:15;"
    );


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN CONTENT

    VBox mainBox = new VBox(
            20,
            header,
            tableBox,
            coachFormBox
    );

    mainBox.setPadding(
            new Insets(25)
    );

    mainBox.setAlignment(
            Pos.TOP_LEFT
    );


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SCROLL PANE

    ScrollPane scrollPane = new ScrollPane();

    scrollPane.setContent(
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
            "-fx-background-color:#FAF8F5;"
    );


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN LAYOUT

    root.setLeft(leftPanel);
    root.setCenter(scrollPane);
    root.setStyle("-fx-background-color:#FAF8F5;");


////////////////////////////////////////////////////////////////////////////////////////////////////////
/// COACHES SCENE

    Scene coachesScene = new Scene(
            root,
            Login.loginStage.getWidth(),
            Login.loginStage.getHeight()
    );

    Login.loginStage.setMaximized(true);

    scene = coachesScene;

    return scene;

}

}