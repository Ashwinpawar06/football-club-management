package com.footballmanager.view;

import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.view.components.AssociationSidebar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class AssociationNotifications extends Notifications {

    @Override
    protected java.util.List<com.footballmanager.model.NotificationItem> getFilteredNotifications() {
        return com.footballmanager.controller.NotificationController.filterAssociationNotifications(
                com.footballmanager.controller.NotificationController.getNotifications()
        );
    }

    @Override
    protected Button createSidebarButton(String icon, String text, boolean selected, String hoverColor) {
        Button button = new Button(icon + "   " + text);
        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(javafx.scene.control.ContentDisplay.LEFT);
        button.setStyle(
                "-fx-background-color:" + (selected ? "#252531" : "transparent") + ";" +
                        "-fx-text-fill:" + (selected ? "white" : "#34343D") + ";" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e -> {
            if (!selected) {
                button.setStyle(
                        "-fx-background-color:" + hoverColor + ";" +
                                "-fx-text-fill: #252531;" +
                                "-fx-font-size:15px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:12;" +
                                "-fx-padding:0 18 0 20;" +
                                "-fx-cursor:hand;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            if (!selected) {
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

    public Scene getNotificationsScene(
            Runnable callBackDashboard,
            Runnable callBackClubs,
            Runnable callBackTournaments,
            Runnable callBackLogin) {

        Label logoIcon = new Label("⚽");
        logoIcon.setPrefSize(58, 58);
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label associationName = new Label("Sports Association");
        associationName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label adminPanel = new Label("Admin Panel");
        adminPanel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, associationName, adminPanel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button clubsButton = createSidebarButton("♧", "Clubs", false, "#EEE5DC");
        Button tournamentsButton = createSidebarButton("🏆", "Tournaments", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", true, "#EEE5DC");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        clubsButton.setOnAction(e -> callBackClubs.run());
        tournamentsButton.setOnAction(e -> callBackTournaments.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, javafx.scene.layout.Priority.ALWAYS);

        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");
        logoutButton.setOnAction(e -> callBackLogin.run());

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                clubsButton,
                tournamentsButton,
                notificationsButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        return buildNotificationsScene(
                AssociationSidebar.create(AssociationRoutes.NOTIFICATIONS),
                "Latest updates, alerts, and team notices for the association.");
    }
}
