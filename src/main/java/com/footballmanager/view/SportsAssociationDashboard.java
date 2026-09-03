package com.footballmanager.view;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

import com.footballmanager.controller.association.AssociationDashboardController;
import com.footballmanager.model.AssociationDashboardSnapshot;
import com.footballmanager.model.Club;
import com.footballmanager.util.NavigationManager;
import com.footballmanager.util.SessionManager;
import com.footballmanager.view.components.LoadingOverlay;
import com.footballmanager.view.components.AssociationSidebar;
import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.view.components.StatCard;
import com.footballmanager.view.components.StatusBadge;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/** Professional Association Admin dashboard backed by Firestore dashboard data. */
public class SportsAssociationDashboard {

    private final AssociationDashboardController controller = new AssociationDashboardController();
    private final ObservableList<Club> visibleClubs = FXCollections.observableArrayList();

    private final StatCard totalClubsCard = new StatCard("C", "TOTAL CLUBS", "accent-orange");
    private final StatCard totalPlayersCard = new StatCard("P", "REGISTERED PLAYERS", "accent-blue");
    private final StatCard totalCoachesCard = new StatCard("C", "TOTAL COACHES", "accent-green");
    private final StatCard activeTournamentsCard = new StatCard("T", "ACTIVE TOURNAMENTS", "accent-purple");
    private final StatCard upcomingMatchesCard = new StatCard("U", "UPCOMING MATCHES", "accent-blue");
    private final StatCard completedMatchesCard = new StatCard("M", "COMPLETED MATCHES", "accent-green");
    private final StatCard pendingApprovalsCard = new StatCard("!", "PENDING APPROVALS", "accent-red");
    private final StatCard revenueCard = new StatCard("₹", "ASSOCIATION REVENUE", "accent-orange");

    private final BarChart<String, Number> playersPerClubChart = barChart("Players per club", "Club", "Players");
    private final BarChart<String, Number> tournamentParticipationChart = barChart("Tournament participation", "Tournament", "Teams");
    private final LineChart<String, Number> registrationsChart = lineChart("Monthly registrations", "Month", "Players");
    private final LineChart<String, Number> clubGrowthChart = lineChart("Club growth", "Month", "Clubs");
    private final AreaChart<String, Number> revenueChart = areaChart("Revenue overview", "Month", "Revenue");

    private final Label errorBanner = new Label();
    private final LoadingOverlay loadingOverlay = new LoadingOverlay("Loading association data…");
    private boolean dashboardLoading;

    public Scene getDashboardScene(
            Runnable callBackLogin,
            Runnable callBackClubs,
            Runnable callBackTournaments,
            Runnable callBackNotifications) {

        var sidebar = AssociationSidebar.create(AssociationRoutes.DASHBOARD);

        BorderPane shell = new BorderPane();
        shell.getStyleClass().add("association-root");
        shell.setLeft(sidebar);

        TableView<Club> clubTable = createClubTable();
        TextField search = new TextField();
        search.setPromptText("Search clubs, locations, or administrators");
        search.getStyleClass().add("search-field");
        FilteredList<Club> filteredClubs = new FilteredList<>(visibleClubs, club -> true);
        clubTable.setItems(filteredClubs);
        search.textProperty().addListener((observable, oldValue, value) ->
                filteredClubs.setPredicate(club -> matchesSearch(club, value)));

        Button refreshButton = new Button("Refresh");
        refreshButton.getStyleClass().add("secondary-button");
        refreshButton.setOnAction(event -> loadDashboard());

        Button manageClubs = new Button("Manage clubs");
        manageClubs.getStyleClass().add("primary-button");
        manageClubs.setOnAction(event -> callBackClubs.run());

        HBox tableActions = new HBox(10, search, refreshButton, manageClubs);
        tableActions.setAlignment(Pos.CENTER_RIGHT);
        Region tableSpacer = new Region();
        HBox.setHgrow(tableSpacer, Priority.ALWAYS);
        HBox tableHeader = new HBox(15,
                sectionHeading("Recent club requests", "Latest affiliation and registration activity"),
                tableSpacer,
                tableActions);
        tableHeader.setAlignment(Pos.CENTER_LEFT);

        VBox tableSection = new VBox(16, tableHeader, clubTable);
        tableSection.getStyleClass().add("section-card");

        Button openClubs = actionButton("Review club approvals", callBackClubs, true);
        Button openTournaments = actionButton("Manage tournaments", callBackTournaments, false);
        Button openNotifications = actionButton("Publish association notice", callBackNotifications, false);
        HBox quickActions = new HBox(12, openClubs, openTournaments, openNotifications);
        HBox.setHgrow(openClubs, Priority.ALWAYS);
        HBox.setHgrow(openTournaments, Priority.ALWAYS);
        HBox.setHgrow(openNotifications, Priority.ALWAYS);
        VBox quickSection = new VBox(16,
                sectionHeading("Quick actions", "Open frequently used Association workflows"),
                quickActions);
        quickSection.getStyleClass().add("section-card");

        TilePane stats = new TilePane(16, 16,
                totalClubsCard,
                totalPlayersCard,
                totalCoachesCard,
                activeTournamentsCard,
                upcomingMatchesCard,
                completedMatchesCard,
                pendingApprovalsCard,
                revenueCard);
        stats.setPrefColumns(4);
        stats.setTileAlignment(Pos.TOP_LEFT);

        TilePane charts = new TilePane(18, 18,
                chartCard(playersPerClubChart),
                chartCard(tournamentParticipationChart),
                chartCard(registrationsChart),
                chartCard(clubGrowthChart),
                chartCard(revenueChart));
        charts.setPrefColumns(2);
        charts.setTileAlignment(Pos.TOP_LEFT);

        errorBanner.getStyleClass().add("error-banner");
        errorBanner.setVisible(false);
        errorBanner.setManaged(false);

        VBox content = new VBox(24,
                errorBanner,
                stats,
                charts,
                tableSection,
                quickSection);
        content.getStyleClass().add("dashboard-content");
        content.setFillWidth(true);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        StackPane center = new StackPane(scrollPane, loadingOverlay);
        shell.setCenter(center);

        Scene scene = new Scene(shell, 1440, 850);
        NavigationManager.getInstance().applyGlobalStyles(scene);
        loadDashboard();
        Timeline liveRefresh = new Timeline(new KeyFrame(Duration.seconds(15), event -> loadDashboard(false)));
        liveRefresh.setCycleCount(Animation.INDEFINITE);
        scene.windowProperty().addListener((observable, oldWindow, newWindow) -> {
            if (newWindow instanceof Stage stage) {
                liveRefresh.play();
                stage.sceneProperty().addListener((property, oldScene, newScene) -> {
                    if (oldScene == scene && newScene != scene) liveRefresh.stop();
                });
            }
        });
        return scene;
    }

