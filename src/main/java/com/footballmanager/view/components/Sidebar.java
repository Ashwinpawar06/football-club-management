package com.footballmanager.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Shared sidebar shell used by role dashboards. */
public class Sidebar extends VBox {

    private final VBox menu = new VBox(7);
    private final VBox footer = new VBox(7);
    private Button activeButton;

    public Sidebar(String productName, String roleName) {
        getStyleClass().add("sidebar");
        setPrefWidth(260);
        setMinWidth(260);
        setMaxWidth(260);
        setPadding(new Insets(28, 18, 22, 18));
        setSpacing(26);

        Label mark = new Label("CF");
        mark.getStyleClass().add("brand-mark");
        Label product = new Label(productName);
        product.getStyleClass().add("brand-title");
        Label role = new Label(roleName);
        role.getStyleClass().add("brand-role");
        VBox brandText = new VBox(2, product, role);
        HBox brand = new HBox(11, mark, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        getChildren().addAll(brand, menu, spacer, footer);
    }

    public Button addItem(String icon, String text, boolean active, Runnable action) {
        Button button = createButton(icon, text, active);
        button.setUserData(text);
        button.setOnAction(event -> {
            setActive(text);
            action.run();
        });
        menu.getChildren().add(button);
        if (active) {
            activeButton = button;
        }
        return button;
    }

    /** Changes only the selected styling; the sidebar instance stays mounted. */
    public void setActive(String itemText) {
        Button requestedButton = null;
        for (javafx.scene.Node node : menu.getChildren()) {
            if (node instanceof Button button && itemText.equals(button.getUserData())) {
                requestedButton = button;
                break;
            }
        }
        // Profile and other secondary pages are not main menu items. In that
        // case preserve the current module highlight.
        if (requestedButton == null) return;
        for (javafx.scene.Node node : menu.getChildren()) {
            if (node instanceof Button button) {
                button.getStyleClass().remove("sidebar-button-active");
            }
        }
        requestedButton.getStyleClass().add("sidebar-button-active");
        activeButton = requestedButton;
    }

    public Button addFooterItem(String icon, String text, Runnable action) {
        Button button = createButton(icon, text, false);
        button.getStyleClass().add("sidebar-footer-button");
        button.setOnAction(event -> action.run());
        footer.getChildren().add(button);
        return button;
    }

    private Button createButton(String icon, String text, boolean active) {
        Button button = new Button(icon + "   " + text);
        button.getStyleClass().add("sidebar-button");
        if (active) {
            button.getStyleClass().add("sidebar-button-active");
        }
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        return button;
    }
}
