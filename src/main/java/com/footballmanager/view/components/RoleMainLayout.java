package com.footballmanager.view.components;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.footballmanager.model.Role;
import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.util.ClubAdminRoutes;
import com.footballmanager.util.SessionManager;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * Persistent authenticated application chrome. Navigation updates only center
 * content and the active-menu/top-bar state.
 */
public final class RoleMainLayout extends BorderPane {
    private final Sidebar sidebar;
    private final Node sidebarNode;
    private final Label title = new Label();
    private final Label subtitle = new Label();

    public RoleMainLayout(Node sidebarNode) {
        this.sidebarNode = sidebarNode;
        this.sidebar = sidebarNode instanceof Sidebar value ? value : null;
        if (sidebarNode instanceof Region region) {
            region.setMinWidth(260);
            region.setPrefWidth(260);
            region.setMaxWidth(260);
        }
        getStyleClass().add("root-layout");
        setLeft(sidebarNode);
        setTop(createTopBar());
    }

    public void showContent(String route, Node content) {
        if (sidebar != null) {
            sidebar.setActive(route);
        } else {
            updateLegacySidebar(route);
        }
        title.setText(route);
        subtitle.setText(subtitleFor(route));
        setCenter(content);
    }

    private void updateLegacySidebar(String route) {
        if (!(sidebarNode instanceof Parent parent)) return;
        for (Node node : parent.lookupAll(".button")) {
            if (!(node instanceof Button button)) continue;
            button.setStyle(null);
            if (!button.getStyleClass().contains("sidebar-button")) {
                button.getStyleClass().add("sidebar-button");
            }
            button.getStyleClass().remove("sidebar-button-active");
            String text = button.getText() == null ? "" : button.getText().toLowerCase();
            if (text.contains(route.toLowerCase())) {
                button.getStyleClass().add("sidebar-button-active");
            }
        }
    }

    private HBox createTopBar() {
        title.getStyleClass().add("topbar-title");
        subtitle.getStyleClass().add("topbar-subtitle");
        VBox heading = new VBox(2, title, subtitle);

        SessionManager.Session session = SessionManager.getInstance().getCurrentSession().orElse(null);
        String name = session == null ? "User" : session.name();
        String roleName = session == null ? "" : session.role().getDisplayName();
        Label date = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy")));
        date.getStyleClass().add("muted-text");
        Button notifications = new Button("Notifications");
        notifications.getStyleClass().add("secondary-button");
        if (session != null && isAssociationRole(session.role())) {
            notifications.setOnAction(event -> AssociationRoutes.open(AssociationRoutes.NOTIFICATIONS));
        } else if (session != null && session.role() == Role.CLUB_ADMIN) {
            notifications.setOnAction(event -> ClubAdminRoutes.open(ClubAdminRoutes.NOTIFICATIONS));
        } else {
            notifications.setDisable(true);
        }
        Label avatar = new Label(initials(name));
        avatar.getStyleClass().add("avatar");
        Label user = new Label(name);
        user.getStyleClass().add("profile-name");
        Label role = new Label(roleName);
        role.getStyleClass().add("profile-role");
        HBox profile = new HBox(9, avatar, new VBox(1, user, role));
        profile.setAlignment(Pos.CENTER_LEFT);
        profile.getStyleClass().add("profile-chip");
        if (session != null && session.role() == Role.CLUB_ADMIN) {
            profile.getStyleClass().add("profile-chip-clickable");
            profile.setOnMouseClicked(event -> ClubAdminRoutes.open(ClubAdminRoutes.PROFILE));
        }

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox bar = new HBox(14, heading, spacer, date, notifications, profile);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(12, 24, 12, 24));
        bar.setMinHeight(70);
        bar.setPrefHeight(70);
        bar.setMaxHeight(70);
        bar.getStyleClass().add("topbar");
        return bar;
    }

    private boolean isAssociationRole(Role role) {
        return role == Role.ASSOCIATION_ADMIN || role == Role.SUPER_ADMIN;
    }

    private String subtitleFor(String route) {
        SessionManager.Session current = SessionManager.getInstance().getCurrentSession().orElse(null);
        if (current != null && current.role() == Role.CLUB_ADMIN) {
            return switch (route) {
                case ClubAdminRoutes.DASHBOARD -> "Live club operations and financial overview";
                case ClubAdminRoutes.PLAYERS -> "Manage player profiles and memberships";
                case ClubAdminRoutes.TEAMS -> "Create teams and assign squads and coaches";
                case ClubAdminRoutes.COACHES -> "Manage coach profiles and assignments";
                case ClubAdminRoutes.FEES -> "Track fees, revenue, pending dues, and receipts";
                case ClubAdminRoutes.TOURNAMENTS -> "Available tournaments, fixtures, and matches";
                case ClubAdminRoutes.OPERATIONS -> "Manage grounds, memberships, and club expenses";
                case ClubAdminRoutes.NOTIFICATIONS -> "Club updates and action reminders";
                case ClubAdminRoutes.PROFILE -> "View and update complete club information";
                default -> "Club management";
            };
        }
        return switch (route) {
            case AssociationRoutes.DASHBOARD -> "Overview and live operational metrics";
            case AssociationRoutes.CLUBS -> "Manage affiliated clubs and administrators";
            case AssociationRoutes.TOURNAMENTS -> "Create and monitor association tournaments";
            case AssociationRoutes.PLAYERS -> "Review players across affiliated clubs";
            case AssociationRoutes.MATCHES -> "Manage fixtures, scores, and results";
            case AssociationRoutes.APPROVALS -> "Review pending registration and participation requests";
            case AssociationRoutes.REPORTS -> "Generate operational and financial reports";
            case AssociationRoutes.NOTIFICATIONS -> "Read and publish association notices";
            default -> "Sports association management";
        };
    }

    private String initials(String name) {
        String[] words = name == null ? new String[0] : name.trim().split("\\s+");
        if (words.length == 0 || words[0].isBlank()) return "U";
        return words.length == 1
                ? words[0].substring(0, Math.min(2, words[0].length())).toUpperCase()
                : (words[0].substring(0, 1) + words[words.length - 1].substring(0, 1)).toUpperCase();
    }
}
