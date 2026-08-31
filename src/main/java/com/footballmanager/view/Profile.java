package com.footballmanager.view;

import com.footballmanager.model.Playerprofilemodel;
import com.footballmanager.model.Playermodel;
import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.PlayerController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class Profile {

    private Button createSidebarButton(String icon, String text, String baseColor, String hoverColor) {
        Button button = new Button(icon + "   " + text);
        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        boolean active = "#252531".equals(baseColor);
        String textColor = active ? "white" : "#34343D";
        button.setStyle(
                "-fx-background-color:" + baseColor + ";" +
                "-fx-text-fill:" + textColor + ";" +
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

public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin) {
    return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, () -> {}, () -> {}, () -> {});
}

public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance) {
    return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, () -> {}, () -> {});
}

public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications) {
    return getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin, callBackAttendance, callBackNotifications, () -> {});
}

public Scene getProfileScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin, Runnable callBackAttendance, Runnable callBackNotifications, Runnable callBackTournaments) {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL
    BorderPane root = new BorderPane();
    root.setStyle("-fx-background-color:#FAF8F5;");

    Label logoIcon = new Label("⚽");
    logoIcon.setPrefSize(60, 60);
    logoIcon.setAlignment(Pos.CENTER);
    logoIcon.setStyle("-fx-background-color:#1E1F2A;-fx-background-radius:30;-fx-font-size:26px;-fx-text-fill:white;-fx-font-weight:bold;");

    Label title = new Label("Player");
    title.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:#1E1F2A;");

    Label panelLabel = new Label("Player Panel");
    panelLabel.setStyle("-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#5E5954;");

    VBox brandText = new VBox(2, title, panelLabel);
    brandText.setAlignment(Pos.CENTER_LEFT);

    HBox brand = new HBox(12, logoIcon, brandText);
    brand.setAlignment(Pos.CENTER_LEFT);

    Button dashboardButton = createSidebarButton("▦", "Dashboard", "transparent", "#E7E0D8");
    Button myPerformanceButton = createSidebarButton("▤", "My Performance", "#E1DED9", "#D9D4CE");
    Button attendanceButton = createSidebarButton("☰", "Attendance", "transparent", "#E7E0D8");
    Button tournamentsButton = createSidebarButton("🏆", "Tournaments", "transparent", "#E7E0D8");
    Button notificationsButton = createSidebarButton("♢", "Notifications", "transparent", "#E7E0D8");
    Button profileButton = createSidebarButton("◉", "Profile", "#252531", "#1E1F2A");

    Button logoutButton = createSidebarButton("🚪", "Logout", "transparent", "#F1DDD4");
    logoutButton.setStyle("-fx-background-color:#F1DDD4;-fx-text-fill:#34343D;-fx-font-size:15px;-fx-font-weight:bold;-fx-background-radius:12;-fx-border-color:#E7C7BF;-fx-border-width:1;-fx-padding:0 18 0 20;-fx-cursor:hand;");
    logoutButton.setOnMouseEntered(e -> logoutButton.setStyle("-fx-background-color:#EED6CD;-fx-text-fill:#34343D;-fx-font-size:15px;-fx-font-weight:bold;-fx-background-radius:12;-fx-border-color:#E7C7BF;-fx-border-width:1;-fx-padding:0 18 0 20;-fx-cursor:hand;"));
    logoutButton.setOnMouseExited(e -> logoutButton.setStyle("-fx-background-color:#F1DDD4;-fx-text-fill:#34343D;-fx-font-size:15px;-fx-font-weight:bold;-fx-background-radius:12;-fx-border-color:#E7C7BF;-fx-border-width:1;-fx-padding:0 18 0 20;-fx-cursor:hand;"));

    dashboardButton.setOnAction(e -> {
        callBackDashboard.run();
    });

    myPerformanceButton.setOnAction(e -> {
        callBackMyPerformance.run();
    });

    attendanceButton.setOnAction(e -> {
        callBackAttendance.run();
    });

    tournamentsButton.setOnAction(e -> {
        callBackTournaments.run();
    });

    notificationsButton.setOnAction(e -> {
        callBackNotifications.run();
    });

    profileButton.setOnAction(e -> {
        callBackProfile.run();
    });

    logoutButton.setOnAction(e -> {
        callBackLogin.run();
    });

    Region sidebarSpacer = new Region();
    VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

    VBox leftPanel = new VBox(
            15,
            brand,
            new Region(),
            dashboardButton,
            myPerformanceButton,
            attendanceButton,
            tournamentsButton,
            notificationsButton,
            profileButton,
            sidebarSpacer,
            logoutButton
    );

    leftPanel.setAlignment(Pos.TOP_CENTER);
    leftPanel.setPrefWidth(300);
    leftPanel.setMinWidth(300);
    leftPanel.setPadding(new Insets(32, 18, 22, 18));
    leftPanel.setStyle("-fx-background-color:#F3E9DF;-fx-border-color:transparent;-fx-border-width:0;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PLAYER DATA

            Playermodel savedPlayer = new PlayerController().getPlayerForLogin(
                    AuthController.getLocalId(), AuthController.getEmail());
    Playerprofilemodel player = new Playerprofilemodel(
            savedPlayer == null ? "Player" : savedPlayer.getUsername(),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getAge(), "N/A"),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getGender(), "N/A"),
            savedPlayer == null ? "N/A" : valueOrDefault(savedPlayer.getTeam(), "N/A"),
            savedPlayer == null ? "Pending" : valueOrDefault(savedPlayer.getStatus(), savedPlayer.getRequestStatus())
    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PAGE HEADER

    Label pageTitle = new Label("Player Profile");
    pageTitle.setStyle("-fx-font-size:32px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label subtitle = new Label(
            "View your personal and club information."
    );
    subtitle.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5C63;");

    VBox header = new VBox(
            5,
            pageTitle,
            subtitle
    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PROFILE HEADER

    Label playerInitial = new Label(
            player.getName().isEmpty()
                    ? ""
                    : player.getName().substring(0, 1).toUpperCase()
    );

    playerInitial.setPrefWidth(75);
    playerInitial.setPrefHeight(75);
    playerInitial.setAlignment(Pos.CENTER);

    playerInitial.setStyle("-fx-background-color:#252531;-fx-text-fill:white;-fx-font-size:30px;-fx-font-weight:bold;-fx-background-radius:50;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.18), 6, 0.2, 0, 2);");

    Label playerName = new Label(
            player.getName()
    );
    playerName.setStyle("-fx-font-size:26px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label categoryLabel = new Label(
            player.getCategory()
    );
    categoryLabel.setStyle("-fx-font-size:16px;-fx-text-fill:#5F5C63;");

    Label statusLabel = new Label(
            "● " + player.getStatus()
    );
    statusLabel.setStyle("-fx-font-size:15px;-fx-font-weight:bold;-fx-text-fill:#0C8F6A;");

    VBox profileDetails = new VBox(
            7,
            playerName,
            categoryLabel,
            statusLabel
    );

    HBox profileHeaderContent = new HBox(
            20,
            playerInitial,
            profileDetails
    );

    profileHeaderContent.setAlignment(Pos.CENTER_LEFT);

    VBox profileHeader = new VBox(
            profileHeaderContent
    );

    profileHeader.setPadding(new Insets(22));

    profileHeader.setStyle("-fx-background-color:white;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:14;-fx-border-radius:14;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.06), 8, 0.15, 0, 2);");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PERSONAL INFORMATION

    Label personalTitle = new Label("Personal Information");
    personalTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label nameTitle = new Label("Player Name");
    nameTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

    Label nameValue = new Label(
            player.getName()
    );
    nameValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    VBox nameBox = new VBox(
            5,
            nameTitle,
            nameValue
    );

    Label ageTitle = new Label("Age");
    ageTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

    Label ageValue = new Label(
            player.getAge()
    );
    ageValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    VBox ageBox = new VBox(
            5,
            ageTitle,
            ageValue
    );

    Label genderTitle = new Label("Gender");
    genderTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

    Label genderValue = new Label(
            player.getGender()
    );
    genderValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    VBox genderBox = new VBox(
            5,
            genderTitle,
            genderValue
    );

    Label usernameTitle = new Label("Username");
    usernameTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");
    Label usernameValue = new Label(savedPlayer == null ? "N/A" : savedPlayer.getUsername());
    usernameValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox usernameBox = new VBox(5, usernameTitle, usernameValue);

    Label emailTitle = new Label("Email");
    emailTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");
    Label emailValue = new Label(savedPlayer == null ? AuthController.getEmail() : savedPlayer.getEmail());
    emailValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");
    VBox emailBox = new VBox(5, emailTitle, emailValue);

    VBox personalBox = new VBox(
            18,
            personalTitle,
            nameBox,
            usernameBox,
            emailBox,
            ageBox,
            genderBox
    );

    personalBox.setPadding(new Insets(22));

    personalBox.setPrefWidth(430);

    personalBox.setStyle("-fx-background-color:white;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:14;-fx-border-radius:14;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.06), 8, 0.15, 0, 2);");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// CLUB INFORMATION

    Label clubTitle = new Label("Club Information");
    clubTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label categoryTitle = new Label("Category");
    categoryTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

    Label categoryValue = new Label(
            player.getCategory()
    );
    categoryValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    VBox categoryBox = new VBox(
            5,
            categoryTitle,
            categoryValue
    );

    Label statusTitle = new Label("Status");
    statusTitle.setStyle("-fx-font-size:13px;-fx-text-fill:#5F5C63;");

    Label statusValue = new Label(
            player.getStatus()
    );
    statusValue.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#0C8F6A;");

    VBox statusBox = new VBox(
            5,
            statusTitle,
            statusValue
    );

    VBox clubBox = new VBox(
            18,
            clubTitle,
            categoryBox,
            statusBox
    );

    clubBox.setPadding(new Insets(22));

    clubBox.setPrefWidth(430);

    clubBox.setStyle("-fx-background-color:white;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:14;-fx-border-radius:14;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.06), 8, 0.15, 0, 2);");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// INFORMATION SECTION

    HBox informationBox = new HBox(
            20,
            personalBox,
            clubBox
    );
    informationBox.setFillHeight(true);
    HBox.setHgrow(personalBox, Priority.ALWAYS);
    HBox.setHgrow(clubBox, Priority.ALWAYS);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// ACCOUNT STATUS

    Label accountTitle = new Label("Account Status");
    accountTitle.setStyle("-fx-font-size:20px;-fx-font-weight:bold;-fx-text-fill:#252531;");

    Label accountText = new Label(
            "Your player account is currently active."
    );

    accountText.setStyle("-fx-font-size:15px;-fx-text-fill:#5F5C63;");

    Label activeLabel = new Label("● ACTIVE");
    activeLabel.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#0C8F6A;");

    VBox accountBox = new VBox(
            10,
            accountTitle,
            accountText,
            activeLabel
    );

    accountBox.setPadding(new Insets(22));

    accountBox.setStyle("-fx-background-color:white;-fx-border-color:#E7E1DB;-fx-border-width:1;-fx-background-radius:14;-fx-border-radius:14;-fx-effect:dropshadow(gaussian, rgba(37,37,49,0.06), 8, 0.15, 0, 2);");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN CONTENT

    VBox mainBox = new VBox(
            20,
            header,
            profileHeader,
            informationBox,
            accountBox
    );

    mainBox.setPadding(new Insets(25));

    mainBox.setAlignment(Pos.TOP_LEFT);

    mainBox.setStyle("-fx-background-color:#F7F4F0;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SCROLL PANE

    ScrollPane scrollPane = new ScrollPane();

    scrollPane.setContent(mainBox);

    scrollPane.setFitToWidth(true);
    scrollPane.setFitToHeight(false);

    scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scrollPane.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scrollPane.setStyle("-fx-background-color:#F7F4F0;-fx-border-color:transparent;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN LAYOUT
    
    root.setLeft(leftPanel);
    root.setCenter(scrollPane);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN SCENE

    Scene profileScene = new Scene(
            root,
            1920,
            1080
    );

    Login.loginStage.setMaximized(true);

    scene = profileScene;

    return scene;

}

private String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
}

}