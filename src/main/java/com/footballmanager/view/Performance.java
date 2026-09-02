package com.footballmanager.view;

import com.footballmanager.controller.PerformanceController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.PerformanceModel;
import com.footballmanager.model.Playermodel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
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

import java.util.List;

public class Performance {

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

    public Scene getPerformanceScene(
            Runnable callBackDashboard,
            Runnable callBackAttendance,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin
    ) {
        return getPerformanceScene(callBackDashboard, callBackAttendance, callBackTournament, callBackPerformance, callBackLogin, () -> {}, () -> {});
    }

    public Scene getPerformanceScene(
            Runnable callBackDashboard,
            Runnable callBackAttendance,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin,
            Runnable callBackProfile
    ) {
        return getPerformanceScene(callBackDashboard, callBackAttendance, callBackTournament, callBackPerformance, callBackLogin, callBackProfile, () -> {});
    }

    public Scene getPerformanceScene(
            Runnable callBackDashboard,
            Runnable callBackAttendance,
            Runnable callBackTournament,
            Runnable callBackPerformance,
            Runnable callBackLogin,
            Runnable callBackProfile,
            Runnable callBackNotifications
    ) {

        ////////////////////////////////////////////////////////////////
        // ROOT

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");


        ////////////////////////////////////////////////////////////////
        // LEFT PANEL

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label coachName = new Label("Coach");
        coachName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label roleLabel = new Label("Coach Panel");
        roleLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, coachName, roleLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton =
                createSidebarButton("▦", "Dashboard", false, "#EEE5DC");

        Button attendanceButton =
                createSidebarButton("✓", "Attendance", false, "#EEE5DC");

        Button tournamentButton =
                createSidebarButton("🏆", "Tournament", false, "#EEE5DC");

        Button performanceButton =
                createSidebarButton("📈", "Performance", true, "#EEE5DC");

        Button notificationsButton =
                createSidebarButton("♢", "Notifications", false, "#EEE5DC");

        Button profileButton =
                createSidebarButton("👤", "Profile", false, "#EEE5DC");

        Button clubRequestButton =
                createSidebarButton("✉", "Club Request", false, "#EEE5DC");

        Button logoutButton =
                createSidebarButton("🚪", "Logout", false, "#F1DDD4");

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

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                attendanceButton,
                tournamentButton,
                performanceButton,
                notificationsButton,
                profileButton,
                clubRequestButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");


        ////////////////////////////////////////////////////////////////
        // HEADER

        Label pageTitle = new Label("Player Performance Management");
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

        Label subtitle = new Label("View and update performance of players in your team.");
        subtitle.setStyle(
                "-fx-font-size:14px;" +
                "-fx-text-fill:#66636A;"
        );

        VBox header = new VBox(8, titleBox, subtitle);


        ////////////////////////////////////////////////////////////////
        // PERFORMANCE TABLE

        Label tableTitle =
                new Label("Player Performance");

        tableTitle.setStyle(
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );


        TableView<PerformanceModel> table =
                new TableView<>();

        table.setPrefHeight(300);
        table.setFixedCellSize(42);
        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:14;" +
                "-fx-border-radius:14;"
        );


        TableColumn<PerformanceModel, String> nameCol =
                new TableColumn<>("Player Name");

        nameCol.setCellValueFactory(
                new PropertyValueFactory<>("playerName")
        );

        nameCol.setPrefWidth(180);


        TableColumn<PerformanceModel, String> positionCol =
                new TableColumn<>("Position");

        positionCol.setCellValueFactory(
                new PropertyValueFactory<>("position")
        );

        positionCol.setPrefWidth(120);


        TableColumn<PerformanceModel, Integer> goalsCol =
                new TableColumn<>("Goals");

        goalsCol.setCellValueFactory(
                new PropertyValueFactory<>("goals")
        );

        goalsCol.setPrefWidth(100);


