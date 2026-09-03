package com.footballmanager.view.components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.VBox;

/** Loading state that can be placed above a dashboard in a StackPane. */
public class LoadingOverlay extends VBox {

    public LoadingOverlay(String message) {
        getStyleClass().add("loading-overlay");
        setAlignment(Pos.CENTER);
        setSpacing(12);
        ProgressIndicator progress = new ProgressIndicator();
        progress.setMaxSize(42, 42);
        Label label = new Label(message);
        label.getStyleClass().add("muted-text");
        getChildren().addAll(progress, label);
    }
}
