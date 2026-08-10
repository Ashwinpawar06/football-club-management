package com.footballmanager.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SportsAssociationDashboard {

    private Scene scene;

    Scene getDashboardScene(Runnable callBackAction) {

        Label title = new Label("Sports Association Admin");

        title.setStyle(
                "-fx-font-size:28px;-fx-font-weight:bold;"
        );


        Label subtitle = new Label("Management Dashboard");

        subtitle.setStyle(
                "-fx-font-size:18px;-fx-text-fill:gray;"
        );


        Button clubsButton = new Button("Manage Clubs");

        clubsButton.setPrefWidth(300);
        clubsButton.setPrefHeight(45);

        clubsButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button playersButton = new Button("Manage Players");

        playersButton.setPrefWidth(300);
        playersButton.setPrefHeight(45);

        playersButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button coachesButton = new Button("Manage Coaches");

        coachesButton.setPrefWidth(300);
        coachesButton.setPrefHeight(45);

        coachesButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button competitionsButton = new Button("Manage Competitions");

        competitionsButton.setPrefWidth(300);
        competitionsButton.setPrefHeight(45);

        competitionsButton.setStyle(
                "-fx-background-color:#2563EB;-fx-text-fill:white;-fx-font-size:15px;-fx-background-radius:5;"
        );


        Button matchesButton = new Button("Manage Matches");

        matchesButton.setPrefWidth(300);
        matchesButton.setPrefHeight(45);

        matchesButton.setStyle(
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
                clubsButton,
                playersButton,
                coachesButton,
                competitionsButton,
                matchesButton,
                logoutButton
        );

        vb.setAlignment(Pos.CENTER);

        vb.setStyle(
                "-fx-background-color:#F5F7FA;-fx-padding:40px;"
        );


        Scene dashboardScene = new Scene(
                vb,
                Login.loginStage.getWidth(),
                Login.loginStage.getHeight()
        );

        scene = dashboardScene;

        return scene;
    }
}