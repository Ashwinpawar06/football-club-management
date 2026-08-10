package com.footballmanager.view;

import javafx.geometry.Pos;

import javafx.scene.Scene;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Clubs {

    private Scene scene;


    public Scene getClubsScene(
            Runnable callBackDashboard,
            Runnable callBackTournaments,
            Runnable callBackLogin
    ) {

       

        // Page Title
        Label title = new Label(
                "Sports Association Admin"
        );

        title.setStyle(
                "-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:white;"
        );


        // Dashboard Button
        Button dashboardButton =
                new Button("Dashboard");

        dashboardButton.setPrefWidth(220);

        dashboardButton.setPrefHeight(45);

        dashboardButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        // Clubs Button
        Button clubsButton =
                new Button("Clubs");

        clubsButton.setPrefWidth(220);

        clubsButton.setPrefHeight(45);

        clubsButton.setStyle(
                "-fx-background-color:#1D4ED8;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        // Tournaments Button
        Button tournamentsButton =
                new Button("Tournaments");

        tournamentsButton.setPrefWidth(220);

        tournamentsButton.setPrefHeight(45);

        tournamentsButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        // Logout Button
        Button logoutButton =
                new Button("Logout");

        logoutButton.setPrefWidth(220);

        logoutButton.setPrefHeight(45);

        logoutButton.setStyle(
                "-fx-background-color:#DC2626;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        // Dashboard Navigation
        dashboardButton.setOnAction(e -> {

            callBackDashboard.run();

        });


        // Clubs Navigation
        clubsButton.setOnAction(e -> {

            // Already on Clubs

        });


        // Tournaments Navigation
        tournamentsButton.setOnAction(e -> {

            callBackTournaments.run();

        });


        // Logout Navigation
        logoutButton.setOnAction(e -> {

            callBackLogin.run();

        });


        // Left Panel
        VBox leftPanel =
                new VBox(
                        18,
                        title,
                        dashboardButton,
                        clubsButton,
                        tournamentsButton,
                        logoutButton
                );

        

        leftPanel.setAlignment(
                Pos.TOP_CENTER
        );

        leftPanel.setStyle("-fx-background-color:#1E3A8A;-fx-padding:35px 20px;");


        


        // Main Layout
        BorderPane root =new BorderPane();

        root.setLeft(leftPanel);

        


        // Clubs Scene
        Scene clubsScene =
                new Scene(
                        root,
                        Login.loginStage.getWidth(),
                        Login.loginStage.getHeight()
                );


        scene = clubsScene;


        return scene;

    }

}