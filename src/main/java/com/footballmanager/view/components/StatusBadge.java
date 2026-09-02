package com.footballmanager.view.components;

import javafx.scene.control.Label;

/** Consistent status label for tables and detail screens. */
public class StatusBadge extends Label {

    public StatusBadge(String status) {
        super(status == null || status.isBlank() ? "Unknown" : status);
        getStyleClass().add("status-badge");
        String normalized = getText().trim().toLowerCase();
        if (normalized.contains("active") || normalized.contains("approved") || normalized.contains("paid")) {
            getStyleClass().add("status-success");
        } else if (normalized.contains("pending") || normalized.contains("upcoming")) {
            getStyleClass().add("status-warning");
        } else if (normalized.contains("reject") || normalized.contains("suspend") || normalized.contains("overdue")) {
            getStyleClass().add("status-danger");
        } else {
            getStyleClass().add("status-neutral");
        }
    }
}
