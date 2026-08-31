package com.footballmanager.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.lang.reflect.Method;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class NotificationsSidebarTest {

    @BeforeAll
    static void initJavaFx() {
        try {
            Platform.startup(() -> {
            });
        } catch (IllegalStateException ignored) {
            // JavaFX toolkit already started.
        }
    }

    @Test
    void buildSidebarPanel_keepsLogoutAfterSpacer() {
        Notifications notifications = new Notifications();
        Button dashboardButton = new Button("Dashboard");
        Button logoutButton = new Button("Logout");

        VBox leftPanel = notifications.buildSidebarPanel("Player", dashboardButton, logoutButton);

        assertEquals(4, leftPanel.getChildren().size());
        assertSame(dashboardButton, leftPanel.getChildren().get(1));
        assertInstanceOf(Region.class, leftPanel.getChildren().get(2));
        assertSame(logoutButton, leftPanel.getChildren().get(3));
    }

    @Test
    void clubAdminNotifications_keepsFullClubNavigation() {
        ClubAdminNotifications notifications = new ClubAdminNotifications();

        Scene scene = notifications.getNotificationsScene(
                () -> {},
                () -> {},
                () -> {},
                () -> {}
        );

        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        assertEquals(9, leftPanel.getChildren().size());
        assertEquals("Dashboard", ((Button) leftPanel.getChildren().get(1)).getText());
        assertEquals("Coaches", ((Button) leftPanel.getChildren().get(2)).getText());
        assertEquals("Players", ((Button) leftPanel.getChildren().get(3)).getText());
        assertEquals("Club Request", ((Button) leftPanel.getChildren().get(4)).getText());
        assertEquals("Profile", ((Button) leftPanel.getChildren().get(5)).getText());
        assertEquals("Notifications", ((Button) leftPanel.getChildren().get(6)).getText());
        assertEquals("Logout", ((Button) leftPanel.getChildren().get(8)).getText());
    }

    @Test
    void clubAdminPages_keepSameNavigationOrder() {
        Coaches coaches = new Coaches();

        Scene scene = coaches.getCoachesScene(
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {}
        );

        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        assertEquals("Dashboard", ((Button) leftPanel.getChildren().get(1)).getText());
        assertEquals("Coaches", ((Button) leftPanel.getChildren().get(2)).getText());
        assertEquals("Players", ((Button) leftPanel.getChildren().get(3)).getText());
        assertEquals("Club Request", ((Button) leftPanel.getChildren().get(4)).getText());
        assertEquals("Profile", ((Button) leftPanel.getChildren().get(5)).getText());
        assertEquals("Notifications", ((Button) leftPanel.getChildren().get(6)).getText());
        assertEquals("Logout", ((Button) leftPanel.getChildren().get(8)).getText());
    }

    @Test
    void coachSidebar_includesProfileButton() {
        CoachDashboard dashboard = new CoachDashboard();

        Scene scene = dashboard.getDashboardScene(
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {}
        );

        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        assertEquals("Dashboard", ((Button) leftPanel.getChildren().get(1)).getText());
        assertEquals("Attendance", ((Button) leftPanel.getChildren().get(2)).getText());
        assertEquals("Tournament", ((Button) leftPanel.getChildren().get(3)).getText());
        assertEquals("Performance", ((Button) leftPanel.getChildren().get(4)).getText());
        assertEquals("Notifications", ((Button) leftPanel.getChildren().get(5)).getText());
        assertEquals("Profile", ((Button) leftPanel.getChildren().get(6)).getText());
        assertEquals("Logout", ((Button) leftPanel.getChildren().get(8)).getText());
    }

    @Test
    void coachSidebarButtons_navigate_to_profile_and_notifications_pages() throws Exception {
        Stage stage = new Stage();
        Login.loginStage = stage;
        Login.loginScene = new Scene(new StackPane());
        Login login = new Login();

        Method openCoachDashboard = Login.class.getDeclaredMethod("openCoachDashboard");
        openCoachDashboard.setAccessible(true);
        openCoachDashboard.invoke(login);

        Scene dashboardScene = stage.getScene();
        BorderPane root = (BorderPane) dashboardScene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();
        Button profileButton = (Button) leftPanel.getChildren().get(6);
        Button notificationsButton = (Button) leftPanel.getChildren().get(5);

        profileButton.fire();
        assertNotSame(dashboardScene, stage.getScene());

        openCoachDashboard.invoke(login);
        notificationsButton = (Button) ((VBox) ((BorderPane) stage.getScene().getRoot()).getLeft()).getChildren().get(5);
        notificationsButton.fire();
        assertNotSame(dashboardScene, stage.getScene());
    }

    @Test
    void playerSidebarButtons_navigate_to_tournaments_and_notifications_pages() throws Exception {
        Stage stage = new Stage();
        Login.loginStage = stage;
        Login.loginScene = new Scene(new StackPane());
        Login login = new Login();

        Method openPlayerDashboard = Login.class.getDeclaredMethod("openPlayerDashboard");
        openPlayerDashboard.setAccessible(true);
        openPlayerDashboard.invoke(login);

        Scene dashboardScene = stage.getScene();
        BorderPane root = (BorderPane) dashboardScene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();
        Button tournamentsButton = (Button) leftPanel.getChildren().get(4);
        Button notificationsButton = (Button) leftPanel.getChildren().get(5);

        tournamentsButton.fire();
        assertNotSame(dashboardScene, stage.getScene());

        openPlayerDashboard.invoke(login);
        notificationsButton = (Button) ((VBox) ((BorderPane) stage.getScene().getRoot()).getLeft()).getChildren().get(5);
        notificationsButton.fire();
        assertNotSame(dashboardScene, stage.getScene());
    }

    @Test
    void playerNotifications_hasSingleLogoutAction() {
        PlayerNotifications notifications = new PlayerNotifications();

        Scene scene = notifications.getNotificationsScene(
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {}
        );

        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        HBox profileCard = null;
        Button logoutButton = null;
        int logoutCount = 0;

        for (Object child : leftPanel.getChildren()) {
            if (child instanceof HBox hbox && hbox.getChildren().size() >= 3) {
                profileCard = hbox;
            }
            if (child instanceof Button button && "Logout".equals(button.getText())) {
                logoutButton = button;
                logoutCount++;
            }
        }

        assertNotSame(null, logoutButton);
        assertEquals(1, logoutCount);
        assertEquals(null, profileCard != null ? profileCard.getOnMouseClicked() : null);
    }

    @Test
    void playerAttendanceTab_keepsLightThemeAndHighlightsAttendance() {
        PlayerDashboard dashboard = new PlayerDashboard();
        Scene scene = dashboard.getDashboardScene(
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                () -> {},
                "Attendance",
                () -> {},
                () -> {}
        );

        BorderPane root = (BorderPane) scene.getRoot();
        VBox leftPanel = (VBox) root.getLeft();

        Button dashboardButton = null;
        Button attendanceButton = null;
        for (Object child : leftPanel.getChildren()) {
            if (child instanceof Button button) {
                String text = button.getText();
                if (text != null && text.contains("Dashboard")) {
                    dashboardButton = button;
                }
                if (text != null && text.contains("Attendance")) {
                    attendanceButton = button;
                }
            }
        }

        Label panelLabel = (Label) ((VBox) ((HBox) leftPanel.getChildren().get(0)).getChildren().get(1)).getChildren().get(1);

        assertEquals(true, dashboardButton != null && dashboardButton.getStyle().contains("-fx-background-color:transparent"));
        assertEquals(true, attendanceButton != null && attendanceButton.getStyle().contains("-fx-background-color:#252531"));
        assertEquals("Attendance", panelLabel.getText());
        assertEquals(true, root.getStyle().contains("-fx-background-color:#FAF8F5"));
    }
}
