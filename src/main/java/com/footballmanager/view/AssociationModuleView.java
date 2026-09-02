package com.footballmanager.view;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.dao.ClubJoinRequestDAO;
import com.footballmanager.dao.CoachDAO;
import com.footballmanager.dao.MatchDAO;
import com.footballmanager.dao.PaymentDAO;
import com.footballmanager.dao.PlayerDAO;
import com.footballmanager.dao.TournamentDAO;
import com.footballmanager.model.Match;
import com.footballmanager.model.ClubJoinRequest;
import com.footballmanager.model.Payment;
import com.footballmanager.model.Playermodel;
import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.util.NavigationManager;
import com.footballmanager.view.components.AssociationSidebar;
import com.footballmanager.view.components.LoadingOverlay;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Functional Association-wide Players, Matches, and Reports screens. */
public class AssociationModuleView {
    public enum Module { PLAYERS, MATCHES, APPROVALS, REPORTS }

    private final PlayerDAO playerDAO = new PlayerDAO();
    private final MatchDAO matchDAO = new MatchDAO();
    private final ClubJoinRequestDAO joinRequestDAO = new ClubJoinRequestDAO();
    private final LoadingOverlay loader = new LoadingOverlay("Loading data…");

    public Scene getScene(Module module) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("association-root");
        root.setLeft(AssociationSidebar.create(route(module)));

        StackPane center = new StackPane();
        root.setCenter(center);
        Scene scene = new Scene(root, 1440, 850);
        NavigationManager.getInstance().applyGlobalStyles(scene);

