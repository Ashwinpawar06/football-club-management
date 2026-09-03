package com.footballmanager.view;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.dao.ClubJoinRequestDAO;
import com.footballmanager.model.Club;
import com.footballmanager.model.ClubJoinRequest;
import com.footballmanager.model.Role;
import com.footballmanager.util.NavigationManager;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Only screen shown to an unassigned Player/Coach: choose a club and request access. */
public final class ClubJoinRequestView {
    private static final List<String> TEAM_OPTIONS = List.of("Senior Men", "Senior Women", "U-19 Men", "U-19 Women");
    private final ClubJoinRequestDAO requests = new ClubJoinRequestDAO();
    private final String userId;
    private final String name;
    private final String email;
    private final Role role;
    private final Runnable backToLogin;
    private final FlowPane cards = new FlowPane(16,16);
    private final Label status = new Label();
    private final ProgressIndicator loader = new ProgressIndicator();

    public ClubJoinRequestView(String userId, String name, String email, Role role, Runnable backToLogin) {
        this.userId=userId;this.name=name;this.email=email;this.role=role;this.backToLogin=backToLogin;
    }

    public Scene getScene() {
        Label mark=new Label("CF");mark.getStyleClass().add("splash-logo-mark");
        Label brand=new Label("ClubFlow");brand.getStyleClass().add("splash-brand");
        Button login=new Button("Back to Login");login.getStyleClass().add("secondary-button");login.setOnAction(e->backToLogin.run());
        Region spacer=new Region();HBox.setHgrow(spacer,Priority.ALWAYS);HBox top=new HBox(12,mark,brand,spacer,login);top.setAlignment(Pos.CENTER_LEFT);top.setPadding(new Insets(24,40,16,40));
        Label title=new Label("Choose your club");title.getStyleClass().add("page-title");
        Label subtitle=new Label("Send one join request. Your "+role.getDisplayName()+" dashboard opens after Club Admin approval.");subtitle.getStyleClass().add("page-subtitle");
        status.getStyleClass().add("request-status-banner");status.setVisible(false);status.setManaged(false);
        cards.setPrefWrapLength(1120);VBox content=new VBox(20,title,subtitle,status,cards);content.setPadding(new Insets(24,70,50,70));
        ScrollPane scroll=new ScrollPane(content);scroll.setFitToWidth(true);
        StackPane center=new StackPane(scroll,loader);BorderPane root=new BorderPane(center);root.setTop(top);root.getStyleClass().add("association-root");
        Scene scene=new Scene(root,NavigationManager.WINDOW_WIDTH,NavigationManager.WINDOW_HEIGHT);NavigationManager.getInstance().applyGlobalStyles(scene);load();return scene;
    }

    private void load() {
        loader.setVisible(true);
        CompletableFuture.supplyAsync(() -> new Object[]{new ClubDAO().findAll(),requests.findForUser(userId)})
                .whenComplete((result,error)->Platform.runLater(()->{
                    loader.setVisible(false);cards.getChildren().clear();
                    if(error!=null){status("Clubs could not be loaded. Please retry.");return;}
                    @SuppressWarnings("unchecked") List<Club> clubs=(List<Club>)result[0];
                    @SuppressWarnings("unchecked") List<ClubJoinRequest> existing=(List<ClubJoinRequest>)result[1];
                    ClubJoinRequest current=existing.stream().findFirst().orElse(null);
                    if(current!=null)status("Request status: "+current.getStatus()+" • "+current.getClubName());
                    clubs.stream().filter(this::available).forEach(club->cards.getChildren().add(clubCard(club,current)));
                    if(cards.getChildren().isEmpty())cards.getChildren().add(new Label("No clubs are currently available."));
                }));
    }

    private VBox clubCard(Club club, ClubJoinRequest existing) {
        Label nameLabel=new Label(club.getClubName());nameLabel.getStyleClass().add("entity-card-title");
        Label city=new Label(value(club.getCity()));city.getStyleClass().add("entity-card-subtitle");
        Label ground=new Label("Ground: "+value(club.getGroundName()));
        Label affiliation=new Label(value(club.getAffiliationStatus()));affiliation.getStyleClass().add("status-pill");
        ComboBox<String> team=new ComboBox<>();team.getItems().addAll(TEAM_OPTIONS);team.setPromptText("Select team");team.setMaxWidth(Double.MAX_VALUE);
        Button send=new Button("Send Request");send.getStyleClass().add("primary-button");
        boolean pending=existing!=null&&"Pending".equalsIgnoreCase(existing.getStatus());send.setDisable(pending);
        if(pending)send.setText("Request Pending");send.setOnAction(e->send(club,team,send));
        VBox card=new VBox(12,nameLabel,city,ground,affiliation,team,send);card.getStyleClass().add("club-choice-card");return card;
    }

    private void send(Club club, ComboBox<String> team, Button button) {
        if(team.getValue()==null){status("Select one team before sending the request.");return;}
        button.setDisable(true);button.setText("Sending...");
        ClubJoinRequest request=new ClubJoinRequest();request.setRequesterUserId(userId);request.setRequesterName(name);request.setRequesterEmail(email);
        request.setRequesterRole(role.name());
        request.setTeam(team.getValue());
        request.setClubId(club.getDocumentId() == null || club.getDocumentId().isBlank()
                ? club.getClubName() : club.getDocumentId());
        request.setClubName(club.getClubName());
        CompletableFuture.supplyAsync(()->requests.send(request)).whenComplete((ok,error)->Platform.runLater(()->{
            if(error!=null||!Boolean.TRUE.equals(ok)){button.setDisable(false);button.setText("Send Request");status("Request could not be sent.");}
            else {status("Request sent to "+club.getClubName()+". Login after the Club Admin approves it.");load();}
        }));
    }
    private boolean available(Club club){String s=value(club.getStatus());return s.equalsIgnoreCase("Approved")||s.equalsIgnoreCase("Active")||s.equalsIgnoreCase("Affiliated");}
    private void status(String text){status.setText(text);status.setVisible(true);status.setManaged(true);}
    private String value(String value){return value==null||value.isBlank()?"Not set":value;}
}
