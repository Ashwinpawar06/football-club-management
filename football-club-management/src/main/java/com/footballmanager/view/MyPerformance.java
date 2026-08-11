package com.footballmanager.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class MyPerformance {

private Scene scene;
public Scene getMyPerformanceScene(Runnable callBackDashboard, Runnable callBackMyPerformance, Runnable callBackProfile, Runnable callBackLogin) {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL

    // Page Title
    Label title = new Label("Player");
    title.setStyle(
            "-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:white;"
    );

    // Dashboard Button
    Button dashboardButton = new Button("Dashboard");
    dashboardButton.setPrefWidth(220);
    dashboardButton.setPrefHeight(45);
    dashboardButton.setStyle(
            "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // My Performance Button
    Button myPerformanceButton = new Button("My Performance");
    myPerformanceButton.setPrefWidth(220);
    myPerformanceButton.setPrefHeight(45);
    myPerformanceButton.setStyle(
            "-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // Profile Button
    Button profileButton = new Button("Profile");
    profileButton.setPrefWidth(220);
    profileButton.setPrefHeight(45);
    profileButton.setStyle(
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

    // My Performance Navigation
    myPerformanceButton.setOnAction(e -> {
        callBackMyPerformance.run();

    });

    // Profile Navigation
    profileButton.setOnAction(e -> {
        callBackProfile.run();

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
            myPerformanceButton,
            profileButton,
            logoutButton
    );

    leftPanel.setAlignment(Pos.TOP_CENTER);
    leftPanel.setStyle(
            "-fx-background-color:#1E3A8A;-fx-padding:35px 20px;"
    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// WRITE UI CODE HERE

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MAIN LAYOUT

    BorderPane root = new BorderPane();
    root.setLeft(leftPanel);

    // My Performance Scene
    Scene myPerformanceScene = new Scene(root, Login.loginStage.getWidth(), Login.loginStage.getHeight());
    Login.loginStage.setMaximized(true);
    scene = myPerformanceScene;

    return scene;

}

}