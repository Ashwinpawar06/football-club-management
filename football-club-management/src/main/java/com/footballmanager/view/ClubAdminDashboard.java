package com.footballmanager.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class ClubAdminDashboard {

private Scene scene;
public Scene getDashboardScene(Runnable callBackDashboard, Runnable callBackLogin, Runnable callBackCoaches, Runnable callBackPlayers) {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL

    // Page Title
    Label title = new Label("Club Admin");
    title.setStyle(
            "-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:white;"
    );

    // Dashboard Button
    Button dashboardButton = new Button("Dashboard");
    dashboardButton.setPrefWidth(220);
    dashboardButton.setPrefHeight(45);

    dashboardButton.setStyle(
            "-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // Coaches Button
    Button coachesButton = new Button("Coaches");
    coachesButton.setPrefWidth(220);
    coachesButton.setPrefHeight(45);
    coachesButton.setStyle(
            "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // Players Button
    Button playersButton = new Button("Players");
    playersButton.setPrefWidth(220);
    playersButton.setPrefHeight(45);
    playersButton.setStyle(
            "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // Logout Button
    Button logoutButton = new Button("Logout");
    logoutButton.setPrefWidth(220);
    logoutButton.setPrefHeight(45);
    logoutButton.setStyle(
            "-fx-background-color:#DC2626;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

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

    // Logout Navigation
    logoutButton.setOnAction(e -> {
        callBackLogin.run();

    });

    // Left Panel
    VBox leftPanel = new VBox(
            18,
            title,
            dashboardButton,
            coachesButton,
            playersButton,
            logoutButton
    );

    leftPanel.setAlignment(Pos.TOP_CENTER);
    leftPanel.setStyle(
            "-fx-background-color:#1E3A8A;-fx-padding:35px 20px;"
    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// DASHBOARD CONTENT

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN LAYOUT

    BorderPane root = new BorderPane();
    root.setLeft(leftPanel);

    // Dashboard Scene
    Scene dashboardScene = new Scene(root, Login.loginStage.getWidth(), Login.loginStage.getHeight());
    Login.loginStage.setMaximized(true); 
    scene = dashboardScene;

    return scene;

}

}