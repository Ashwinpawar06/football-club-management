package com.footballmanager.view;

import com.footballmanager.controller.ClubRequestController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class ClubRequest {

    private Scene scene;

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

    private void configureField(TextField field) {
        field.setPrefHeight(48);
        field.setStyle(
                "-fx-background-color:#FFFFFF;" +
                "-fx-border-color:#D9E1EC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:15px;" +
                "-fx-padding:12 14 12 14;" +
                "-fx-text-fill:#1E293B;" +
                "-fx-prompt-text-fill:#94A3B8;"
        );
    }

    private void configureArea(TextArea area) {
        area.setPrefHeight(140);
        area.setWrapText(true);
        area.setStyle(
                "-fx-control-inner-background:#FFFFFF;" +
                "-fx-background-color:#FFFFFF;" +
                "-fx-border-color:#D9E1EC;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:15px;" +
                "-fx-padding:12 14 12 14;" +
                "-fx-text-fill:#1E293B;" +
                "-fx-prompt-text-fill:#94A3B8;"
        );
    }

    public Scene getClubRequestScene(Runnable callBackDashboard) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#F6F1EC;");

        VBox content = new VBox(22);
        content.setPadding(new Insets(28, 28, 32, 28));
        content.setMaxWidth(Double.MAX_VALUE);
        content.setFillWidth(true);

        HBox header = new HBox(18);
        header.setAlignment(Pos.CENTER_LEFT);

        Button backButton = new Button("←  Back");
        backButton.setPrefWidth(120);
        backButton.setPrefHeight(42);
        backButton.setStyle(
                "-fx-background-color:#FFFDFB;" +
                "-fx-border-color:#E7DFD7;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:#252531;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        backButton.setOnAction(e -> callBackDashboard.run());

        Label brandIcon = new Label("⚽");
        brandIcon.setPrefSize(42, 42);
        brandIcon.setAlignment(Pos.CENTER);
        brandIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:14;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;"
        );

        VBox titleBlock = new VBox(6);
        Label title = new Label("Club Request");
        title.setStyle("-fx-font-size:31px; -fx-font-weight:bold; -fx-text-fill:#252531;");

        Label subtitle = new Label("Fill in the details below to send a club registration request.");
        subtitle.setStyle("-fx-font-size:15px; -fx-text-fill:#6D6870;");

        titleBlock.getChildren().addAll(title, subtitle);
        header.getChildren().addAll(backButton, brandIcon, titleBlock);

        HBox headerRow = new HBox();
        headerRow.setAlignment(Pos.CENTER_LEFT);
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Label statusBadge = new Label("Sports Association");
        statusBadge.setAlignment(Pos.CENTER);
        statusBadge.setPadding(new Insets(8, 14, 8, 14));
        statusBadge.setStyle(
                "-fx-background-color:#FBE6D4;" +
                "-fx-background-radius:999;" +
                "-fx-text-fill:#D97919;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );
        headerRow.getChildren().addAll(header, headerSpacer, statusBadge);

        VBox formCard = new VBox(22);
        formCard.setPadding(new Insets(26, 28, 26, 28));
        formCard.setMaxWidth(Double.MAX_VALUE);
        formCard.setFillWidth(true);
        formCard.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:20;" +
                "-fx-border-color:#E8E1DA;" +
                "-fx-border-radius:20;"
        );

        HBox formHeader = new HBox();
        formHeader.setAlignment(Pos.CENTER_LEFT);
        Label formAccent = new Label("╔");
        formAccent.setStyle("-fx-text-fill:#E88720; -fx-font-size:20px; -fx-font-weight:bold;");
        VBox formText = new VBox(4);

        Label formTitle = new Label("Club Details");
        formTitle.setStyle("-fx-font-size:25px; -fx-font-weight:bold; -fx-text-fill:#252531;");

        Label formSubtitle = new Label("Provide the key information about your club.");
        formSubtitle.setStyle("-fx-font-size:15px; -fx-text-fill:#64748B;");
        formText.getChildren().addAll(formTitle, formSubtitle);
        formHeader.getChildren().addAll(formAccent, formText);

        Label clubNameLabel = new Label("Club Name *");
        clubNameLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField clubNameField = new TextField();
        clubNameField.setPromptText("Enter club name");
        configureField(clubNameField);

        Label locationLabel = new Label("Location *");
        locationLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField locationField = new TextField();
        locationField.setPromptText("Enter location (City/Region)");
        configureField(locationField);

        Label adminNameLabel = new Label("Admin Name *");
        adminNameLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField adminNameField = new TextField();
        adminNameField.setPromptText("Enter admin name");
        configureField(adminNameField);

        Label emailLabel = new Label("Email Address *");
        emailLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter admin email");
        configureField(emailField);

        Label phoneLabel = new Label("Phone Number *");
        phoneLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter phone number");
        configureField(phoneField);

        Label yearLabel = new Label("Founded Year");
        yearLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextField yearField = new TextField();
        yearField.setPromptText("Enter founded year (e.g. 2020)");
        configureField(yearField);

        VBox clubNameBox = new VBox(7, clubNameLabel, clubNameField);
        VBox locationBox = new VBox(7, locationLabel, locationField);
        VBox adminNameBox = new VBox(7, adminNameLabel, adminNameField);
        VBox emailBox = new VBox(7, emailLabel, emailField);
        VBox phoneBox = new VBox(7, phoneLabel, phoneField);
        VBox yearBox = new VBox(7, yearLabel, yearField);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(30);
        formGrid.setVgap(20);
        ColumnConstraints column1 = new ColumnConstraints();
        column1.setPercentWidth(50);
        ColumnConstraints column2 = new ColumnConstraints();
        column2.setPercentWidth(50);
        formGrid.getColumnConstraints().addAll(column1, column2);

        formGrid.add(clubNameBox, 0, 0);
        formGrid.add(locationBox, 1, 0);
        formGrid.add(adminNameBox, 0, 1);
        formGrid.add(emailBox, 1, 1);
        formGrid.add(phoneBox, 0, 2);
        formGrid.add(yearBox, 1, 2);

        Label descriptionLabel = new Label("Description *");
        descriptionLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#334155;");
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Tell us about your club...");
        configureArea(descriptionArea);
        VBox descriptionBox = new VBox(7, descriptionLabel, descriptionArea);

        Button sendButton = new Button("➤  Send Request");
        sendButton.setPrefWidth(220);
        sendButton.setPrefHeight(50);
        sendButton.setStyle(
                "-fx-background-color:#E88720;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        );
        sendButton.setOnMouseEntered(e -> sendButton.setStyle(
                "-fx-background-color:#F29A32;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;" +
                "-fx-effect:dropshadow(gaussian, rgba(232,135,32,0.35), 12, 0.25, 0, 3);"
        ));
        sendButton.setOnMouseExited(e -> sendButton.setStyle(
                "-fx-background-color:#E88720;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;"
        ));

        sendButton.setOnAction(e -> {
            if (
                    clubNameField.getText().isEmpty() ||
                    locationField.getText().isEmpty() ||
                    adminNameField.getText().isEmpty() ||
                    emailField.getText().isEmpty() ||
                    phoneField.getText().isEmpty() ||
                    descriptionArea.getText().isEmpty()
            ) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Missing Information");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all required fields.");
                alert.showAndWait();
                return;
            }

            ClubRequestController controller = new ClubRequestController();
            controller.sendClubRequest(
                    clubNameField.getText(),
                    locationField.getText(),
                    adminNameField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    yearField.getText(),
                    descriptionArea.getText()
            );

            com.footballmanager.controller.NotificationController.addNotification(
                    com.footballmanager.controller.NotificationController.createVerificationPendingNotification(
                            clubNameField.getText(),
                            "Club"
                    )
            );

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Request Sent");
            alert.setHeaderText(null);
            alert.setContentText("Your club registration request has been sent successfully.");
            alert.showAndWait();

            clubNameField.clear();
            locationField.clear();
            adminNameField.clear();
            emailField.clear();
            phoneField.clear();
            yearField.clear();
            descriptionArea.clear();
        });

        HBox buttonBox = new HBox(sendButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(12, 0, 0, 0));

        formCard.getChildren().addAll(formHeader, formGrid, descriptionBox, buttonBox);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background:#F6F1EC; -fx-background-color:#F6F1EC; -fx-border-color:transparent;");
        scrollPane.setPadding(new Insets(0));

        content.getChildren().addAll(headerRow, formCard);
        root.setCenter(scrollPane);
        root.setPrefWidth(Login.loginStage.getWidth());
        root.setPrefHeight(Login.loginStage.getHeight());

        scene = new Scene(root, Login.loginStage.getWidth(), Login.loginStage.getHeight());
        return scene;
    }
}