    private HBox createHeader(Runnable callBackNotifications) {
        Label title = new Label("Association Dashboard");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Clubs, participants, competitions, approvals, and revenue at a glance");
        subtitle.getStyleClass().add("page-subtitle");
        VBox heading = new VBox(5, title, subtitle);

        SessionManager.Session session = SessionManager.getInstance().getCurrentSession().orElse(null);
        String name = session == null ? "Association Admin" : session.name();
        String role = session == null ? "Association Admin" : session.role().getDisplayName();
        Label avatar = new Label(initials(name));
        avatar.getStyleClass().add("avatar");
        Label nameLabel = new Label(name);
        nameLabel.getStyleClass().add("profile-name");
        Label roleLabel = new Label(role);
        roleLabel.getStyleClass().add("profile-role");
        VBox profileText = new VBox(2, nameLabel, roleLabel);
        HBox profile = new HBox(9, avatar, profileText);
        profile.setAlignment(Pos.CENTER_LEFT);
        profile.getStyleClass().add("profile-chip");

        Label date = new Label(LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy")));
        date.getStyleClass().add("muted-text");
        Button notification = new Button("Notifications");
        notification.getStyleClass().add("secondary-button");
        notification.setOnAction(event -> callBackNotifications.run());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox header = new HBox(14, heading, spacer, date, notification, profile);
        header.setAlignment(Pos.CENTER_LEFT);
        return header;
    }

    private TableView<Club> createClubTable() {
        TableView<Club> table = new TableView<>();
        table.getStyleClass().add("modern-table");
        table.setPrefHeight(330);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No club requests match the current filter."));

        TableColumn<Club, String> club = column("CLUB", "clubName");
        TableColumn<Club, String> location = column("LOCATION", "location");
        TableColumn<Club, String> admin = column("ADMIN", "admin");
        TableColumn<Club, String> email = column("CONTACT", "email");
        TableColumn<Club, String> status = column("STATUS", "status");
        status.setCellFactory(ignored -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(null);
                setGraphic(empty ? null : new StatusBadge(item));
            }
        });