        TableColumn<PerformanceModel, Integer> assistsCol =
                new TableColumn<>("Assists");

        assistsCol.setCellValueFactory(
                new PropertyValueFactory<>("assists")
        );

        assistsCol.setPrefWidth(100);


        TableColumn<PerformanceModel, Double> ratingCol =
                new TableColumn<>("Rating");

        ratingCol.setCellValueFactory(
                new PropertyValueFactory<>("rating")
        );

        ratingCol.setPrefWidth(100);


        TableColumn<PerformanceModel, String> attendanceCol =
                new TableColumn<>("Attendance");

        attendanceCol.setCellValueFactory(
                new PropertyValueFactory<>("attendance")
        );

        attendanceCol.setPrefWidth(140);


        table.getColumns().addAll(
                nameCol,
                positionCol,
                goalsCol,
                assistsCol,
                ratingCol,
                attendanceCol
        );


        ////////////////////////////////////////////////////////////////
        // LOAD PERFORMANCE FROM FIRESTORE

        PerformanceController performanceController =
                new PerformanceController();

        // List<PerformanceModel> performanceList =
        //         performanceController.getAllPerformance();

        // table.getItems().addAll(
        //         performanceList
        // );


        VBox tableBox =
                new VBox(
                        12,
                        tableTitle,
                        table
                );

        tableBox.setPadding(
                new Insets(20, 20, 18, 20)
        );

        tableBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:16;" +
                "-fx-border-radius:16;"
        );


        ////////////////////////////////////////////////////////////////
        // UPDATE PERFORMANCE FORM

        Label formTitle =
                new Label(
                        "Update Performance"
                );

        formTitle.setStyle(
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );


        ComboBox<String> playerBox =
                new ComboBox<>();

        playerBox.setPromptText(
                "Select Player"
        );

        playerBox.setPrefWidth(250);
        playerBox.setStyle(
                "-fx-background-color:#F9F7F5;" +
                "-fx-border-color:#D9D3CC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );


        TextField goalsField =
                new TextField();

        goalsField.setPromptText(
                "Goals Scored"
        );
        goalsField.setStyle(
                "-fx-background-color:#F9F7F5;" +
                "-fx-border-color:#D9D3CC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );


        TextField assistsField =
                new TextField();

        assistsField.setPromptText(
                "Assists"
        );
        assistsField.setStyle(
                "-fx-background-color:#F9F7F5;" +
                "-fx-border-color:#D9D3CC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );


        Slider ratingSlider =
                new Slider(
                        0,
                        10,
                        0
                );

        ratingSlider.setShowTickLabels(true);
        ratingSlider.setShowTickMarks(true);
        ratingSlider.setMajorTickUnit(2);
        ratingSlider.setMinorTickCount(1);
        ratingSlider.setBlockIncrement(0.5);
        ratingSlider.setStyle(
                "-fx-control-inner-background:#F9F7F5;" +
                "-fx-accent:#D97919;"
        );


        ComboBox<String> attendanceBox =
                new ComboBox<>();

        attendanceBox.getItems().addAll(
                "Excellent",
                "Good",
                "Average",
                "Poor"
        );

        attendanceBox.setPromptText(
                "Attendance Status"
        );
        attendanceBox.setStyle(
                "-fx-background-color:#F9F7F5;" +
                "-fx-border-color:#D9D3CC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );


        TextField remarksField =
                new TextField();

        remarksField.setPromptText(
                "Coach Remarks"
        );
        remarksField.setStyle(
                "-fx-background-color:#F9F7F5;" +
                "-fx-border-color:#D9D3CC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );


        ////////////////////////////////////////////////////////////
        // LOAD PLAYERS INTO DROPDOWN AND TABLE

        try {

        PlayerController playerController =
                new PlayerController();

        List<Playermodel> players =
                playerController.getPlayers();

        for (Playermodel player : players) {

                String playerName =
                        player.getPlayer();

                String position =
                        player.getTeam() != null
                                ? player.getTeam()
                                : "N/A";


                // ADD PLAYER TO DROPDOWN
                playerBox.getItems().add(playerName);


                // CHECK IF PERFORMANCE EXISTS
                PerformanceModel performance =
                        performanceController
                                .getPerformance(playerName);


                if (performance != null) {

                // Existing performance
                table.getItems().add(
                        performance
                );

                } else {

                // Player without performance
                table.getItems().add(
                        new PerformanceModel(
                                playerName,
                                position,
                                0,
                                0,
                                0.0,
                                "Not Rated",
                                ""
                        )
                );
                }
        }

        } catch (Exception e) {

        e.printStackTrace();
        }


        ////////////////////////////////////////////////////////////////
        // PLAYER SELECTED

        playerBox.setOnAction(e -> {

            String playerName =
                    playerBox.getValue();

            if (playerName == null) {
                return;
            }

            PerformanceModel performance =
                    performanceController
                            .getPerformance(playerName);


            if (performance != null) {

                goalsField.setText(
                        String.valueOf(
                                performance.getGoals()
                        )
                );


                assistsField.setText(
                        String.valueOf(
                                performance.getAssists()
                        )
                );


                ratingSlider.setValue(
                        performance.getRating()
                );


                if (performance.getAttendance()
                        != null) {

                    attendanceBox.setValue(
                            performance.getAttendance()
                    );

                } else {

                    attendanceBox.setValue(null);
                }


                remarksField.setText(
                        performance.getRemarks()
                                != null
                                ? performance.getRemarks()
                                : ""
                );

            } else {

                // No performance exists yet

                goalsField.setText("0");

                assistsField.setText("0");

                ratingSlider.setValue(0);

                attendanceBox.setValue(null);

                remarksField.clear();
            }
        });


        ////////////////////////////////////////////////////////////////
        // FORM GRID

        GridPane formGrid =
                new GridPane();

        formGrid.setHgap(15);
        formGrid.setVgap(15);


        Label playerLabel = new Label("Player:");
        playerLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(playerLabel, 0, 0);
        formGrid.add(playerBox, 1, 0);

        Label goalsLabel = new Label("Goals:");
        goalsLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(goalsLabel, 0, 1);
        formGrid.add(goalsField, 1, 1);

        Label assistsLabel = new Label("Assists:");
        assistsLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(assistsLabel, 0, 2);
        formGrid.add(assistsField, 1, 2);

        Label ratingLabel = new Label("Match Rating:");
        ratingLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(ratingLabel, 0, 3);
        formGrid.add(ratingSlider, 1, 3);

        Label attendanceLabel = new Label("Attendance:");
        attendanceLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(attendanceLabel, 0, 4);
        formGrid.add(attendanceBox, 1, 4);

        Label remarksLabel = new Label("Remarks:");
        remarksLabel.setStyle("-fx-text-fill:#5F5C63; -fx-font-weight:bold;");
        formGrid.add(remarksLabel, 0, 5);
        formGrid.add(remarksField, 1, 5);


        ////////////////////////////////////////////////////////////////
        // BUTTONS

        Button updateBtn =
                new Button(
                        "Update Performance"
                );

        updateBtn.setPrefWidth(220);
        updateBtn.setPrefHeight(40);

        updateBtn.setStyle(
                "-fx-background-color:#D97919;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );


        Button resetBtn =
                new Button("Reset");

        resetBtn.setPrefWidth(120);
        resetBtn.setPrefHeight(40);

        resetBtn.setStyle(
                "-fx-background-color:#F3E9DF;" +
                "-fx-text-fill:#252531;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );


        ////////////////////////////////////////////////////////////////
        // UPDATE BUTTON

        updateBtn.setOnAction(e -> {

            String playerName =
                    playerBox.getValue();

            if (playerName == null ||
                    playerName.trim().isEmpty()) {

                System.out.println(
                        "Please select a player"
                );

                return;
            }


            try {

                int goals =
                        Integer.parseInt(
                                goalsField
                                        .getText()
                                        .trim()
                        );


                int assists =
                        Integer.parseInt(
                                assistsField
                                        .getText()
                                        .trim()
                        );


                double rating =
                        ratingSlider.getValue();


                String attendance =
                        attendanceBox.getValue();


                String remarks =
                        remarksField
                                .getText()
                                .trim();


                // Find position from Players collection

                String position = "N/A";

                try {

                    PlayerController pc =
                            new PlayerController();

                    List<Playermodel> players =
                            pc.getPlayers();

                    for (Playermodel p : players) {

                        if (p.getPlayer()
                                .equals(playerName)) {

                            position =
                                    p.getTeam() != null
                                            ? p.getTeam()
                                            : "N/A";

                            break;
                        }
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();
                }


                ////////////////////////////////////////////////////////
                // SAVE TO FIRESTORE

                boolean success =
                        performanceController
                                .updatePerformance(
                                        playerName,
                                        position,
                                        goals,
                                        assists,
                                        rating,
                                        attendance,
                                        remarks
                                );


                if (success) {

                    System.out.println(
                            "Performance updated successfully!"
                    );


                    ////////////////////////////////////////////////////
                    // UPDATE TABLE

                    boolean found = false;

                    for (PerformanceModel p :
                            table.getItems()) {

                        if (p.getPlayerName()
                                .equals(playerName)) {

                            p.setPosition(position);
                            p.setGoals(goals);
                            p.setAssists(assists);
                            p.setRating(rating);
                            p.setAttendance(attendance);
                            p.setRemarks(remarks);

                            found = true;

                            break;
                        }
                    }


                    ////////////////////////////////////////////////////
                    // IF PLAYER WAS NOT ALREADY IN TABLE

                    if (!found) {

                        table.getItems().add(
                                new PerformanceModel(
                                        playerName,
                                        position,
                                        goals,
                                        assists,
                                        rating,
                                        attendance,
                                        remarks
                                )
                        );
                    }


                    table.refresh();


                } else {

                    System.out.println(
                            "Performance update failed."
                    );
                }


            } catch (NumberFormatException ex) {

                System.out.println(
                        "Goals and Assists must be numbers."
                );

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });


        ////////////////////////////////////////////////////////////////
        // RESET BUTTON

        resetBtn.setOnAction(e -> {

            playerBox.setValue(null);

            goalsField.clear();

            assistsField.clear();

            ratingSlider.setValue(0);

            attendanceBox.setValue(null);

            remarksField.clear();
        });


        ////////////////////////////////////////////////////////////////
        // BUTTON BOX

        HBox buttonBox =
                new HBox(
                        12,
                        updateBtn,
                        resetBtn
                );


        ////////////////////////////////////////////////////////////////
        // FORM BOX

        VBox formBox =
                new VBox(
                        15,
                        formTitle,
                        formGrid,
                        buttonBox
                );

        formBox.setPadding(
                new Insets(20)
        );

        formBox.setPrefWidth(550);

        formBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:16;" +
                "-fx-border-radius:16;"
        );


        ////////////////////////////////////////////////////////////////
        // MAIN CONTENT

        VBox content =
                new VBox(
                        18,
                        header,
                        tableBox,
                        formBox
                );

        content.setAlignment(
                Pos.TOP_LEFT
        );

        content.setPadding(
                new Insets(28, 30, 30, 30)
        );

        content.setStyle(
                "-fx-background-color:#F8F4F0;"
        );


        root.setLeft(leftPanel);

        root.setCenter(content);


        ////////////////////////////////////////////////////////////////
        // SCENE

        Scene performanceScene =
                new Scene(
                        root,
                        1440,
                        850
                );


        

        scene = performanceScene;

        return scene;
    }
}