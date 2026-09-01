package com.footballmanager.view;

import com.footballmanager.controller.AttendanceController;
import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class Attendance {
    private Button createSidebarButton(String icon, String text, boolean active, String hoverColor) {
        Button button = new Button(icon + "   " + text);
        button.setPrefWidth(265);
        button.setMinWidth(265);
        button.setPrefHeight(56);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setStyle(
                "-fx-background-color:" + (active ? "#252531" : "transparent") + ";" +
                "-fx-text-fill:" + (active ? "white" : "#34343D") + ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0 18 0 20;" +
                "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e -> {
            if (!active) {
                button.setStyle(
                        "-fx-background-color:" + hoverColor + ";" +
                        "-fx-text-fill:#252531;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:12;" +
                        "-fx-padding:0 18 0 20;" +
                        "-fx-cursor:hand;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            if (!active) {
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

    private VBox createStatCard(String icon, String title, String value, String iconBackground, String accentColor) {
        Label iconLabel = new Label(icon);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setPrefSize(58, 58);
        iconLabel.setStyle(
                "-fx-background-color:" + iconBackground + ";" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:" + accentColor + ";"
        );

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill:#50505A;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
                "-fx-font-size:29px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        VBox textBox = new VBox(3, titleLabel, valueLabel);
        textBox.setAlignment(Pos.CENTER_LEFT);

        HBox top = new HBox(15, iconLabel, textBox);
        top.setAlignment(Pos.CENTER_LEFT);

        Region line = new Region();
        line.setPrefHeight(3);
        line.setMaxWidth(Double.MAX_VALUE);
        line.setStyle(
                "-fx-background-color:" + accentColor + ";" +
                "-fx-background-radius:4;"
        );

        VBox card = new VBox(13, top, line);
        card.setPadding(new Insets(18, 18, 16, 18));
        card.setMinHeight(145);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:14;"
        );

        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private void styleSection(VBox box) {
        box.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;"
        );
    }

    private Scene scene;

    public Scene getAttendanceScene(Runnable callBackDashboard, Runnable callBackAttendance, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin) {
        return getAttendanceScene(callBackDashboard, callBackAttendance, callBackTournament, callBackPerformance, callBackLogin, () -> {}, () -> {});
    }

    public Scene getAttendanceScene(Runnable callBackDashboard, Runnable callBackAttendance, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin, Runnable callBackProfile) {
        return getAttendanceScene(callBackDashboard, callBackAttendance, callBackTournament, callBackPerformance, callBackLogin, callBackProfile, () -> {});
    }

    public Scene getAttendanceScene(Runnable callBackDashboard, Runnable callBackAttendance, Runnable callBackTournament, Runnable callBackPerformance, Runnable callBackLogin, Runnable callBackProfile, Runnable callBackNotifications) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#FAF8F5;");

        Label logoIcon = new Label("⚽");
        logoIcon.setAlignment(Pos.CENTER);
        logoIcon.setPrefSize(58, 58);
        logoIcon.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-background-radius:30;" +
                "-fx-font-size:25px;" +
                "-fx-text-fill:white;"
        );

        Label coachName = new Label("Coach");
        coachName.setStyle(
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label panelLabel = new Label("Coach Panel");
        panelLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#D97919;"
        );

        VBox brandText = new VBox(2, coachName, panelLabel);
        brandText.setAlignment(Pos.CENTER_LEFT);

        HBox brand = new HBox(12, logoIcon, brandText);
        brand.setAlignment(Pos.CENTER_LEFT);

        Button dashboardButton = createSidebarButton("▦", "Dashboard", false, "#EEE5DC");
        Button attendanceButton = createSidebarButton("✓", "Attendance", true, "#EEE5DC");
        Button tournamentButton = createSidebarButton("🏆", "Tournament", false, "#EEE5DC");
        Button performanceButton = createSidebarButton("📈", "Performance", false, "#EEE5DC");
        Button notificationsButton = createSidebarButton("♢", "Notifications", false, "#EEE5DC");
        Button profileButton = createSidebarButton("👤", "Profile", false, "#EEE5DC");
        Button clubRequestButton = createSidebarButton("✉", "Club Request", false, "#EEE5DC");
        Button logoutButton = createSidebarButton("🚪", "Logout", false, "#F1DDD4");

        dashboardButton.setOnAction(e -> callBackDashboard.run());
        attendanceButton.setOnAction(e -> callBackAttendance.run());
        tournamentButton.setOnAction(e -> callBackTournament.run());
        performanceButton.setOnAction(e -> callBackPerformance.run());
        notificationsButton.setOnAction(e -> callBackNotifications.run());
        profileButton.setOnAction(e -> callBackProfile.run());
        clubRequestButton.setOnAction(e -> Login.loginStage.setScene(new ClubRequest().getClubRequestScene(callBackDashboard)));
        logoutButton.setOnAction(e -> callBackLogin.run());

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        VBox leftPanel = new VBox(
                15,
                brand,
                new Region(),
                dashboardButton,
                attendanceButton,
                tournamentButton,
                performanceButton,
                notificationsButton,
                profileButton,
                clubRequestButton,
                sidebarSpacer,
                logoutButton
        );

        leftPanel.setPrefWidth(300);
        leftPanel.setMinWidth(300);
        leftPanel.setPadding(new Insets(32, 18, 22, 18));
        leftPanel.setStyle("-fx-background-color:#F3E9DF;");

        Coach coach = new CoachController().getCoachById(AuthController.getEmail());
        List<Playermodel> teamPlayers = coach == null
                ? java.util.Collections.emptyList()
                : new PlayerController().getPlayersByTeam(coach.getTeam());
        String teamName = coach == null || coach.getTeam() == null || coach.getTeam().trim().isEmpty()
                ? "Not Set" : coach.getTeam();

        Label pageTitle = new Label("Coach Attendance");
        pageTitle.setStyle(
                "-fx-font-size:31px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:#252531;"
        );

        Label subtitle = new Label("Track training presence and keep the team ready for every session.");
        subtitle.setStyle("-fx-font-size:14px;-fx-text-fill:#5F5C63;");

        Region titleUnderline = new Region();
        titleUnderline.setMinWidth(0);
        titleUnderline.setPrefHeight(4);
        titleUnderline.setMaxWidth(Double.MAX_VALUE);
        titleUnderline.setStyle("-fx-background-color:#E57B16;-fx-background-radius:3;");

        VBox titleBox = new VBox(8, pageTitle, titleUnderline, subtitle);
        titleBox.setFillWidth(true);

        HBox topHeader = new HBox(12, titleBox, new Region());
        HBox.setHgrow(titleBox, Priority.ALWAYS);
        topHeader.setAlignment(Pos.CENTER_LEFT);

        VBox summaryRow = new VBox(18);
        HBox stats = new HBox(18,
                createStatCard("👥", "Team", String.valueOf(teamPlayers.size()), "#E9F7EF", "#1F9D61"),
                createStatCard("✅", "Session", "Training", "#EAF3FF", "#2563EB"),
                createStatCard("📅", "Date", LocalDate.now().toString(), "#FFF1D9", "#D97919")
        );
        stats.setMaxWidth(Double.MAX_VALUE);
        summaryRow.getChildren().add(stats);

        Label sessionTitle = new Label("Session Details");
        sessionTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Label sessionInfo = new Label("Team: " + teamName + "    •    Date: " + LocalDate.now() + "    •    Type: Training Session");
        sessionInfo.setStyle("-fx-font-size:14px;-fx-text-fill:#4B5563;");

        VBox sessionBox = new VBox(10, sessionTitle, sessionInfo);
        sessionBox.setPadding(new Insets(18));
        sessionBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;" +
                "-fx-background-radius:15;"
        );

        Label tableTitle = new Label("Player Attendance");
        tableTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        GridPane table = new GridPane();
        table.setHgap(40);
        table.setVgap(15);
        table.setPadding(new Insets(18));
        table.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-background-radius:15;" +
                "-fx-border-radius:15;"
        );

        Label playerHeader = new Label("Player");
        Label presentHeader = new Label("Present");
        Label absentHeader = new Label("Absent");
        Label lateHeader = new Label("Late");

        playerHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");
        presentHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");
        absentHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");
        lateHeader.setStyle("-fx-font-weight:bold;-fx-text-fill:#252531;");

        table.add(playerHeader, 0, 0);
        table.add(presentHeader, 1, 0);
        table.add(absentHeader, 2, 0);
        table.add(lateHeader, 3, 0);

        List<RadioButton> presentButtons = new ArrayList<>();
        Map<String, ToggleGroup> attendanceGroups = new HashMap<>();
        for (int row = 0; row < teamPlayers.size(); row++) {
            Playermodel player = teamPlayers.get(row);
            table.add(new Label(player.getPlayer()), 0, row + 1);
            RadioButton present = new RadioButton("Present");
            RadioButton absent = new RadioButton("Absent");
            RadioButton late = new RadioButton("Late");
            ToggleGroup playerAttendance = new ToggleGroup();
            present.setToggleGroup(playerAttendance);
            absent.setToggleGroup(playerAttendance);
            late.setToggleGroup(playerAttendance);
            attendanceGroups.put(player.getPlayer(), playerAttendance);
            table.add(present, 1, row + 1);
            table.add(absent, 2, row + 1);
            table.add(late, 3, row + 1);
            presentButtons.add(present);
        }

        Label actionsTitle = new Label("Actions");
        actionsTitle.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#252531;");

        Button markAllPresentButton = new Button("Mark All Present");
        markAllPresentButton.setPrefWidth(180);
        markAllPresentButton.setPrefHeight(40);
        markAllPresentButton.setStyle(
                "-fx-background-color:#252531;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        Button saveAttendanceButton = new Button("Save Attendance");
        saveAttendanceButton.setPrefWidth(180);
        saveAttendanceButton.setPrefHeight(40);
        saveAttendanceButton.setStyle(
                "-fx-background-color:#D97919;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        HBox actionButtons = new HBox(12, markAllPresentButton, saveAttendanceButton);
        actionButtons.setAlignment(Pos.CENTER_LEFT);

        VBox actionsBox = new VBox(12, actionsTitle, actionButtons);
        actionsBox.setPadding(new Insets(18));
        actionsBox.setStyle(
                "-fx-background-color:white;" +
                "-fx-border-color:#E7E1DB;" +
                "-fx-border-radius:15;" +
                "-fx-background-radius:15;"
        );

        markAllPresentButton.setOnAction(e -> presentButtons.forEach(button -> button.setSelected(true)));

        VBox content = new VBox(18, topHeader, summaryRow, sessionBox, tableTitle, table, actionsBox);
        content.setAlignment(Pos.TOP_LEFT);
        content.setPadding(new Insets(25));
        content.setStyle("-fx-background-color:#F8FAFC;");

        saveAttendanceButton.setOnAction(e -> {
            AttendanceController attendanceController = new AttendanceController();
            String today = LocalDate.now().toString();
            int savedCount = 0;
            for (Playermodel player : teamPlayers) {
                ToggleGroup toggleGroup = attendanceGroups.get(player.getPlayer());
                if (toggleGroup == null || toggleGroup.getSelectedToggle() == null) {
                    continue;
                }
                Object selected = toggleGroup.getSelectedToggle();
                if (!(selected instanceof RadioButton selectedStatusButton)) {
                    continue;
                }
                String selectedStatus = selectedStatusButton.getText();
                if (selectedStatus == null || selectedStatus.trim().isEmpty()) {
                    continue;
                }
                if (attendanceController.savePlayerAttendance(player.getPlayer(), today, selectedStatus)) {
                    savedCount++;
                }
            }

            if (savedCount > 0) {
                Label success = new Label("Attendance saved for " + savedCount + " player(s).");
                success.setStyle("-fx-text-fill:#15803D; -fx-font-weight:bold;");
                VBox successBox = new VBox(success);
                successBox.setPadding(new Insets(10));
                content.getChildren().removeIf(node -> node instanceof VBox vbox && vbox.getChildren().size() == 1 && vbox.getChildren().get(0) instanceof Label label && "attendance-status".equals(label.getId()));
                success.setId("attendance-status");
                content.getChildren().add(successBox);
            }
        });

        root.setLeft(leftPanel);
        root.setCenter(content);

        Scene attendanceScene = new Scene(
                root,
                Login.loginStage.getWidth(),
                Login.loginStage.getHeight()
        );
        Login.loginStage.setMaximized(true);
        scene = attendanceScene;
        return scene;
    }
}