        table.getColumns().addAll(club, location, admin, email, status);
        return table;
    }

    private TableColumn<Club, String> column(String title, String property) {
        TableColumn<Club, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }

    private VBox sectionHeading(String title, String subtitle) {
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("section-title");
        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.getStyleClass().add("muted-text");
        return new VBox(3, titleLabel, subtitleLabel);
    }

    private Button actionButton(String text, Runnable action, boolean primary) {
        Button button = new Button(text);
        button.getStyleClass().add(primary ? "primary-button" : "secondary-button");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(event -> action.run());
        return button;
    }

    private VBox chartCard(Node chart) {
        VBox card = new VBox(chart);
        card.getStyleClass().add("chart-card");
        card.setMinSize(410, 300);
        card.setPrefSize(520, 320);
        VBox.setVgrow(chart, Priority.ALWAYS);
        return card;
    }

    private void loadDashboard() {
        loadDashboard(true);
    }

    private void loadDashboard(boolean showLoader) {
        if (dashboardLoading) return;
        dashboardLoading = true;
        if (showLoader) setLoading(true);
        controller.loadDashboard().whenComplete((snapshot, error) -> Platform.runLater(() -> {
            dashboardLoading = false;
            if (showLoader) setLoading(false);
            if (error != null) {
                errorBanner.setText("Dashboard data could not be loaded. Check Firebase connectivity and try again.");
                errorBanner.setVisible(true);
                errorBanner.setManaged(true);
                return;
            }
            errorBanner.setVisible(false);
            errorBanner.setManaged(false);
            render(snapshot);
        }));
    }

    private void render(AssociationDashboardSnapshot snapshot) {
        totalClubsCard.setValue(String.valueOf(snapshot.totalClubs()));
        totalPlayersCard.setValue(String.valueOf(snapshot.totalPlayers()));
        totalCoachesCard.setValue(String.valueOf(snapshot.totalCoaches()));
        activeTournamentsCard.setValue(String.valueOf(snapshot.activeTournaments()));
        upcomingMatchesCard.setValue(String.valueOf(snapshot.upcomingMatches()));
        completedMatchesCard.setValue(String.valueOf(snapshot.completedMatches()));
        pendingApprovalsCard.setValue(String.valueOf(snapshot.pendingApprovals()));
        NumberFormat currency = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        revenueCard.setValue(currency.format(snapshot.totalRevenue()));
        visibleClubs.setAll(snapshot.recentClubRequests());

        updateSeries(playersPerClubChart, "Players", snapshot.playersPerClub());
        updateSeries(tournamentParticipationChart, "Teams", snapshot.tournamentParticipation());
        updateSeries(registrationsChart, "Registrations", snapshot.monthlyRegistrations());
        updateSeries(clubGrowthChart, "Clubs", snapshot.clubGrowth());
        updateRevenueSeries(snapshot.revenueOverview());
    }

    private void setLoading(boolean loading) {
        loadingOverlay.setVisible(loading);
        loadingOverlay.setManaged(loading);
    }

    private void updateSeries(XYChart<String, Number> chart, String name, Map<String, Integer> values) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(name);
        values.forEach((label, value) -> series.getData().add(new XYChart.Data<>(label, value)));
        chart.getData().setAll(series);
    }

    private void updateRevenueSeries(Map<String, java.math.BigDecimal> values) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Revenue");
        values.forEach((label, value) -> series.getData().add(new XYChart.Data<>(label, value)));
        revenueChart.getData().setAll(series);
    }

    private boolean matchesSearch(Club club, String searchText) {
        if (searchText == null || searchText.isBlank()) {
            return true;
        }
        String query = searchText.trim().toLowerCase(Locale.ROOT);
        return contains(club.getClubName(), query)
                || contains(club.getLocation(), query)
                || contains(club.getAdmin(), query)
                || contains(club.getEmail(), query)
                || contains(club.getStatus(), query);
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }

    private String initials(String name) {
        String[] parts = name.trim().split("\\s+");
        String first = parts.length > 0 && !parts[0].isBlank() ? parts[0].substring(0, 1) : "A";
        String second = parts.length > 1 && !parts[1].isBlank() ? parts[1].substring(0, 1) : "";
        return (first + second).toUpperCase(Locale.ROOT);
    }

    private static BarChart<String, Number> barChart(String title, String xLabel, String yLabel) {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel(xLabel);
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yLabel);
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        configureChart(chart, title);
        return chart;
    }

    private static LineChart<String, Number> lineChart(String title, String xLabel, String yLabel) {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel(xLabel);
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yLabel);
        LineChart<String, Number> chart = new LineChart<>(xAxis, yAxis);
        configureChart(chart, title);
        return chart;
    }

    private static AreaChart<String, Number> areaChart(String title, String xLabel, String yLabel) {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel(xLabel);
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yLabel);
        AreaChart<String, Number> chart = new AreaChart<>(xAxis, yAxis);
        configureChart(chart, title);
        return chart;
    }

    private static void configureChart(XYChart<String, Number> chart, String title) {
        chart.setTitle(title);
        chart.setAnimated(false);
        chart.setLegendVisible(false);
        chart.setMinHeight(250);
    }
}
