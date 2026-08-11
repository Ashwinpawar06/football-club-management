package com.footballmanager.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Performance {

private Scene scene;
public Scene getPerformanceScene(Runnable callBackDashboard, Runnable callBackAttendance, Runnable callBackPerformance, Runnable callBackLogin) {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LEFT PANEL

    // Page Title
    Label title = new Label("Coach");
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

    // Attendance Button
    Button attendanceButton = new Button("Attendance");
    attendanceButton.setPrefWidth(220);
    attendanceButton.setPrefHeight(45);
    attendanceButton.setStyle(
            "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
    );

    // Performance Button
    Button performanceButton = new Button("Performance");
    performanceButton.setPrefWidth(220);
    performanceButton.setPrefHeight(45);
    performanceButton.setStyle(
            "-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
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

    // Attendance Navigation
    attendanceButton.setOnAction(e -> {
        callBackAttendance.run();

    });

    // Performance Navigation
    performanceButton.setOnAction(e -> {
        callBackPerformance.run();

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
            attendanceButton,
            performanceButton,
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

    // Performance Scene
    Scene performanceScene = new Scene(root, Login.loginStage.getWidth(), Login.loginStage.getHeight());
    Login.loginStage.setMaximized(true);
    scene = performanceScene;
    return scene;

}

}