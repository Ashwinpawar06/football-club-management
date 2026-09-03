package com.footballmanager.util;

import java.net.URL;
import java.util.Arrays;
import java.util.Objects;

import com.footballmanager.model.Role;
import com.footballmanager.view.components.AssociationSidebar;
import com.footballmanager.view.components.RoleMainLayout;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** Centralizes scene changes and enforces role access at navigation boundaries. */
public final class NavigationManager {

    public static final double WINDOW_WIDTH = 1440;
    public static final double WINDOW_HEIGHT = 850;

    private static final NavigationManager INSTANCE = new NavigationManager();

    private Stage primaryStage;
    private Scene loginScene;
    private Scene roleScene;
    private RoleMainLayout roleLayout;
    private Role shellRole;

    private NavigationManager() {
    }

    public static NavigationManager getInstance() {
        return INSTANCE;
    }

    public void initialize(Stage stage) {
        this.primaryStage = Objects.requireNonNull(stage, "stage");
        enforceFixedWindow();
    }

    public void registerLoginScene(Scene scene) {
        this.loginScene = Objects.requireNonNull(scene, "scene");
        applyGlobalStyles(scene);
    }

    public void navigate(Scene scene, Role... allowedRoles) {
        Objects.requireNonNull(scene, "scene");
        requireInitialized();

        if (allowedRoles != null && allowedRoles.length > 0) {
            Role currentRole = SessionManager.getInstance().requireSession().role();
            boolean permitted = Arrays.stream(allowedRoles).anyMatch(role -> role == currentRole);
            if (!permitted) {
                throw new SecurityException("The current user is not allowed to open this screen.");
            }
        }

        applyGlobalStyles(scene);
        SessionManager.Session session = SessionManager.getInstance().getCurrentSession().orElse(null);
        if (session == null || !(scene.getRoot() instanceof BorderPane pageRoot) || pageRoot.getCenter() == null) {
            runOnFxThread(() -> {
                primaryStage.setScene(scene);
                enforceFixedWindow();
            });
            return;
        }

        String route = findRoute(scene.getRoot(), session.role());
        Node content = pageRoot.getCenter();
        pageRoot.setCenter(null);
        Node incomingSidebar = pageRoot.getLeft();
        pageRoot.setLeft(null);

        runOnFxThread(() -> {
            if (roleLayout == null || shellRole != session.role()) {
                Node permanentSidebar = isAssociationRole(session.role())
                        ? AssociationSidebar.create(route)
                        : incomingSidebar;
                if (permanentSidebar == null) {
                    permanentSidebar = new StackPane();
                }
                roleLayout = new RoleMainLayout(permanentSidebar);
                roleScene = new Scene(roleLayout, WINDOW_WIDTH, WINDOW_HEIGHT);
                applyGlobalStyles(roleScene);
                shellRole = session.role();
            }
            roleLayout.showContent(route, content);
            if (primaryStage.getScene() != roleScene) {
                primaryStage.setScene(roleScene);
            }
            enforceFixedWindow();
        });
    }

    public void showLogin() {
        requireInitialized();
        if (loginScene == null) {
            throw new IllegalStateException("The login scene has not been registered.");
        }
        SessionManager.getInstance().clearSession();
        roleScene = null;
        roleLayout = null;
        shellRole = null;
        runOnFxThread(() -> {
            primaryStage.setScene(loginScene);
            enforceFixedWindow();
        });
    }

    public void applyGlobalStyles(Scene scene) {
        URL stylesheet = NavigationManager.class.getResource("/css/app.css");
        if (stylesheet != null && !scene.getStylesheets().contains(stylesheet.toExternalForm())) {
            scene.getStylesheets().add(stylesheet.toExternalForm());
        }
    }

    private void requireInitialized() {
        if (primaryStage == null) {
            throw new IllegalStateException("NavigationManager has not been initialized.");
        }
    }

    private void enforceFixedWindow() {
        primaryStage.setMaximized(false);
        primaryStage.setFullScreen(false);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(WINDOW_WIDTH);
        primaryStage.setMaxWidth(WINDOW_WIDTH);
        primaryStage.setMinHeight(WINDOW_HEIGHT);
        primaryStage.setMaxHeight(WINDOW_HEIGHT);
        primaryStage.setWidth(WINDOW_WIDTH);
        primaryStage.setHeight(WINDOW_HEIGHT);
        Platform.runLater(primaryStage::centerOnScreen);
    }

    private boolean isAssociationRole(Role role) {
        return role == Role.ASSOCIATION_ADMIN || role == Role.SUPER_ADMIN;
    }

    private String findRoute(Parent root, Role role) {
        if (root.getUserData() instanceof String routeHint && !routeHint.isBlank()) {
            return routeHint;
        }
        String[] routes = isAssociationRole(role)
                ? new String[] { AssociationRoutes.DASHBOARD, AssociationRoutes.CLUBS,
                        AssociationRoutes.TOURNAMENTS, AssociationRoutes.PLAYERS,
                        AssociationRoutes.MATCHES, AssociationRoutes.APPROVALS,
                        AssociationRoutes.REPORTS, AssociationRoutes.NOTIFICATIONS }
                : new String[] { "Dashboard", "My Profile", "Profile", "My Team", "Membership & Fees", "Players / Members", "Players",
                        "Teams", "Coaches", "Fees", "Attendance", "Training", "My Performance", "Performance", "Fitness",
                        "Tournaments", "Matches", "Club Operations", "Notifications", "Club Profile" };
        for (Node node : root.lookupAll(".sidebar-button-active")) {
            if (node instanceof Button button) {
                String route = normalizeRoute(button.getText(), routes);
                if (route != null) return route;
            }
        }
        for (String route : routes) {
            for (Node node : root.lookupAll(".label")) {
                if (node instanceof javafx.scene.control.Label label
                        && label.getText() != null
                        && label.getText().toLowerCase().contains(route.toLowerCase())) {
                    return route;
                }
            }
        }
        return "Dashboard";
    }

    private String normalizeRoute(String text, String[] routes) {
        if (text == null) return null;
        for (String route : routes) {
            if (text.toLowerCase().contains(route.toLowerCase())) return route;
        }
        return null;
    }

    private void runOnFxThread(Runnable action) {
        if (Platform.isFxApplicationThread()) {
            action.run();
        } else {
            Platform.runLater(action);
        }
    }
}
