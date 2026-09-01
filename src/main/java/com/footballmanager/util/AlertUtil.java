package com.footballmanager.util;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.util.Optional;

/**
 * Modern Alert & Toast Notification Utility tailored for SportX Dark/Lime Theme.
 */
public class AlertUtil {

    public static void showInfo(String title, String message) {
        showAlert(Alert.AlertType.INFORMATION, title, message);
    }

    public static void showWarning(String title, String message) {
        showAlert(Alert.AlertType.WARNING, title, message);
    }

    public static void showError(String title, String message) {
        showAlert(Alert.AlertType.ERROR, title, message);
    }

    public static boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        styleDialog(alert.getDialogPane());
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    private static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        styleDialog(alert.getDialogPane());
        alert.showAndWait();
    }

    private static void styleDialog(DialogPane dialogPane) {
        dialogPane.setStyle(
                "-fx-background-color: #182234; " +
                "-fx-border-color: #10B981; " +
                "-fx-border-width: 1.5; " +
                "-fx-border-radius: 12; " +
                "-fx-background-radius: 12; " +
                "-fx-font-family: 'Segoe UI', sans-serif;"
        );
        dialogPane.lookup(".content.label").setStyle("-fx-text-fill: #F8FAFC; -fx-font-size: 14px;");
    }

    /**
     * Display a floating micro-interaction toast message inside a parent StackPane.
     */
    public static void showToast(StackPane rootPane, String message, boolean isSuccess) {
        if (rootPane == null) return;

        Label label = new Label((isSuccess ? "✓ " : "⚠ ") + message);
        label.setStyle(
                "-fx-text-fill: #FFFFFF; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 13px; " +
                "-fx-padding: 10 20 10 20;"
        );

        HBox toastBox = new HBox(label);
        toastBox.setAlignment(Pos.CENTER);
        toastBox.setMaxWidth(400);
        toastBox.setMaxHeight(45);
        toastBox.setStyle(
                "-fx-background-color: " + (isSuccess ? "#10B981" : "#EF4444") + "; " +
                "-fx-background-radius: 20; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 4);"
        );
        StackPane.setAlignment(toastBox, Pos.TOP_CENTER);
        StackPane.setMargin(toastBox, new javafx.geometry.Insets(20, 0, 0, 0));

        rootPane.getChildren().add(toastBox);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(250), toastBox);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);

        PauseTransition stay = new PauseTransition(Duration.seconds(2.5));

        FadeTransition fadeOut = new FadeTransition(Duration.millis(350), toastBox);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> rootPane.getChildren().remove(toastBox));

        fadeIn.setOnFinished(e -> stay.play());
        stay.setOnFinished(e -> fadeOut.play());
        fadeIn.play();
    }
}
