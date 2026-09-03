package com.footballmanager.view;

import java.util.concurrent.CompletableFuture;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.model.Club;
import com.footballmanager.service.AccountProvisioningService;
import com.footballmanager.util.NavigationManager;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Post-signup flow for a Club Admin to request affiliation with an Association. */
public final class ClubAssociationJoinView {
    private final String userId;
    private final String adminName;
    private final String email;

    public ClubAssociationJoinView(String userId, String adminName, String email) {
        this.userId = userId;
        this.adminName = adminName;
        this.email = email;
    }

    public Scene getScene() {
        Label title = new Label("Register Your Club");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Enter your club details. The request will be sent to the Sports Association for approval.");
        subtitle.getStyleClass().add("page-subtitle");
        subtitle.setWrapText(true);

        TextField clubName = field("Club name");
        TextField phone = field("Club phone");
        TextField city = field("City / Region");
        TextField founded = field("Founded year");
        TextArea description = new TextArea();
        description.setPromptText("Short club description");
        description.setWrapText(true);
        description.setPrefRowCount(4);
        description.setPrefWidth(430);

        GridPane grid = new GridPane();
        grid.setHgap(18); grid.setVgap(14);
        grid.addRow(0, label("Club name *"), clubName);
        grid.addRow(1, label("Admin"), new Label(adminName));
        grid.addRow(2, label("Email"), new Label(email));
        grid.addRow(3, label("Phone *"), phone);
        grid.addRow(4, label("City / Region *"), city);
        grid.addRow(5, label("Founded year"), founded);
        grid.addRow(6, label("Description"), description);

        Label message = new Label();
        Button submit = new Button("Send Club Request");
        submit.getStyleClass().add("primary-button");
        submit.setOnAction(e -> {
            if (clubName.getText().isBlank() || phone.getText().isBlank() || city.getText().isBlank()) {
                message.setText("Club name, phone and city are required."); return;
            }
            submit.setDisable(true); message.setText("Submitting request...");
            Club club = new Club();
            club.setClubName(clubName.getText().trim());
            club.setAdmin(adminName);
            club.setEmail(email);
            club.setPhone(phone.getText().trim());
            club.setCity(city.getText().trim());
            club.setLocation(city.getText().trim());
            club.setFoundedYear(founded.getText().trim());
            club.setDescription(description.getText().trim());
            club.setAdminUserId(userId);
            club.setStatus("Pending");
            club.setAffiliationStatus("Pending");
            CompletableFuture.supplyAsync(() -> {
                boolean saved = new ClubDAO().saveClub(club);
                if (saved) new AccountProvisioningService().updateClubForUser(userId, club.getClubName());
                return saved;
            }).whenComplete((ok, err) -> Platform.runLater(() -> {
                submit.setDisable(false);
                if (err != null || !Boolean.TRUE.equals(ok)) {
                    message.setText("Could not submit club request. Check Firebase connection.");
                    return;
                }
                new Alert(Alert.AlertType.INFORMATION,
                        "Club request sent to the Sports Association. Club login will be enabled after approval.")
                        .showAndWait();
                NavigationManager.getInstance().showLogin();
            }));
        });

        Button login = new Button("Back to Login");
        login.getStyleClass().add("secondary-button");
        login.setOnAction(e -> NavigationManager.getInstance().showLogin());
        HBox actions = new HBox(10, submit, login);

        VBox card = new VBox(18, grid, message, actions);
        card.getStyleClass().add("section-card");
        card.setMaxWidth(680);
        VBox content = new VBox(20, title, subtitle, card);
        content.setPadding(new Insets(34));
        content.setAlignment(Pos.TOP_CENTER);
        VBox.setVgrow(card, Priority.NEVER);
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        VBox root = new VBox(content, spacer);
        root.getStyleClass().add("association-root");

        Scene scene = new Scene(root, 1200, 780);
        NavigationManager.getInstance().applyGlobalStyles(scene);
        return scene;
    }

    private TextField field(String prompt) { TextField f = new TextField(); f.setPromptText(prompt); f.setPrefWidth(430); return f; }
    private Label label(String text) { Label l = new Label(text); l.setStyle("-fx-font-weight:bold;"); return l; }
}
