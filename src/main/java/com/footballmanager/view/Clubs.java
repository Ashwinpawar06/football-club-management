package com.footballmanager.view;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Optional;

import com.footballmanager.model.Club;
import com.footballmanager.service.ClubService;
import com.footballmanager.util.NavigationManager;
import com.footballmanager.view.components.LoadingOverlay;
import com.footballmanager.view.components.AssociationSidebar;
import com.footballmanager.view.components.StatusBadge;
import com.footballmanager.util.AssociationRoutes;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Association club management with Firestore persistence and affiliation controls. */
public class Clubs {

    private final ClubService clubService = new ClubService();
    private final ObservableList<Club> clubs = FXCollections.observableArrayList();
    private final LoadingOverlay loader = new LoadingOverlay("Loading clubs…");
    private final Label totalValue = new Label("0");
    private final Label activeValue = new Label("0");
    private final Label pendingValue = new Label("0");
    private final Label suspendedValue = new Label("0");

    public Scene getClubsScene(
            Runnable callBackDashboard,
            Runnable callBackTournaments,
            Runnable callBackNotifications,
            Runnable callBackLogin) {

        var sidebar = AssociationSidebar.create(AssociationRoutes.CLUBS);

        Label title = new Label("Club Management");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Manage affiliation, contacts, grounds, administrators, and operating status");
        subtitle.getStyleClass().add("page-subtitle");

        Button addButton = new Button("Add club");
        addButton.getStyleClass().add("primary-button");
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);
        HBox header = new HBox(16, new VBox(4, title, subtitle), headerSpacer, addButton);
        header.setAlignment(Pos.CENTER_LEFT);

        HBox stats = new HBox(14,
                metric("Total clubs", totalValue),
                metric("Active", activeValue),
                metric("Pending", pendingValue),
                metric("Suspended", suspendedValue));
        stats.getChildren().forEach(node -> HBox.setHgrow(node, Priority.ALWAYS));

        TextField search = new TextField();
        search.setPromptText("Search club, city, admin, email, or ground");
        search.getStyleClass().add("search-field");
        ComboBox<String> statusFilter = new ComboBox<>(FXCollections.observableArrayList(
                "All statuses", "Active", "Approved", "Pending", "Affiliated", "Suspended", "Inactive", "Rejected"));
        statusFilter.setValue("All statuses");
        statusFilter.setPrefHeight(42);

        TableView<Club> table = createTable();
        FilteredList<Club> filtered = new FilteredList<>(clubs, club -> true);
        table.setItems(filtered);
        Runnable applyFilter = () -> filtered.setPredicate(club ->
                matchesSearch(club, search.getText()) && matchesStatus(club, statusFilter.getValue()));
        search.textProperty().addListener((observable, oldValue, value) -> applyFilter.run());
        statusFilter.valueProperty().addListener((observable, oldValue, value) -> applyFilter.run());

        Button edit = button("Edit", false);
        Button details = button("View details", false);
        Button approve = button("Approve request", true);
        Button reject = button("Reject request", false);
        Button activate = button("Activate", false);
        Button deactivate = button("Deactivate", false);
        Button suspend = button("Suspend", false);
        Button renew = button("Renew affiliation", false);
        HBox actions = new HBox(9, edit, details, approve, reject, activate, deactivate, suspend, renew);
        actions.setAlignment(Pos.CENTER_LEFT);

        Region filterSpacer = new Region();
        HBox.setHgrow(filterSpacer, Priority.ALWAYS);
        HBox filters = new HBox(10, search, statusFilter, filterSpacer);
        filters.setAlignment(Pos.CENTER_LEFT);

        VBox tableCard = new VBox(15, filters, table, actions);
        tableCard.getStyleClass().add("section-card");

        VBox content = new VBox(22, header, stats, tableCard);
        content.getStyleClass().add("dashboard-content");
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        StackPane center = new StackPane(scroll, loader);

        BorderPane root = new BorderPane(center);
        root.setLeft(sidebar);
        root.getStyleClass().add("association-root");
        Scene scene = new Scene(root, 1440, 850);
        NavigationManager.getInstance().applyGlobalStyles(scene);

        addButton.setOnAction(event -> showClubForm(null).ifPresent(club -> save(club, null)));
        edit.setOnAction(event -> {
            Club selected = requireSelection(table);
            if (selected != null) {
                String originalName = selected.getClubName();
                showClubForm(selected).ifPresent(club -> save(club, originalName));
            }
        });
        details.setOnAction(event -> showDetails(requireSelection(table)));
        approve.setOnAction(event -> updateStatus(requireSelection(table), "Approved"));
        reject.setOnAction(event -> updateStatus(requireSelection(table), "Rejected"));
        activate.setOnAction(event -> updateStatus(requireSelection(table), "Active"));
        deactivate.setOnAction(event -> updateStatus(requireSelection(table), "Inactive"));
        suspend.setOnAction(event -> updateStatus(requireSelection(table), "Suspended"));
        renew.setOnAction(event -> renew(requireSelection(table)));

