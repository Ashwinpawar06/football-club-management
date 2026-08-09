package com.footballmanager.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class CoachDashboard {

    private Scene scene;

    Scene getDashboardScene(Runnable callBackAction) {

        Label title = new Label("Coach");

        title.setStyle(
                "-fx-font-size:28px;-fx-font-weight:bold;"
        );


        Label subtitle = new Label("Coach Dashboard");

        subtitle.setStyle(
                "-fx-font-size:18px;-fx-text-fill:gray;"
        );


        Button playersButton = new Button("View Players");

        playersButton.setPrefWidth(300);
        playersButton.setPrefHeight(45);

        playersButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button trainingButton = new Button("Training Schedule");

        trainingButton.setPrefWidth(300);
        trainingButton.setPrefHeight(45);

        trainingButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button matchesButton = new Button("Upcoming Matches");

        matchesButton.setPrefWidth(300);
        matchesButton.setPrefHeight(45);

        matchesButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button performanceButton = new Button("Player Performance");

        performanceButton.setPrefWidth(300);
        performanceButton.setPrefHeight(45);

        performanceButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button logoutButton = new Button("Logout");

        logoutButton.setPrefWidth(300);
        logoutButton.setPrefHeight(45);

        logoutButton.setStyle(
                "-fx-background-color:#DC2626;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        logoutButton.setOnAction(e -> {
            callBackAction.run();
        });


        VBox vb = new VBox(
                18,
                title,
                subtitle,
                playersButton,
                trainingButton,
                matchesButton,
                performanceButton,
                logoutButton
        );

        vb.setAlignment(Pos.CENTER);

        vb.setStyle(
                "-fx-background-color:#F5F7FA;-fx-padding:40px;"
        );


        Scene dashboardScene = new Scene(
                vb,
                850,
                650
        );

        scene = dashboardScene;

        return scene;
    }
}
