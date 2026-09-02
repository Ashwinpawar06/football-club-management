package com.footballmanager.view.components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/** Reusable dashboard metric card. */
public class StatCard extends VBox {

    private final Label valueLabel = new Label("—");

    public StatCard(String icon, String title, String accentStyleClass) {
        getStyleClass().add("stat-card");
        setSpacing(14);

        Label iconLabel = new Label(icon);
        iconLabel.getStyleClass().addAll("stat-icon", accentStyleClass);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("stat-title");
        valueLabel.getStyleClass().add("stat-value");

        VBox copy = new VBox(3, titleLabel, valueLabel);
        HBox row = new HBox(13, iconLabel, copy);
        row.setAlignment(Pos.CENTER_LEFT);
        getChildren().add(row);
    }

    public void setValue(String value) {
        valueLabel.setText(value == null ? "—" : value);
    }
}