        loadClubs();
        return scene;
    }

    private TableView<Club> createTable() {
        TableView<Club> table = new TableView<>();
        table.getStyleClass().add("modern-table");
        table.setPrefHeight(470);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No clubs match the selected filters."));
        table.getColumns().addAll(
                column("CLUB", "clubName"),
                column("CITY", "city"),
                column("ADMIN", "admin"),
                column("CONTACT", "email"),
                column("GROUND", "groundName"),
                column("RENEWAL", "renewalDate"));
        TableColumn<Club, String> status = column("STATUS", "affiliationStatus");
        status.setCellFactory(ignored -> new TableCell<>() {
            @Override protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(null);
                setGraphic(empty ? null : new StatusBadge(item));
            }
        });
        table.getColumns().add(status);
        return table;
    }

    private TableColumn<Club, String> column(String title, String property) {
        TableColumn<Club, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }

    private VBox metric(String title, Label value) {
        Label heading = new Label(title.toUpperCase(Locale.ROOT));
        heading.getStyleClass().add("stat-title");
        value.getStyleClass().add("stat-value");
        VBox card = new VBox(5, heading, value);
        card.getStyleClass().add("stat-card");
        card.setMaxWidth(Double.MAX_VALUE);
        return card;
    }

    private Button button(String text, boolean primary) {
        Button button = new Button(text);
        button.getStyleClass().add(primary ? "primary-button" : "secondary-button");
        return button;
    }

    private Optional<Club> showClubForm(Club source) {
        Club club = source == null ? new Club() : source;
        Dialog<Club> dialog = new Dialog<>();
        dialog.setTitle(source == null ? "Add club" : "Edit club");
        ButtonType saveType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveType, ButtonType.CANCEL);

        TextField name = field(club.getClubName());
        TextField city = field(club.getCity());
        TextField location = field(club.getLocation());
        TextField admin = field(club.getAdmin());
        TextField adminId = field(club.getAdminUserId());
        TextField email = field(club.getEmail());
        TextField phone = field(club.getPhone());
        TextField ground = field(club.getGroundName());
        TextField address = field(club.getGroundAddress());
        TextField capacity = field(club.getGroundCapacity() == 0 ? "" : String.valueOf(club.getGroundCapacity()));
        ComboBox<String> status = new ComboBox<>(FXCollections.observableArrayList(
                "Pending", "Approved", "Active", "Affiliated", "Inactive", "Suspended", "Rejected"));
        status.setValue(club.getAffiliationStatus() == null ? "Pending" : club.getAffiliationStatus());
        DatePicker renewal = new DatePicker(parseDate(club.getRenewalDate()));
        TextArea description = new TextArea(club.getDescription());
        description.setPrefRowCount(2);

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);
        form.setPadding(new Insets(15));
        Object[][] rows = {
                {"Club name", name}, {"City", city}, {"Location", location}, {"Administrator", admin},
                {"Admin user ID", adminId}, {"Email", email}, {"Phone", phone}, {"Ground", ground},
                {"Ground address", address}, {"Capacity", capacity}, {"Affiliation", status},
                {"Renewal date", renewal}, {"Description", description}
        };
        for (int i = 0; i < rows.length; i++) {
            form.add(new Label((String) rows[i][0]), 0, i);
            form.add((javafx.scene.Node) rows[i][1], 1, i);
        }
        dialog.getDialogPane().setContent(form);
        dialog.getDialogPane().setPrefWidth(570);
        dialog.setResultConverter(type -> {
            if (type != saveType) return null;
            club.setClubName(name.getText().trim());
            club.setCity(city.getText().trim());
            club.setLocation(location.getText().trim());
            club.setAdmin(admin.getText().trim());
            club.setAdminUserId(adminId.getText().trim());
            club.setEmail(email.getText().trim());
            club.setPhone(phone.getText().trim());
            club.setGroundName(ground.getText().trim());
            club.setGroundAddress(address.getText().trim());
            club.setGroundCapacity(parseCapacity(capacity.getText()));
            club.setAffiliationStatus(status.getValue());
            club.setStatus(status.getValue());
            club.setRenewalDate(renewal.getValue() == null ? "" : renewal.getValue().toString());
            club.setDescription(description.getText().trim());
            return club;
        });
        return dialog.showAndWait();
    }

    private void loadClubs() {
        setLoading(true);
        clubService.getClubs().whenComplete((result, error) -> Platform.runLater(() -> {
            setLoading(false);
            if (error != null) {
                showError(message(error));
                return;
            }
            clubs.setAll(result);
            updateStats();
        }));
    }

    private void save(Club club, String originalName) {
        setLoading(true);
        clubService.saveClub(club, originalName).whenComplete((saved, error) -> Platform.runLater(() -> {
            setLoading(false);
            if (error != null || !Boolean.TRUE.equals(saved)) showError(message(error));
            else loadClubs();
        }));
    }

    private void updateStatus(Club club, String status) {
        if (club == null) return;
        setLoading(true);
        clubService.updateStatus(club, status).whenComplete((saved, error) -> Platform.runLater(() -> {
            setLoading(false);
            if (error != null || !Boolean.TRUE.equals(saved)) showError(message(error));
            else loadClubs();
        }));
    }

    private void renew(Club club) {
        if (club == null) return;
        DatePicker date = new DatePicker(LocalDate.now().plusYears(1));
        Dialog<LocalDate> dialog = new Dialog<>();
        dialog.setTitle("Renew club affiliation");
        ButtonType renewType = new ButtonType("Renew", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(renewType, ButtonType.CANCEL);
        dialog.getDialogPane().setContent(new VBox(8, new Label("New renewal date"), date));
        dialog.setResultConverter(type -> type == renewType ? date.getValue() : null);
        dialog.showAndWait().ifPresent(value -> clubService.renew(club, value)
                .whenComplete((saved, error) -> Platform.runLater(() -> {
                    if (error != null || !Boolean.TRUE.equals(saved)) showError(message(error));
                    else loadClubs();
                })));
    }

    private void showDetails(Club club) {
        if (club == null) return;
        String details = "Club: " + safe(club.getClubName())
                + "\nAffiliation: " + safe(club.getAffiliationStatus())
                + "\nRenewal: " + safe(club.getRenewalDate())
                + "\nAdministrator: " + safe(club.getAdmin())
                + "\nEmail: " + safe(club.getEmail())
                + "\nPhone: " + safe(club.getPhone())
                + "\nGround: " + safe(club.getGroundName())
                + "\nAddress: " + safe(club.getGroundAddress())
                + "\nCapacity: " + club.getGroundCapacity();
        new Alert(Alert.AlertType.INFORMATION, details, ButtonType.OK).showAndWait();
    }

    private Club requireSelection(TableView<Club> table) {
        Club selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) new Alert(Alert.AlertType.WARNING, "Select a club first.", ButtonType.OK).showAndWait();
        return selected;
    }

    private void updateStats() {
        totalValue.setText(String.valueOf(clubs.size()));
        activeValue.setText(String.valueOf(countStatus("Active", "Approved", "Affiliated")));
        pendingValue.setText(String.valueOf(countStatus("Pending")));
        suspendedValue.setText(String.valueOf(countStatus("Suspended", "Inactive")));
    }

    private long countStatus(String... values) {
        return clubs.stream().filter(club -> {
            String status = club.getAffiliationStatus();
            for (String value : values) if (value.equalsIgnoreCase(status)) return true;
            return false;
        }).count();
    }

    private boolean matchesSearch(Club club, String text) {
        if (text == null || text.isBlank()) return true;
        String query = text.toLowerCase(Locale.ROOT);
        return contains(club.getClubName(), query) || contains(club.getCity(), query)
                || contains(club.getAdmin(), query) || contains(club.getEmail(), query)
                || contains(club.getGroundName(), query);
    }

    private boolean matchesStatus(Club club, String filter) {
        return filter == null || filter.startsWith("All")
                || filter.equalsIgnoreCase(club.getAffiliationStatus())
                || filter.equalsIgnoreCase(club.getStatus());
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }

    private TextField field(String value) { return new TextField(value == null ? "" : value); }
    private String safe(String value) { return value == null || value.isBlank() ? "—" : value; }
    private LocalDate parseDate(String value) {
        try { return value == null || value.isBlank() ? null : LocalDate.parse(value); }
        catch (Exception ignored) { return null; }
    }
    private int parseCapacity(String value) {
        try { return value == null || value.isBlank() ? 0 : Integer.parseInt(value.trim()); }
        catch (NumberFormatException error) { throw new IllegalArgumentException("Capacity must be a whole number."); }
    }
    private void setLoading(boolean value) { loader.setVisible(value); loader.setManaged(value); }
    private String message(Throwable error) {
        Throwable cause = error;
        while (cause != null && cause.getCause() != null) cause = cause.getCause();
        return cause == null || cause.getMessage() == null ? "The operation could not be completed." : cause.getMessage();
    }
    private void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait();
    }
}