        switch (module) {
            case PLAYERS -> buildPlayers(center);
            case MATCHES -> buildMatches(center);
            case APPROVALS -> buildApprovals(center);
            case REPORTS -> buildReports(center);
        }
        return scene;
    }

    private void buildPlayers(StackPane center) {
        TableView<Playermodel> table = new TableView<>();
        table.getStyleClass().add("modern-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                column("PLAYER", "player"),
                column("EMAIL", "email"),
                column("CLUB", "clubName"),
                column("TEAM", "team"),
                column("REGISTRATION", "requestStatus"),
                column("STATUS", "status"));

        TextField search = searchField("Search player, email, club, or team");
        javafx.collections.ObservableList<Playermodel> players = FXCollections.observableArrayList();
        FilteredList<Playermodel> filtered = new FilteredList<>(players, item -> true);
        table.setItems(filtered);
        search.textProperty().addListener((obs, old, value) -> filtered.setPredicate(player ->
                value == null || value.isBlank() || searchable(player).contains(value.toLowerCase(Locale.ROOT))));

        Button approve = action("Approve", true);
        Button reject = action("Reject", false);
        Button refresh = action("Refresh", false);
        approve.setOnAction(event -> updatePlayer(table.getSelectionModel().getSelectedItem(), "Approved", "Active", players));
        reject.setOnAction(event -> updatePlayer(table.getSelectionModel().getSelectedItem(), "Rejected", "Inactive", players));
        refresh.setOnAction(event -> loadPlayers(players));

        VBox content = page("Player Registration Approval",
                "Review association-wide player registrations and club assignments",
                new HBox(10, search, refresh),
                table,
                new HBox(10, approve, reject));
        center.getChildren().addAll(content, loader);
        loadPlayers(players);
    }

    private void buildMatches(StackPane center) {
        TableView<Match> table = new TableView<>();
        table.getStyleClass().add("modern-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                column("MATCH", "matchTitle"),
                column("TOURNAMENT", "tournamentName"),
                column("VENUE", "venueName"),
                column("DATE / TIME", "matchDate"),
                column("FORMAT", "format"),
                column("STATUS", "status"),
                column("RESULT", "resultSummary"));

        TextField search = searchField("Search match, tournament, venue, or status");
        javafx.collections.ObservableList<Match> matches = FXCollections.observableArrayList();
        FilteredList<Match> filtered = new FilteredList<>(matches, item -> true);
        table.setItems(filtered);
        search.textProperty().addListener((obs, old, value) -> filtered.setPredicate(match ->
                value == null || value.isBlank() || searchable(match).contains(value.toLowerCase(Locale.ROOT))));
        Button refresh = action("Refresh", false);
        refresh.setOnAction(event -> loadMatches(matches));

        VBox content = page("Match Management",
                "Monitor fixtures, venues, match status, and recorded results",
                new HBox(10, search, refresh),
                table);
        center.getChildren().addAll(content, loader);
        loadMatches(matches);
    }

    private void buildApprovals(StackPane center) {
        TableView<Playermodel> table = new TableView<>();
        table.getStyleClass().add("modern-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                column("REQUESTER", "player"),
                column("EMAIL", "email"),
                column("CLUB", "clubName"),
                column("TEAM", "team"),
                column("REQUEST", "requestStatus"),
                column("STATUS", "status"));
        javafx.collections.ObservableList<Playermodel> requests = FXCollections.observableArrayList();
        FilteredList<Playermodel> filtered = new FilteredList<>(requests,
                player -> player.getRequestStatus() == null
                        || player.getRequestStatus().isBlank()
                        || "Pending".equalsIgnoreCase(player.getRequestStatus()));
        table.setItems(filtered);
        TableView<ClubJoinRequest> joinTable = new TableView<>();
        joinTable.getStyleClass().add("modern-table");
        joinTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        joinTable.setPlaceholder(new Label("No Player/Coach club requests."));
        joinTable.getColumns().addAll(
                column("NAME", "requesterName"), column("ROLE", "requesterRole"),
                column("CLUB", "clubName"), column("STATUS", "status"), column("CREATED", "createdAt"));
        javafx.collections.ObservableList<ClubJoinRequest> joinRequests = FXCollections.observableArrayList();
        joinTable.setItems(joinRequests);
        Button approve = action("Approve", true);
        Button reject = action("Reject", false);
        Button refresh = action("Refresh", false);
        approve.setOnAction(event -> updatePlayer(table.getSelectionModel().getSelectedItem(), "Approved", "Active", requests));
        reject.setOnAction(event -> updatePlayer(table.getSelectionModel().getSelectedItem(), "Rejected", "Inactive", requests));
        refresh.setOnAction(event -> loadPlayers(requests));
        VBox content = page("Approvals",
                "Review association registrations and monitor Player/Coach club decisions",
                new Label("Association Player Registrations"), refresh, table, new HBox(10, approve, reject),
                new Label("Club Join Request Decisions"), joinTable);
        center.getChildren().addAll(content, loader);
        loadPlayers(requests);
        CompletableFuture.supplyAsync(joinRequestDAO::findAll).whenComplete((items, error) -> Platform.runLater(() -> {
            if (error == null) joinRequests.setAll(items);
        }));
    }

    private void buildReports(StackPane center) {
        VBox reportBody = new VBox(16);
        Button refresh = action("Refresh report", true);
        VBox content = page("Association Reports",
                "Live summary generated from Firestore clubs, players, coaches, tournaments, matches, and payments",
                refresh,
                reportBody);
        center.getChildren().addAll(content, loader);
        Runnable load = () -> {
            setLoading(true);
            CompletableFuture.supplyAsync(() -> {
                int clubs = new ClubDAO().findAll().size();
                int players = playerDAO.getPlayers().size();
                int coaches = new CoachDAO().findAll().size();
                int tournaments = new TournamentDAO().findAll().size();
                List<Match> matches = matchDAO.findAll();
                BigDecimal revenue = new PaymentDAO().findAll().stream()
                        .filter(payment -> "PAID".equalsIgnoreCase(payment.getStatus()))
                        .map(Payment::getAmount).filter(value -> value != null)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                return new Object[] { clubs, players, coaches, tournaments, matches.size(), revenue };
            }).whenComplete((data, error) -> Platform.runLater(() -> {
                setLoading(false);
                if (error != null) { showError("Reports could not be loaded."); return; }
                reportBody.getChildren().setAll(
                        reportRow("Registered clubs", data[0]),
                        reportRow("Registered players", data[1]),
                        reportRow("Registered coaches", data[2]),
                        reportRow("Tournaments", data[3]),
                        reportRow("Matches", data[4]),
                        reportRow("Collected revenue",
                                NumberFormat.getCurrencyInstance(new Locale("en", "IN")).format(data[5])));
            }));
        };
        refresh.setOnAction(event -> load.run());
        load.run();
    }

    private void loadPlayers(javafx.collections.ObservableList<Playermodel> items) {
        setLoading(true);
        CompletableFuture.supplyAsync(playerDAO::getPlayers).whenComplete((loaded, error) -> Platform.runLater(() -> {
            setLoading(false);
            if (error != null) showError("Players could not be loaded.");
            else items.setAll(loaded);
        }));
    }

    private void updatePlayer(Playermodel player, String requestStatus, String status,
            javafx.collections.ObservableList<Playermodel> items) {
        if (player == null) { showError("Select a player first."); return; }
        String id = firstNonBlank(player.getFirebaseUid(), player.getEmail(), player.getPlayer());
        setLoading(true);
        CompletableFuture.supplyAsync(() -> playerDAO.updateRequestStatus(id, requestStatus, status))
                .whenComplete((saved, error) -> Platform.runLater(() -> {
                    setLoading(false);
                    if (error != null || !Boolean.TRUE.equals(saved)) showError("Player status could not be updated.");
                    else loadPlayers(items);
                }));
    }

    private void loadMatches(javafx.collections.ObservableList<Match> matches) {
        setLoading(true);
        CompletableFuture.supplyAsync(matchDAO::findAll).whenComplete((items, error) -> Platform.runLater(() -> {
            setLoading(false);
            if (error != null) showError("Matches could not be loaded.");
            else matches.setAll(items);
        }));
    }

    private VBox page(String title, String subtitle, javafx.scene.Node... nodes) {
        Label heading = new Label(title); heading.getStyleClass().add("page-title");
        Label subheading = new Label(subtitle); subheading.getStyleClass().add("page-subtitle");
        VBox content = new VBox(20, new VBox(4, heading, subheading));
        content.getChildren().addAll(nodes);
        content.getStyleClass().add("dashboard-content");
        VBox.setVgrow(nodes[nodes.length - 1], Priority.ALWAYS);
        return content;
    }

    private HBox reportRow(String label, Object value) {
        Label name = new Label(label); name.getStyleClass().add("section-title");
        Label number = new Label(String.valueOf(value)); number.getStyleClass().add("stat-value");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox row = new HBox(15, name, spacer, number);
        row.setAlignment(Pos.CENTER_LEFT); row.getStyleClass().add("section-card");
        return row;
    }

    private <T> TableColumn<T, Object> column(String title, String property) {
        TableColumn<T, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }

    private TextField searchField(String prompt) {
        TextField field = new TextField(); field.setPromptText(prompt); field.getStyleClass().add("search-field");
        return field;
    }
    private Button action(String text, boolean primary) {
        Button button = new Button(text); button.getStyleClass().add(primary ? "primary-button" : "secondary-button");
        return button;
    }
    private String searchable(Playermodel p) {
        return (safe(p.getPlayer()) + " " + safe(p.getEmail()) + " " + safe(p.getClubName()) + " " + safe(p.getTeam())).toLowerCase(Locale.ROOT);
    }
    private String searchable(Match m) {
        return (safe(m.getMatchTitle()) + " " + safe(m.getTournamentName()) + " " + safe(m.getVenueName()) + " " + safe(m.getStatus())).toLowerCase(Locale.ROOT);
    }
    private String safe(String value) { return value == null ? "" : value; }
    private String firstNonBlank(String... values) {
        for (String value : values) if (value != null && !value.isBlank()) return value;
        return "";
    }
    private String route(Module module) {
        return switch (module) {
            case PLAYERS -> AssociationRoutes.PLAYERS;
            case MATCHES -> AssociationRoutes.MATCHES;
            case APPROVALS -> AssociationRoutes.APPROVALS;
            case REPORTS -> AssociationRoutes.REPORTS;
        };
    }
    private void setLoading(boolean value) { loader.setVisible(value); loader.setManaged(value); }
    private void showError(String text) { new Alert(Alert.AlertType.ERROR, text, ButtonType.OK).showAndWait(); }
}
