package com.footballmanager.view;

import com.footballmanager.controller.PlayerController;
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
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.concurrent.Task;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class Players {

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

        public Scene getPlayersScene(
                        Runnable callBackDashboard,
                        Runnable callBackCoaches,
                        Runnable callBackPlayers,
                        Runnable callBackLogin) {
                return getPlayersScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin, () -> {});
        }

        public Scene getPlayersScene(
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

                Label clubName = new Label("Club Admin");
                clubName.setStyle(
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

                VBox brandText = new VBox(2, clubName, adminLabel);
                brandText.setAlignment(Pos.CENTER_LEFT);

                HBox brand = new HBox(12, logoIcon, brandText);
                brand.setAlignment(Pos.CENTER_LEFT);

                Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
                Button coachesButton = createSidebarButton("♧", "Coaches", false, "#EEE5DC");
                Button playersButton = createSidebarButton("⚽", "Players", true, "#EEE5DC");
                Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
                notificationsButton.setDisable(false);

                Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");

                com.footballmanager.model.Club approvedClub = new ClubAdminDashboard().findApprovedClub();
                boolean clubIsApproved = approvedClub != null;
                clubRequestButton.setDisable(clubIsApproved);
                if (clubIsApproved) {
                                clubRequestButton.setStyle(
                                                "-fx-background-color:#D7D3CE;" +
                                                                "-fx-text-fill:#34343D;" +
                                                                "-fx-font-size:15px;" +
                                                                "-fx-font-weight:bold;" +
                                                                "-fx-background-radius:12;" +
                                                                "-fx-padding:0 18 0 20;" +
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
                if (approvedClub == null) {
                                profileButton.setStyle(
                                                "-fx-background-color:#D7D3CE;" +
                                                                "-fx-text-fill:#34343D;" +
                                                                "-fx-font-size:15px;" +
                                                                "-fx-font-weight:bold;" +
                                                                "-fx-background-radius:12;" +
                                                                "-fx-padding:0 18 0 20;" +
                                                                "-fx-cursor:hand;"
                                );
                }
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

                // Dashboard Navigation
                dashboardButton.setOnAction(e -> {

                        callBackDashboard.run();

                });

                // Coaches Navigation
                coachesButton.setOnAction(e -> {

                        callBackCoaches.run();

                });

                // Players Navigation
                playersButton.setOnAction(e -> {

                        callBackPlayers.run();

                });

                notificationsButton.setOnAction(e -> {
                        callBackNotifications.run();
                });

                // Logout Navigation
                logoutButton.setOnAction(e -> {

                        callBackLogin.run();

                });

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// LEFT PANEL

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
                                logoutButton);

                leftPanel.setPrefWidth(300);
                leftPanel.setMinWidth(300);
                leftPanel.setPadding(new Insets(32, 18, 22, 18));
                leftPanel.setStyle("-fx-background-color:#F3E9DF;");

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// PLAYERS CONTENT

                Text pageTitle = new Text(
                                "Players Management");

                pageTitle.setStyle(
                                "-fx-font-size:32px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-fill:#1E293B;");

                Region titleUnderline = new Region();
                titleUnderline.setMinWidth(0);
                titleUnderline.setPrefHeight(4);
                titleUnderline.setMaxWidth(Double.MAX_VALUE);
                titleUnderline.setStyle(
                                "-fx-background-color:#E57B16;" +
                                                "-fx-background-radius:3;");

                VBox titleBox = new VBox(8, pageTitle, titleUnderline);
                titleBox.setFillWidth(true);

                Label subtitle = new Label(
                                "Review player registration requests and update approved player information.");

                subtitle.setStyle(
                                "-fx-font-size:16px;" +
                                                "-fx-text-fill:#64748B;");

                VBox heading = new VBox(8, titleBox, subtitle);
                heading.setMaxWidth(Double.MAX_VALUE);
                heading.setFillWidth(true);

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// TABLE

                TableView<Playermodel> playerTable = new TableView<>();

                playerTable.setPrefHeight(350);

                playerTable.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-border-color:#E7E1DB;" +
                                                "-fx-border-width:1;" +
                                                "-fx-background-radius:14;" +
                                                "-fx-border-radius:14;");

                TableColumn<Playermodel, String> playerColumn = new TableColumn<>("Players");

                TableColumn<Playermodel, String> usernameColumn = new TableColumn<>("Username");

                TableColumn<Playermodel, String> emailColumn = new TableColumn<>("Email");

                TableColumn<Playermodel, String> ageColumn = new TableColumn<>("Age");

                TableColumn<Playermodel, String> genderColumn = new TableColumn<>("Gender");

                TableColumn<Playermodel, String> clubNameColumn = new TableColumn<>("Club");

                TableColumn<Playermodel, String> teamColumn = new TableColumn<>("Team");

                TableColumn<Playermodel, String> statusColumn = new TableColumn<>("Status");

                TableColumn<Playermodel, String> actionColumn = new TableColumn<>("Action");

                TableColumn<Playermodel, String> requestStatusColumn = new TableColumn<>("Request");

                playerColumn.setPrefWidth(180);

                usernameColumn.setPrefWidth(150);
                emailColumn.setPrefWidth(220);

                ageColumn.setPrefWidth(120);

                genderColumn.setPrefWidth(150);

                clubNameColumn.setPrefWidth(180);
                teamColumn.setPrefWidth(180);

                statusColumn.setPrefWidth(150);

                actionColumn.setPrefWidth(150);
                requestStatusColumn.setPrefWidth(130);

                playerColumn.setCellValueFactory(
                                new PropertyValueFactory<>("player"));

                usernameColumn.setCellValueFactory(
                                new PropertyValueFactory<>("username"));
                emailColumn.setCellValueFactory(
                                new PropertyValueFactory<>("email"));

                ageColumn.setCellValueFactory(
                                new PropertyValueFactory<>("age"));

                genderColumn.setCellValueFactory(
                                new PropertyValueFactory<>("gender"));

                clubNameColumn.setCellValueFactory(
                                new PropertyValueFactory<>("clubName"));

                teamColumn.setCellValueFactory(
                                new PropertyValueFactory<>("team"));

                statusColumn.setCellValueFactory(
                                new PropertyValueFactory<>("status"));

                actionColumn.setCellValueFactory(
                                new PropertyValueFactory<>("action"));

                requestStatusColumn.setCellValueFactory(
                                new PropertyValueFactory<>("requestStatus"));

                playerTable.getColumns().addAll(
                                playerColumn,
                                usernameColumn,
                                emailColumn,
                                ageColumn,
                                genderColumn,
                                clubNameColumn,
                                teamColumn,
                                statusColumn,
                                actionColumn,
                                requestStatusColumn);

                Task<java.util.List<Playermodel>> loadPlayersTask = new Task<>() {
                        @Override
                        protected java.util.List<Playermodel> call() {
                                java.util.List<Playermodel> players = new PlayerController().getPlayers();
                                com.footballmanager.model.Club approvedClub = new ClubAdminDashboard().findApprovedClub();
                                if (approvedClub == null || approvedClub.getClubName() == null || approvedClub.getClubName().trim().isEmpty()) {
                                        return java.util.Collections.emptyList();
                                }
                                return PlayerController.filterPlayersForClub(players, approvedClub.getClubName());
                        }
                };
                loadPlayersTask.setOnSucceeded(e -> playerTable.getItems().setAll(loadPlayersTask.getValue()));
                loadPlayersTask.setOnFailed(e -> new Alert(Alert.AlertType.ERROR,
                                "Players could not be loaded from Firebase.").showAndWait());
                Thread loadPlayersThread = new Thread(loadPlayersTask, "load-players");
                loadPlayersThread.setDaemon(true);
                loadPlayersThread.start();

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// TABLE BOX

                Label tableTitle = new Label(
                                "Players");

                tableTitle.setStyle(
                                "-fx-font-size:20px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-text-fill:#1E293B;");

                Label tableSubtitle = new Label(
                                "View players currently registered under the club.");

                tableSubtitle.setStyle(
                                "-fx-text-fill:#64748B;");

                VBox tableBox = new VBox(
                                10,
                                tableTitle,
                                tableSubtitle,
                                playerTable);

                tableBox.setPadding(
                                new Insets(20));

                tableBox.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:15;" +
                                                "-fx-border-color:#E7E1DB;" +
                                                "-fx-border-radius:15;");

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// PLAYER FORM

                Label playerFormTitle = new Label(
                                "Player Info");

                playerFormTitle.setStyle(
                                "-fx-font-size:20px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-text-fill:#1E293B;");

                Label playerFormSubtitle = new Label(
                                "Review the request and complete the player information before approval.");

                playerFormSubtitle.setStyle(
                                "-fx-text-fill:#64748B;");

                TextField playerField = new TextField();

                playerField.setPromptText(
                                "Player Name");

                TextField ageField = new TextField();

                ageField.setPromptText(
                                "Age");

                TextField genderField = new TextField();

                genderField.setPromptText(
                                "Gender");

                ComboBox<String> teamsField = new ComboBox<>();
                teamsField.getItems().addAll("Male", "Female", "U-19 Male", "U-19 Female");
                teamsField.setPromptText("Team");
                teamsField.setMaxWidth(Double.MAX_VALUE);

                TextField statusField = new TextField();

                statusField.setPromptText(
                                "Status");

                TextField actionField = new TextField();

                actionField.setPromptText(
                                "Action");

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// DELETE PLAYER BUTTON

                Button deleteButton = new Button(
                                "Delete Player");

                deleteButton.setPrefWidth(180);

                deleteButton.setPrefHeight(35);

                deleteButton.setStyle(
                                "-fx-background-color:#DC2626;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:14px;" +
                                                "-fx-background-radius:5;");

                Button updateButton = new Button(
                                "Update Player");

                updateButton.setPrefWidth(180);
                updateButton.setPrefHeight(35);
                updateButton.setStyle(
                                "-fx-background-color:#16A34A;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:14px;" +
                                                "-fx-background-radius:5;");

                Button approveButton = new Button("Approve Request");
                approveButton.setPrefWidth(180);
                approveButton.setPrefHeight(35);
                approveButton.setStyle("-fx-background-color: #16A34A;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:5;");

                Button rejectButton = new Button("Reject Request");
                rejectButton.setPrefWidth(180);
                rejectButton.setPrefHeight(35);
                rejectButton.setStyle("-fx-background-color: #DC2626;-fx-text-fill:white;-fx-font-size:14px;-fx-background-radius:5;");

                approveButton.setOnAction(e -> updateRequest(playerTable, "Approved", "Active"));
                rejectButton.setOnAction(e -> updateRequest(playerTable, "Rejected", "Rejected"));

                HBox requestButtons = new HBox(10, approveButton, rejectButton);
                requestButtons.setVisible(false);
                requestButtons.setManaged(false);

                playerTable.getSelectionModel().selectedItemProperty()
                                .addListener((observable, oldPlayer, selectedPlayer) -> {
                                        if (selectedPlayer != null) {
                                                playerField.setText(selectedPlayer.getPlayer());
                                                ageField.setText(selectedPlayer.getAge());
                                                genderField.setText(selectedPlayer.getGender());
                                                teamsField.setValue(selectedPlayer.getTeam());
                                                statusField.setText(selectedPlayer.getStatus());
                                                actionField.setText(selectedPlayer.getAction());

                                                boolean isPendingRequest = "Pending".equalsIgnoreCase(selectedPlayer.getRequestStatus())
                                                                || "Pending".equalsIgnoreCase(selectedPlayer.getStatus());
                                                requestButtons.setVisible(isPendingRequest);
                                                requestButtons.setManaged(isPendingRequest);
                                        } else {
                                                requestButtons.setVisible(false);
                                                requestButtons.setManaged(false);
                                        }
                                });

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// DELETE PLAYER BUTTON ACTION

                deleteButton.setOnAction(e -> {

                        Playermodel selectedPlayer = playerTable.getSelectionModel().getSelectedItem();

                        if (selectedPlayer != null) {
                                if (new PlayerController().deletePlayer(playerDocumentId(selectedPlayer))) {
                                        // Get approved club for notification
                                        com.footballmanager.model.Club approvedClubForDelete = new ClubAdminDashboard().findApprovedClub();
                                        String deleteClubName = approvedClubForDelete != null ? approvedClubForDelete.getClubName() : "Club";
                                        
                                        // Add player removed notification
                                        com.footballmanager.controller.NotificationController.addNotification(
                                                com.footballmanager.controller.NotificationController.createPlayerRemovedNotification(
                                                        selectedPlayer.getPlayer(),
                                                        deleteClubName
                                                )
                                        );
                                        
                                        playerTable.getItems().setAll(new PlayerController().getPlayers());
                                } else {
                                        new Alert(Alert.AlertType.ERROR, "Player could not be deleted from Firebase.")
                                                        .showAndWait();
                                }
                        }

                });

                updateButton.setOnAction(e -> {
                        Playermodel selectedPlayer = playerTable.getSelectionModel().getSelectedItem();
                        if (selectedPlayer == null) {
                                new Alert(Alert.AlertType.WARNING, "Select a player to update.").showAndWait();
                                return;
                        }
                        if (!hasPlayerData(playerField, ageField, genderField, teamsField, statusField, actionField)) {
                                new Alert(Alert.AlertType.WARNING, "Please fill in all player fields.").showAndWait();
                                return;
                        }
                        Playermodel editedPlayer = new Playermodel(
                                                        playerField.getText().trim(), ageField.getText().trim(),
                                                        genderField.getText().trim(),
                                                        teamsField.getValue(), statusField.getText().trim(),
                                                        actionField.getText().trim());
                        editedPlayer.setEmail(selectedPlayer.getEmail());
                        editedPlayer.setUsername(selectedPlayer.getUsername());
                        editedPlayer.setFirebaseUid(selectedPlayer.getFirebaseUid());
                        editedPlayer.setRequestStatus(selectedPlayer.getRequestStatus());
                        boolean updated = new PlayerController().updatePlayer(editedPlayer,
                                        playerDocumentId(selectedPlayer));
                        if (updated) {
                                playerTable.getItems().setAll(new PlayerController().getPlayers());
                                playerTable.getSelectionModel().clearSelection();
                                clearPlayerFields(playerField, ageField, genderField, teamsField, statusField,
                                                actionField);
                        } else {
                                new Alert(Alert.AlertType.ERROR, "Player could not be updated in Firebase.")
                                                .showAndWait();
                        }
                });

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// PLAYER FORM BOX

                HBox playerButtons = new HBox(10, updateButton, deleteButton);

                VBox createBox = new VBox(
                                10,
                                playerFormTitle,
                                playerFormSubtitle,
                                playerField,
                                ageField,
                                genderField,
                                teamsField,
                                statusField,
                                actionField,
                                playerButtons,
                                requestButtons);

                createBox.setPadding(
                                new Insets(20));

                createBox.setStyle(
                                "-fx-background-color:white;" +
                                                "-fx-background-radius:15;" +
                                                "-fx-border-color:#E7E1DB;" +
                                                "-fx-border-radius:15;");

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// MAIN CONTENT

                VBox mainBox = new VBox(
                                20,
                                titleBox,
                                tableBox,
                                createBox);

                mainBox.setPadding(
                                new Insets(25));

                mainBox.setAlignment(
                                Pos.TOP_LEFT);

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// SCROLL PANE

                ScrollPane scrollPane = new ScrollPane();

                scrollPane.setContent(
                                mainBox);

                scrollPane.setFitToWidth(true);

                scrollPane.setFitToHeight(false);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setVbarPolicy(
                                ScrollPane.ScrollBarPolicy.AS_NEEDED);

                scrollPane.setStyle(
                                "-fx-background-color:#F8FAFC;");

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// MAIN LAYOUT

                root.setLeft(leftPanel);

                root.setCenter(scrollPane);

                ////////////////////////////////////////////////////////////////////////////////////////////////////////
                /// PLAYERS SCENE

                Scene playersScene = new Scene(
                                root,
                                Login.loginStage.getWidth(),
                                Login.loginStage.getHeight());

                Login.loginStage.setMaximized(true);

                scene = playersScene;

                return scene;

        }

        private void updateRequest(TableView<Playermodel> playerTable, String requestStatus, String status) {
                Playermodel selectedPlayer = playerTable.getSelectionModel().getSelectedItem();
                if (selectedPlayer == null) {
                        new Alert(Alert.AlertType.WARNING, "Select a player request first.").showAndWait();
                        return;
                }
                boolean updated = new PlayerController().updateRequestStatus(
                                playerDocumentId(selectedPlayer), requestStatus, status);
                if (updated) {
                        // Add notification for player request approval
                        if ("Approved".equalsIgnoreCase(requestStatus)) {
                                com.footballmanager.model.Club approvedClubForNotification = new ClubAdminDashboard().findApprovedClub();
                                String notificationClubName = approvedClubForNotification != null ? approvedClubForNotification.getClubName() : "Club";
                                
                                com.footballmanager.controller.NotificationController.addNotification(
                                        com.footballmanager.controller.NotificationController.createPlayerAddedNotification(
                                                selectedPlayer.getPlayer(),
                                                notificationClubName
                                        )
                                );
                        }
                        playerTable.getItems().setAll(new PlayerController().getPlayers());
                } else {
                        new Alert(Alert.AlertType.ERROR, "Player request could not be updated in Firebase.")
                                        .showAndWait();
                }
        }

        private String playerDocumentId(Playermodel player) {
                return player.getFirebaseUid() == null || player.getFirebaseUid().trim().isEmpty()
                                ? player.getPlayer() : player.getFirebaseUid();
        }

        private boolean hasPlayerData(TextField playerField, TextField ageField, TextField genderField,
                        ComboBox<String> teamsField, TextField statusField, TextField actionField) {
                return !playerField.getText().trim().isEmpty() && !ageField.getText().trim().isEmpty()
                                && !genderField.getText().trim().isEmpty() && teamsField.getValue() != null
                                && !statusField.getText().trim().isEmpty() && !actionField.getText().trim().isEmpty();
        }

private void clearPlayerFields(TextField playerField, TextField ageField, TextField genderField,
                ComboBox<String> teamsField, TextField statusField, TextField actionField) {
        playerField.clear();
        ageField.clear();
        genderField.clear();
        teamsField.setValue(null);
        statusField.clear();
        actionField.clear();
}

}