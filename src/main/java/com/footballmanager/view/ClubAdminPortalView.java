package com.footballmanager.view;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.dao.ClubOperationDAO;
import com.footballmanager.dao.ClubJoinRequestDAO;
import com.footballmanager.dao.CoachDAO;
import com.footballmanager.dao.MatchDAO;
import com.footballmanager.dao.MembershipDAO;
import com.footballmanager.dao.MembershipPlanDAO;
import com.footballmanager.dao.NotificationDAO;
import com.footballmanager.dao.PaymentDAO;
import com.footballmanager.dao.PlayerDAO;
import com.footballmanager.dao.TeamDAO;
import com.footballmanager.dao.TournamentDAO;
import com.footballmanager.model.Club;
import com.footballmanager.model.ClubOperation;
import com.footballmanager.model.ClubJoinRequest;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Match;
import com.footballmanager.model.Membership;
import com.footballmanager.model.MembershipPlan;
import com.footballmanager.model.NotificationItem;
import com.footballmanager.model.Payment;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Team;
import com.footballmanager.model.Tournament;
import com.footballmanager.model.Role;
import com.footballmanager.service.AccountProvisioningService;
import com.footballmanager.service.AccountProvisioningService.ProvisionResult;
import com.footballmanager.util.ClubAdminRoutes;
import com.footballmanager.util.CategoryUtil;
import com.footballmanager.util.NavigationManager;
import com.footballmanager.util.SessionManager;
import com.footballmanager.view.components.ClubAdminSidebar;
import com.footballmanager.view.components.LoadingOverlay;
import com.footballmanager.view.components.StatCard;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;

/** Complete card-based Club Admin experience. No TableView is used. */
public final class ClubAdminPortalView {
    public enum Module { DASHBOARD, PLAYERS, TEAMS, COACHES, FEES, TOURNAMENTS, OPERATIONS, NOTIFICATIONS, PROFILE }

    private static final List<String> TEAM_CATEGORIES = List.of(
            "U-12 Men",
            "U-14 Men",
            "U-16 Men",
            "Senior Men",
            "Senior Women",
            "U-19 Men",
            "U-19 Women",
            "Open"
    );

    private final PlayerDAO players = new PlayerDAO();
    private final CoachDAO coaches = new CoachDAO();
    private final TeamDAO teams = new TeamDAO();
    private final PaymentDAO payments = new PaymentDAO();
    private final TournamentDAO tournaments = new TournamentDAO();
    private final MatchDAO matches = new MatchDAO();
    private final MembershipDAO memberships = new MembershipDAO();
    private final MembershipPlanDAO membershipPlanDAO = new MembershipPlanDAO();
    private final NotificationDAO notifications = new NotificationDAO();
    private final ClubOperationDAO operations = new ClubOperationDAO();
    private final ClubJoinRequestDAO joinRequests = new ClubJoinRequestDAO();
    private final LoadingOverlay loader = new LoadingOverlay("Loading club data...");
    private final StackPane body = new StackPane();
    private final SessionManager.Session session = SessionManager.getInstance().requireSession();
    private Club club;
    private List<MembershipPlan> availablePlans = List.of();

    public Scene getScene(Module module) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("association-root");
        root.setLeft(ClubAdminSidebar.create(route(module)));
        root.setCenter(body);
        Scene scene = new Scene(root, 1440, 850);
        NavigationManager.getInstance().applyGlobalStyles(scene);
        loader.setVisible(true);
        loader.setManaged(true);
        body.getChildren().setAll(loader);
        CompletableFuture.supplyAsync(() -> {
            Club resolved = new ClubDAO().findForAdmin(session.clubId(), session.userId(), session.email());
            String resolvedName = resolved == null ? session.clubId() : resolved.getClubName();
            List<MembershipPlan> plans = membershipPlanDAO.ensureDefaults(session.clubId(), resolvedName);
            return new Object[] { resolved, plans };
        }).whenComplete((result, error) -> Platform.runLater(() -> {
                    club = error == null ? (Club) result[0] : null;
                    if (error == null) {
                        @SuppressWarnings("unchecked") List<MembershipPlan> plans = (List<MembershipPlan>) result[1];
                        availablePlans = plans;
                    }
                    render(module);
                }));
        return scene;
    }

    private void render(Module module) {
        switch (module) {
            case DASHBOARD -> dashboard();
            case PLAYERS -> playerPage();
            case TEAMS -> teamPage();
            case COACHES -> coachPage();
            case FEES -> feePage();
            case TOURNAMENTS -> tournamentPage();
            case OPERATIONS -> operationsPage();
            case NOTIFICATIONS -> notificationPage();
            case PROFILE -> clubProfilePage();
        }
    }

    private void dashboard() {
        load(() -> {
            String id = clubId(); String name = clubName();
            List<Playermodel> p = players.getPlayersForClub(id, name);
            List<Team> t = teams.findForClub(id, name);
            List<Coach> c = coaches.findForClub(id, name);
            List<Payment> pay = payments.findForClub(id, name);
            List<ClubOperation> grounds = operations.findByClub(ClubOperationDAO.GROUNDS, id, name);
            List<Membership> members = memberships.findForClub(id, name);
            List<ClubOperation> expenses = operations.findByClub(ClubOperationDAO.EXPENSES, id, name);
            BigDecimal revenue = pay.stream().filter(x -> "PAID".equalsIgnoreCase(x.getStatus()))
                    .map(Payment::getAmount).filter(x -> x != null).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal pending = pay.stream().filter(x -> !"PAID".equalsIgnoreCase(x.getStatus()))
                    .map(Payment::getAmount).filter(x -> x != null).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal spent = expenses.stream().map(ClubOperation::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            return new DashboardData(p, t, c, grounds, members, revenue, pending, spent);
        }, data -> {
            TilePane stats = new TilePane(14, 14,
                    stat("P", "PLAYERS", data.players.size(), "accent-orange"),
                    stat("T", "TEAMS", data.teams.size(), "accent-blue"),
                    stat("C", "COACHES", data.coaches.size(), "accent-purple"),
                    stat("G", "GROUNDS", data.grounds.size(), "accent-green"),
                    stat("M", "MEMBERSHIPS", data.members.size(), "accent-blue"),
                    stat("R", "REVENUE", money(data.revenue), "accent-green"),
                    stat("F", "PENDING FEES", money(data.pending), "accent-red"),
                    stat("E", "EXPENSES", money(data.expenses), "accent-orange"));
            stats.setPrefColumns(4);
            HBox actions = new HBox(10,
                    action("Add Player", () -> editPlayer(null), true),
                    action("Add Coach", () -> editCoach(null), false),
                    action("Add Ground", () -> editOperation(ClubOperationDAO.GROUNDS, null, Module.DASHBOARD), false),
                    action("Edit Club Profile", () -> editClub(Module.DASHBOARD), false));
            VBox profile = clubProfileCard();
            VBox recent = section("Team snapshot", "Your latest players and coaches",
                    new FlowPane(14, 14, previewPlayers(data.players), previewCoaches(data.coaches)));
            show(page("Club Dashboard", "Live club operations, money, members, staff, and facilities", actions, stats, profile, recent));
        });
    }

    private void playerPage() {
        load(() -> new Object[] { players.getPlayersForClub(clubId(), clubName()), joinRequests.findForClub(clubId(), clubName()) }, result -> {
            @SuppressWarnings("unchecked") List<Playermodel> list = (List<Playermodel>) result[0];
            @SuppressWarnings("unchecked") List<ClubJoinRequest> requests = (List<ClubJoinRequest>) result[1];
            TextField search = search("Search player, email, team, status");
            FlowPane cards = cardsPane();
            Runnable paint = () -> paintPlayers(cards, list, search.getText());
            search.textProperty().addListener((o,a,b) -> paint.run()); paint.run();
            show(page("Players", "Full player profiles, team assignment, search, and active status",
                    new HBox(10, search, action("Add Player", () -> editPlayer(null), true)),
                    requestSection(requests, "PLAYER", Module.PLAYERS),
                    emptyOr(cards, list, "No players found")));
        });
    }

    private void teamPage() {
        load(() -> teams.findForClub(clubId(), clubName()), list -> {
            FlowPane cards = cardsPane();
            list.forEach(team -> cards.getChildren().add(entityCard(team.getTeamName(), safe(team.getCategory()),
                    "Coach: " + safe(team.getCoachName()), "Players: " + team.getPlayerCount(),
                    action("Edit", () -> editTeam(team), false))));
            show(page("Teams", "Create squads and assign category, coach, and players",
                    action("Create Team", () -> editTeam(null), true), emptyOr(cards, list, "No teams created yet")));
        });
    }

    private void coachPage() {
        load(() -> new Object[] { coaches.findForClub(clubId(), clubName()), joinRequests.findForClub(clubId(), clubName()) }, result -> {
            @SuppressWarnings("unchecked") List<Coach> list = (List<Coach>) result[0];
            @SuppressWarnings("unchecked") List<ClubJoinRequest> requests = (List<ClubJoinRequest>) result[1];
            TextField search = search("Search coach, specialization, team"); FlowPane cards = cardsPane();
            Runnable paint = () -> paintCoaches(cards, list, search.getText());
            search.textProperty().addListener((o,a,b) -> paint.run()); paint.run();
            show(page("Coaches", "Complete coach profiles, qualifications, teams, and active status",
                    new HBox(10, search, action("Add Coach", () -> editCoach(null), true)),
                    requestSection(requests, "COACH", Module.COACHES), emptyOr(cards, list, "No coaches found")));
        });
    }

    private void feePage() {
        load(() -> new Object[] {
                payments.findForClub(clubId(), clubName()),
                memberships.findForClub(clubId(), clubName()) }, result -> {
            @SuppressWarnings("unchecked") List<Payment> paymentList = (List<Payment>) result[0];
            @SuppressWarnings("unchecked") List<Membership> membershipList = (List<Membership>) result[1];
            BigDecimal paid = sumPayments(paymentList, true), pending = sumPayments(paymentList, false);
            TilePane stats = new TilePane(14, 14, stat("R", "COLLECTED", money(paid), "accent-green"),
                    stat("P", "PENDING", money(pending), "accent-red"),
                    stat("M", "MEMBERSHIPS", membershipList.size(), "accent-purple"),
                    stat("N", "TRANSACTIONS", paymentList.size(), "accent-blue"));
            stats.setPrefColumns(4); FlowPane cards = cardsPane();
            paymentList.forEach(p -> cards.getChildren().add(entityCard(safe(p.getPlayerName()), safe(p.getFeeType()),
                    money(p.getAmount()), safe(p.getStatus()), null)));
            VBox feeContent = new VBox(14, action("Record Fee / Payment", this::editPayment, true),
                    emptyOr(cards, paymentList, "No fee records"));
            TabPane tabs = new TabPane(
                    tab("Memberships", membershipSection(membershipList)),
                    tab("Fees & Payments", feeContent));
            tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
            show(page("Membership & Fees", "Manage memberships, dues, payments, pending fees, and revenue in one place",
                    stats, tabs));
        });
    }

    private void tournamentPage() {
        load(() -> {
            List<Team> clubTeams = teams.findForClub(clubId(), clubName());
            List<String> teamNames = clubTeams.stream().map(Team::getTeamName).filter(x -> x != null && !x.isBlank()).toList();
            return new Object[] { tournaments.findAll(), matches.findForClub(clubId(), teamNames),
                    clubTeams };
        }, result -> {
            @SuppressWarnings("unchecked") List<Tournament> tours = (List<Tournament>) result[0];
            @SuppressWarnings("unchecked") List<Match> matchList = (List<Match>) result[1];
            @SuppressWarnings("unchecked") List<Team> clubTeams = (List<Team>) result[2];
            FlowPane tourCards = cardsPane();
            tours.stream().filter(tournament -> tournament.getCategory() == null || tournament.getCategory().isBlank()
                    || clubTeams.stream().anyMatch(team -> CategoryUtil.matches(team.getCategory(), tournament.getCategory())))
                    .forEach(tournament -> {
                        tourCards.getChildren().add(entityCard(tournament.getName(), blankIfMissing(tournament.getCategory()),
                                safe(tournament.getVenue()), tournament.getNormalizedStatus(), null));
                    });
            FlowPane matchCards = cardsPane(); matchList.forEach(m -> matchCards.getChildren().add(entityCard(m.getMatchTitle(), safe(m.getTournamentName()),
                    safe(m.getVenueName()), safe(m.getStatus()), null)));
            TabPane tabs = new TabPane(tab("Available Tournaments", emptyOr(tourCards, tours, "No tournaments available")),
                    tab("Matches", new VBox(14, action("Add Match", this::editMatch, true), emptyOr(matchCards, matchList, "No matches scheduled"))));
            tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
            show(page("Tournaments & Matches", "Club entries, schedules, fixtures, venues, scores, and results", tabs));
        });
    }

    private void operationsPage() {
        load(() -> new Object[] {
                operations.findByClub(ClubOperationDAO.GROUNDS, clubId(), clubName()),
                operations.findByClub(ClubOperationDAO.EXPENSES, clubId(), clubName()) }, result -> {
            @SuppressWarnings("unchecked") List<ClubOperation> grounds = (List<ClubOperation>) result[0];
            @SuppressWarnings("unchecked") List<ClubOperation> expenses = (List<ClubOperation>) result[1];
            TabPane tabs = new TabPane(tab("Grounds", operationSection(ClubOperationDAO.GROUNDS, grounds, Module.OPERATIONS)),
                    tab("Expenses", operationSection(ClubOperationDAO.EXPENSES, expenses, Module.OPERATIONS)));
            tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
            show(page("Club Operations", "Dedicated grounds and expense management pages", tabs));
        });
    }

    private void notificationPage() {
        load(() -> {
            notifications.ensureTournamentAnnouncements(tournaments.findAll());
            return new Object[] { notifications.getNotificationItemsForClub(clubId()),
                    joinRequests.findForClub(clubId(), clubName()) };
        }, result -> {
            @SuppressWarnings("unchecked") List<NotificationItem> list = (List<NotificationItem>) result[0];
            @SuppressWarnings("unchecked") List<ClubJoinRequest> requests = (List<ClubJoinRequest>) result[1];
            VBox cards = new VBox(12);
            list.forEach(n -> cards.getChildren().add(entityCard(n.getTitle(), safe(n.getType()), n.getMessage(), safe(n.getTime()), null)));
            show(page("Notifications", "Player and Coach requests, decisions, and club updates",
                    requestSection(requests, "", Module.NOTIFICATIONS), emptyOr(cards, list, "No notifications")));
        });
    }

    private VBox requestSection(List<ClubJoinRequest> requests, String role, Module returnTo) {
        FlowPane cards = cardsPane();
        requests.stream().filter(request -> "Pending".equalsIgnoreCase(request.getStatus()))
                .filter(request -> role.isBlank() || role.equalsIgnoreCase(request.getRequesterRole()))
                .forEach(request -> cards.getChildren().add(entityCard(request.getRequesterName(), request.getRequesterRole(),
                request.getRequesterEmail(), "Team: " + safe(request.getTeam()) + "  |  Request: " + request.getStatus(),
                        new HBox(8, action("Approve", () -> decideRequest(request, "Approved", returnTo), true),
                                action("Reject", () -> decideRequest(request, "Rejected", returnTo), false)))));
        Node content = cards.getChildren().isEmpty() ? new Label("No pending " + (role.isBlank() ? "" : role.toLowerCase() + " ") + "requests") : cards;
        return section("Pending Join Requests", "Approve or reject direct signup requests", content);
    }

    private void decideRequest(ClubJoinRequest request, String decision, Module returnTo) {
        if (!confirm(decision + " " + request.getRequesterName() + "?")) return;
        saveAsync(() -> joinRequests.decide(request, decision), returnTo, request.getRequesterRole() + " request " + decision.toLowerCase());
    }

    private void clubProfilePage() {
        if (club == null) {
            show(page("Club Profile", "This login is not linked to an approved club yet",
                    section("Profile unavailable", "Ask the Association Admin to link this account using adminUserId or clubId.")));
            return;
        }
        Label clubName = new Label(safe(club.getClubName()));
        clubName.getStyleClass().add("club-profile-name");
        Label affiliation = new Label(safe(club.getAffiliationStatus()));
        affiliation.getStyleClass().add("status-pill");
        Label initials = new Label(initials(club.getClubName()));
        initials.getStyleClass().add("club-profile-avatar");
        VBox identity = new VBox(7, clubName, new Label("Founded " + safe(club.getFoundedYear())), affiliation);
        HBox hero = new HBox(18, initials, identity);
        hero.setAlignment(Pos.CENTER_LEFT);
        hero.getStyleClass().add("club-profile-hero");

        GridPane details = new GridPane();
        details.setHgap(18); details.setVgap(14);
        details.add(profileField("Administrator", safe(club.getAdmin())), 0, 0);
        details.add(profileField("Email", safe(club.getEmail())), 1, 0);
        details.add(profileField("Phone", safe(club.getPhone())), 0, 1);
        details.add(profileField("City", safe(club.getCity())), 1, 1);
        details.add(profileField("Address", safe(club.getLocation())), 0, 2, 2, 1);
        details.add(profileField("Status", safe(club.getStatus())), 0, 3);
        details.add(profileField("Renewal date", safe(club.getRenewalDate())), 1, 3);

        GridPane ground = new GridPane();
        ground.setHgap(18); ground.setVgap(14);
        ground.add(profileField("Ground", safe(club.getGroundName())), 0, 0);
        ground.add(profileField("Capacity", String.valueOf(club.getGroundCapacity())), 1, 0);
        ground.add(profileField("Ground address", safe(club.getGroundAddress())), 0, 1, 2, 1);

        Label description = new Label(safe(club.getDescription()));
        description.setWrapText(true);
        show(page("Club Profile", "Complete club identity, affiliation, contact, and ground information",
                new HBox(10, action("Edit Profile", () -> editClub(Module.PROFILE), true),
                        action("Back to Dashboard", () -> ClubAdminRoutes.open(ClubAdminRoutes.DASHBOARD), false)),
                hero,
                section("Contact & Affiliation", "Official club information", details),
                section("Ground Information", "Primary home ground and capacity", ground),
                section("About Club", "Club description", description)));
    }

    private void paintPlayers(FlowPane cards, List<Playermodel> list, String query) {
        cards.getChildren().clear(); String q = query == null ? "" : query.trim().toLowerCase();
        list.stream().filter(p -> (safe(p.getPlayer())+safe(p.getEmail())+safe(p.getTeam())+safe(p.getStatus())).toLowerCase().contains(q))
                .forEach(p -> cards.getChildren().add(entityCard(p.getPlayer(), safe(p.getTeam()), safe(p.getEmail()),
                        safe(p.getStatus()) + "  |  " + safe(p.getMembershipType()),
                        new HBox(8, action("Profile", () -> playerProfile(p), false), action("Edit", () -> editPlayer(p), true),
                                action("Deactivate", () -> deactivatePlayer(p), false)))));
    }

    private void paintCoaches(FlowPane cards, List<Coach> list, String query) {
        cards.getChildren().clear(); String q = query == null ? "" : query.trim().toLowerCase();
        list.stream().filter(c -> (safe(c.getCoach())+safe(c.getSpecialization())+safe(c.getTeam())).toLowerCase().contains(q))
                .forEach(c -> cards.getChildren().add(entityCard(c.getCoach(), safe(c.getSpecialization()), safe(c.getEmail()), safe(c.getStatus()),
                        new HBox(8, action("Profile", () -> coachProfile(c), false), action("Edit", () -> editCoach(c), true),
                                action("Deactivate", () -> deactivateCoach(c), false)))));
    }

    private void deactivatePlayer(Playermodel player) {
        if (!confirm("Deactivate " + player.getPlayer() + "?")) return;
        player.setStatus("Inactive");
        saveAsync(() -> players.updatePlayer(player), Module.PLAYERS, "Player deactivated");
    }

    private void deactivateCoach(Coach coach) {
        if (!confirm("Deactivate " + coach.getCoach() + "?")) return;
        coach.setStatus("Inactive");
        saveAsync(() -> coaches.updateCoach(coach), Module.COACHES, "Coach deactivated");
    }

    private void editPlayer(Playermodel current) {
        PlayerSubscriptionForm values = playerSubscriptionForm(current);
        if (values == null) return;
        Playermodel player = current == null ? new Playermodel() : current;
        player.setPlayer(values.name()); player.setUsername(values.username()); player.setEmail(values.email());
        player.setAge(values.age()); player.setGender(values.gender()); player.setTeam(values.team());
        player.setStatus(values.status()); player.setClubName(clubName());
        player.setMembershipType(values.plan()); player.setMembershipStartDate(values.startDate().toString());
        player.setMembershipEndDate(values.startDate().plusMonths(duration(values.plan())).toString());
        player.setMembershipStatus("Active");

        Membership membership = membershipFor(player, values.plan(), values.startDate(), values.fee());
        saveAsync(() -> {
            if (current == null) {
                ProvisionResult auth = new AccountProvisioningService().createAccount(
                        values.name(), values.email(), values.password(), Role.PLAYER, clubName(), values.email(), "");
                if (!auth.successful()) throw new IllegalStateException(auth.message());
                player.setFirebaseUid(auth.uid());
            }
            boolean playerSaved = current == null ? players.savePlayer(player) : players.updatePlayer(player);
            if (!playerSaved || !memberships.save(membership)) return false;
            return payments.save(paymentForMembership(membership));
        }, Module.PLAYERS, "Player, login access and " + values.plan() + " membership saved");
    }

    private void editCoach(Coach current) {
        CoachForm values = coachForm(current);
        if (values == null) return;
        Coach c = current == null ? new Coach() : current;
        c.setCoach(values.name()); c.setEmail(values.email()); c.setPhone(values.phone());
        c.setSpecialization(values.specialization()); c.setCertification(values.qualification());
        c.setTeam(values.team()); c.setStatus(values.status()); c.setClubName(clubName());
        saveAsync(() -> {
            if (current == null) {
                ProvisionResult auth = new AccountProvisioningService().createAccount(
                        values.name(), values.email(), values.password(), Role.COACH, clubName(), "", values.email());
                if (!auth.successful()) throw new IllegalStateException(auth.message());
                c.setFirebaseUid(auth.uid());
            }
            return coaches.saveCoach(c);
        }, Module.COACHES, "Coach and login access saved");
    }

    private void editTeam(Team current) {
        List<Playermodel> clubPlayers = players.getPlayersForClub(clubId(), clubName());
        List<Coach> clubCoaches = coaches.findForClub(clubId(), clubName());
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(current == null ? "Create Team" : "Edit Team");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(14));
        TextField teamName = field(current == null ? "" : current.getTeamName());
        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll(TEAM_CATEGORIES);
        if (current != null && current.getCategory() != null && !current.getCategory().isBlank()
                && !category.getItems().contains(current.getCategory())) {
            category.getItems().add(current.getCategory());
        }
        category.setValue(current == null || current.getCategory() == null || current.getCategory().isBlank()
                ? TEAM_CATEGORIES.get(0) : current.getCategory());
        category.setPrefWidth(330);
        ComboBox<String> coach = new ComboBox<>(); coach.setPrefWidth(330);
        coach.getItems().add("No coach assigned");
        clubCoaches.stream().filter(c -> "Active".equalsIgnoreCase(c.getStatus()) || c.getStatus() == null)
                .map(Coach::getCoach).filter(n -> n != null && !n.isBlank()).distinct().forEach(coach.getItems()::add);
        String currentCoach = current == null ? "" : current.getCoachName();
        coach.setValue(currentCoach != null && coach.getItems().contains(currentCoach) ? currentCoach : "No coach assigned");

        ListView<Playermodel> availablePlayers = new ListView<>();
        availablePlayers.setPrefSize(430, 230);
        availablePlayers.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        availablePlayers.getItems().addAll(clubPlayers.stream()
                .filter(p -> p.getTeam() == null || p.getTeam().isBlank() || (current != null && current.getTeamName().equalsIgnoreCase(p.getTeam())))
                .toList());
        if (current != null) {
            for (Playermodel p : availablePlayers.getItems()) {
                if (current.getTeamName().equalsIgnoreCase(p.getTeam())) availablePlayers.getSelectionModel().select(p);
            }
        }
        Label playerHint = new Label(availablePlayers.getItems().isEmpty()
                ? "No available players. Add players first." : "Ctrl/Cmd + click to select multiple available players.");
        playerHint.getStyleClass().add("muted-text");

        grid.addRow(0, new Label("Team name"), teamName);
        grid.addRow(1, new Label("Category"), category);
        grid.addRow(2, new Label("Coach"), coach);
        grid.add(new Label("Available players"), 0, 3); grid.add(new VBox(6, availablePlayers, playerHint), 1, 3);
        dialog.getDialogPane().setContent(grid);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != save) return;
        if (teamName.getText().isBlank()) { error("Team name is required."); return; }

        Team t = current == null ? new Team() : current;
        String oldTeamName = current == null ? "" : current.getTeamName();
        String newTeamName = teamName.getText().trim();
        List<Playermodel> selected = new ArrayList<>(availablePlayers.getSelectionModel().getSelectedItems());
        t.setTeamName(newTeamName); t.setCategory(category.getValue()); t.setClubName(clubName());
        t.setCoachName("No coach assigned".equals(coach.getValue()) ? "" : coach.getValue());
        t.setPlayerCount(selected.size());
        t.setPlayerIds(selected.stream().map(p -> firstNonBlank(p.getFirebaseUid(), p.getEmail(), p.getPlayer())).toList());
        t.setPlayerNames(selected.stream().map(Playermodel::getPlayer).toList());

        saveAsync(() -> {
            if (!teams.save(t)) return false;
            for (Playermodel p : clubPlayers) {
                boolean wasInTeam = !oldTeamName.isBlank() && oldTeamName.equalsIgnoreCase(p.getTeam());
                boolean isSelected = selected.contains(p);
                if (isSelected) { p.setTeam(newTeamName); if (!players.updatePlayer(p)) return false; }
                else if (wasInTeam) { p.setTeam(""); if (!players.updatePlayer(p)) return false; }
            }
            if (coach.getValue() != null && !"No coach assigned".equals(coach.getValue())) {
                for (Coach c : clubCoaches) if (coach.getValue().equals(c.getCoach())) { c.setTeam(newTeamName); if (!coaches.updateCoach(c)) return false; }
            }
            return true;
        }, Module.TEAMS, "Team saved with " + selected.size() + " players");
    }

    private CoachForm coachForm(Coach current) {
        Dialog<ButtonType> dialog = new Dialog<>(); dialog.setTitle(current == null ? "Add Coach" : "Edit Coach");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE); dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(14));
        TextField name = field(current == null ? "" : current.getCoach());
        TextField email = field(current == null ? "" : current.getEmail());
        PasswordField password = new PasswordField(); password.setPromptText(current == null ? "Minimum 6 characters" : "Login password cannot be changed here"); password.setPrefWidth(330); password.setDisable(current != null);
        TextField phone = field(current == null ? "" : current.getPhone());
        TextField specialization = field(current == null ? "ALL_ROUND" : current.getSpecialization());
        TextField qualification = field(current == null ? "" : current.getCertification());
        ComboBox<String> team = teamCombo(current == null ? "" : current.getTeam());
        ComboBox<String> status = combo(List.of("Active", "Inactive", "Pending"), current == null ? "Active" : current.getStatus());
        Node[] controls = {name,email,password,phone,specialization,qualification,team,status};
        String[] labels = {"Full name","Email / Login ID","Password","Phone","Specialization","Qualification","Team","Status"};
        for(int i=0;i<labels.length;i++){grid.add(new Label(labels[i]),0,i);grid.add(controls[i],1,i);} dialog.getDialogPane().setContent(grid);
        if(dialog.showAndWait().orElse(ButtonType.CANCEL)!=save)return null;
        if(name.getText().isBlank()||email.getText().isBlank()){error("Coach name and email are required.");return null;}
        if(current==null&&password.getText().length()<6){error("Password must be at least 6 characters.");return null;}
        return new CoachForm(name.getText().trim(),email.getText().trim(),password.getText(),phone.getText().trim(),
                specialization.getText().trim(),qualification.getText().trim(),teamValue(team),status.getValue());
    }

    private void editPayment() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Fee / Payment");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(14));

        List<Playermodel> clubPlayers = players.getPlayersForClub(clubId(), clubName());
        ComboBox<Playermodel> player = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(clubPlayers));
        player.setPromptText("Select player"); player.setPrefWidth(330);
        player.setConverter(new StringConverter<>() {
            @Override public String toString(Playermodel value) { return value == null ? "" : safe(value.getPlayer()); }
            @Override public Playermodel fromString(String value) { return null; }
        });
        ComboBox<String> feeType = combo(List.of("Membership", "Registration", "Monthly", "Tournament", "Training", "Kit"), "Membership");
        TextField amount = field("0");
        ComboBox<String> status = combo(List.of("Paid", "Pending", "Cancelled"), "Paid");
        ComboBox<String> paymentMode = combo(List.of("Cash", "UPI", "Card", "Net Banking"), "Cash");
        Node[] controls = { player, feeType, amount, status, paymentMode };
        String[] labels = { "Player name", "Fee type", "Amount", "Status", "Payment mode" };
        for (int i = 0; i < labels.length; i++) { grid.add(new Label(labels[i]), 0, i); grid.add(controls[i], 1, i); }
        dialog.getDialogPane().setContent(grid);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != save) return;
        if (player.getValue() == null) { error("Select a player from this club."); return; }

        Payment p = new Payment(); p.setPlayerName(player.getValue().getPlayer()); p.setFeeType(feeType.getValue()); p.setClubName(clubName());
        p.setStatus(status.getValue()); p.setPaymentMode(paymentMode.getValue()); p.setPaymentDate(LocalDate.now());
        p.setReferenceNo("pay_" + System.currentTimeMillis()); try { p.setAmount(new BigDecimal(amount.getText().trim())); } catch(Exception e){ error("Enter a valid amount"); return; }
        saveAsync(() -> payments.save(p), Module.FEES, "Fee record saved");
    }

    private void editMatch() {
        List<Team> clubTeams = teams.findForClub(clubId(), clubName());
        if (clubTeams.isEmpty()) { error("Create a club team before adding a match."); return; }
        Dialog<ButtonType> dialog = new Dialog<>(); dialog.setTitle("Add Club Football Match");
        ButtonType save = new ButtonType("Save Match", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        ComboBox<Team> home = new ComboBox<>(); home.getItems().addAll(clubTeams); home.setPromptText("Home team");
        ComboBox<Team> away = new ComboBox<>(); away.getItems().addAll(clubTeams); away.setPromptText("Away team");
        home.valueProperty().addListener((observable, oldTeam, selectedTeam) -> {
            away.getItems().setAll(clubTeams.stream()
                    .filter(team -> selectedTeam == null
                            || CategoryUtil.matches(selectedTeam.getCategory(), team.getCategory()))
                    .filter(team -> selectedTeam == null
                            || !same(selectedTeam.getTeamName(), team.getTeamName()))
                    .toList());
            away.setValue(null);
        });
        DatePicker date = new DatePicker(LocalDate.now().plusDays(1));
        TextField kickOff = field("16:00"); TextField venue = field(club == null ? "" : safe(club.getGroundName()));
        ComboBox<String> status = combo(List.of("SCHEDULED", "LIVE", "COMPLETED", "POSTPONED", "CANCELLED"), "SCHEDULED");
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(12));
        Node[] controls = { home, away, date, kickOff, venue, status };
        String[] labels = { "Home team", "Away team", "Match date", "Kick-off (HH:mm)", "Venue", "Status" };
        for (int i = 0; i < labels.length; i++) { grid.add(new Label(labels[i]), 0, i); grid.add(controls[i], 1, i); }
        dialog.getDialogPane().setContent(grid);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != save) return;
        if (home.getValue() == null || away.getValue() == null || date.getValue() == null || venue.getText().isBlank()) {
            error("Select both teams, date and venue."); return;
        }
        if (home.getValue().getTeamName().equalsIgnoreCase(away.getValue().getTeamName())) {
            error("Home and away teams must be different."); return;
        }
        java.time.LocalTime time;
        try { time = java.time.LocalTime.parse(kickOff.getText().trim()); }
        catch (Exception e) { error("Enter kick-off time as HH:mm, for example 16:00."); return; }
        Match m = new Match(); m.setTeamAName(home.getValue().getTeamName()); m.setTeamBName(away.getValue().getTeamName());
        m.setHomeClubName(clubName()); m.setAwayClubName(clubName());
        m.setCategory(home.getValue().getCategory()); m.setVenueName(venue.getText().trim()); m.setStatus(status.getValue());
        m.setMatchDate(LocalDateTime.of(date.getValue(), time)); m.setClubId(clubId()); m.setClubName(clubName());
        m.setCreatedByRole("CLUB_ADMIN"); m.setFormat("Football");
        saveAsync(() -> matches.save(m), Module.TOURNAMENTS, "Football match saved");
    }

    private void editOperation(String collection, ClubOperation current, Module returnTo) {
        Map<String,String> v = form(collection.substring(0, collection.length()-1), List.of("Title / Member","Category","Status","Date","Amount","Details"),
                List.of(current == null ? "" : safe(current.getTitle()), current == null ? "" : safe(current.getCategory()),
                        current == null ? "Active" : safe(current.getStatus()), current == null ? LocalDate.now().toString() : safe(current.getDate()),
                        current == null ? "0" : current.getAmount().toPlainString(), current == null ? "" : safe(current.getDetails())));
        if (v == null) return; ClubOperation item = current == null ? new ClubOperation() : current;
        item.setClubId(clubId()); item.setClubName(clubName()); item.setTitle(v.get("Title / Member")); item.setCategory(v.get("Category"));
        item.setStatus(v.get("Status")); item.setDate(v.get("Date")); item.setDetails(v.get("Details"));
        try { item.setAmount(new BigDecimal(v.get("Amount"))); } catch(Exception e){ error("Enter a valid amount"); return; }
        saveAsync(() -> operations.save(collection, item), returnTo, collection.substring(0, collection.length()-1) + " saved");
    }

    private void editClub(Module returnTo) {
        if (club == null) { error("Club profile is not linked to this login."); return; }
        Map<String,String> v = form("Full Club Profile", List.of("Club name","Email","Phone","City","Address","Founded year","Ground name","Ground address","Ground capacity","Description"),
                List.of(safe(club.getClubName()),safe(club.getEmail()),safe(club.getPhone()),safe(club.getCity()),safe(club.getLocation()),safe(club.getFoundedYear()),safe(club.getGroundName()),safe(club.getGroundAddress()),String.valueOf(club.getGroundCapacity()),safe(club.getDescription())));
        if (v == null) return; String originalName = club.getClubName(); club.setClubName(v.get("Club name")); club.setEmail(v.get("Email")); club.setPhone(v.get("Phone")); club.setCity(v.get("City")); club.setLocation(v.get("Address"));
        club.setFoundedYear(v.get("Founded year")); club.setGroundName(v.get("Ground name")); club.setGroundAddress(v.get("Ground address")); club.setDescription(v.get("Description"));
        try { club.setGroundCapacity(Integer.parseInt(v.get("Ground capacity"))); } catch(Exception ignored) { }
        saveAsync(() -> new ClubDAO().saveClub(club, originalName), returnTo, "Club profile updated");
    }

    private VBox membershipSection(List<Membership> list) {
        FlowPane planCards = cardsPane();
        FlowPane studentCards = cardsPane();
        Label studentsTitle = new Label("Select a plan to view its players");
        studentsTitle.getStyleClass().add("section-title");
        for (MembershipPlan plan : availablePlans) {
            long count = list.stream().filter(membership -> matchesPlan(membership, plan)).count();
            VBox card = planCard(plan, count);
            card.setOnMouseClicked(event -> {
                studentsTitle.setText(plan.getName() + " Players (" + count + ")");
                paintMembershipStudents(studentCards, list, plan);
                planCards.getChildren().forEach(node -> node.getStyleClass().remove("subscription-plan-selected"));
                card.getStyleClass().add("subscription-plan-selected");
            });
            planCards.getChildren().add(card);
        }
        return new VBox(18,
                new HBox(10,
                        action("Add New Plan", () -> editMembershipPlan(null), true),
                        action("Add Player Membership", () -> editMembership(null), false)),
                section("Subscription Plans", "Click a plan to see players subscribed under it", planCards),
                section("Plan Members", "Player subscriptions for the selected plan", studentsTitle, studentCards));
    }

    private VBox planCard(MembershipPlan plan, long members) {
        Label name = new Label(plan.getName()); name.getStyleClass().add("subscription-plan-name");
        Label duration = new Label(plan.getDurationMonths() + (plan.getDurationMonths() == 1 ? " MONTH" : " MONTHS"));
        duration.getStyleClass().add("subscription-plan-duration");
        Label fee = new Label(money(plan.getFee())); fee.getStyleClass().add("subscription-plan-fee");
        Label memberCount = new Label(members + " players"); memberCount.getStyleClass().add("status-pill");
        Button edit = action("Edit Plan", () -> editMembershipPlan(plan), false);
        edit.setOnMouseClicked(event -> event.consume());
        VBox card = new VBox(12, duration, name, fee, new Label(safe(plan.getDescription())), memberCount, edit);
        card.getStyleClass().add("subscription-plan-card");
        return card;
    }

    private void paintMembershipStudents(FlowPane cards, List<Membership> clubMemberships, MembershipPlan plan) {
        cards.getChildren().clear();
        clubMemberships.stream().filter(membership -> matchesPlan(membership, plan)).forEach(membership ->
                cards.getChildren().add(entityCard(safe(membership.getPlayerName()), safe(membership.getPlanType()),
                        safe(membership.getStartDate()) + "  →  " + safe(membership.getEndDate()),
                        safe(membership.getStatus()) + "  |  " + money(membership.getFee()),
                        new HBox(8, action("Edit", () -> editMembership(membership), true),
                                action("Renew", () -> renewMembership(membership), false)))));
        if (cards.getChildren().isEmpty()) cards.getChildren().add(new Label("No players subscribed to this plan."));
    }

    private boolean matchesPlan(Membership membership, MembershipPlan plan) {
        return (membership.getPlanId() != null && membership.getPlanId().equals(plan.getPlanId()))
                || (membership.getPlanType() != null && membership.getPlanType().equalsIgnoreCase(plan.getName()));
    }

    private void editMembershipPlan(MembershipPlan current) {
        Map<String,String> values = form(current == null ? "Add Subscription Plan" : "Edit Subscription Plan",
                List.of("Plan name", "Duration months", "Fee", "Description", "Status"),
                List.of(current == null ? "" : safe(current.getName()), current == null ? "1" : String.valueOf(current.getDurationMonths()),
                        current == null ? "0" : current.getFee().toPlainString(), current == null ? "" : safe(current.getDescription()),
                        current == null ? "Active" : safe(current.getStatus())));
        if (values == null) return;
        MembershipPlan plan = current == null ? new MembershipPlan() : current;
        try {
            plan.setDurationMonths(Integer.parseInt(values.get("Duration months")));
            plan.setFee(new BigDecimal(values.get("Fee")));
        } catch (Exception e) { error("Duration and fee must be valid numbers."); return; }
        plan.setClubId(clubId()); plan.setClubName(clubName()); plan.setName(values.get("Plan name"));
        plan.setDescription(values.get("Description")); plan.setStatus(values.get("Status"));
        saveAsync(() -> membershipPlanDAO.save(plan), Module.FEES, "Subscription plan saved");
    }

    private void editMembership(Membership current) {
        Membership edited = membershipDialog(current);
        if (edited == null) return;
        saveAsync(() -> {
            if (!memberships.save(edited)) return false;
            Payment payment = paymentForMembership(edited);
            return payments.save(payment);
        }, Module.FEES, "Membership and fee saved");
    }

    private Payment paymentForMembership(Membership membership) {
        Payment payment = new Payment();
        payment.setPlayerName(membership.getPlayerName());
        payment.setFeeType("Membership");
        payment.setClubName(clubName());
        payment.setAmount(membership.getFee());
        payment.setStatus("Pending".equalsIgnoreCase(membership.getStatus()) ? "Pending" : "Paid");
        payment.setPaymentMode("UPI");
        payment.setPaymentDate(LocalDate.now());
        payment.setReferenceNo("membership_fee_" + membership.getMembershipId());
        return payment;
    }

    private void renewMembership(Membership membership) {
        LocalDate start = LocalDate.now();
        membership.setStartDate(start.toString());
        membership.setEndDate(start.plusMonths(Math.max(1, membership.getDurationMonths())).toString());
        membership.setStatus("Active");
        saveAsync(() -> memberships.save(membership), Module.FEES, "Membership renewed");
    }

    private PlayerSubscriptionForm playerSubscriptionForm(Playermodel current) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(current == null ? "Add Player & Membership" : "Edit Player & Membership");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(14));
        TextField name = field(current == null ? "" : current.getPlayer());
        TextField username = field(current == null ? "" : current.getUsername());
        TextField email = field(current == null ? "" : current.getEmail());
        PasswordField password = new PasswordField(); password.setPromptText(current == null ? "Minimum 6 characters" : "Login password cannot be changed here"); password.setPrefWidth(330); password.setDisable(current != null);
        TextField age = field(current == null ? "" : current.getAge());
        TextField gender = field(current == null ? "" : current.getGender());
        ComboBox<String> team = teamCombo(current == null ? "" : current.getTeam());
        ComboBox<String> status = combo(List.of("Active", "Inactive", "Pending"), current == null ? "Active" : current.getStatus());
        ComboBox<String> plan = combo(membershipPlans(), current == null ? "1 Month" : current.getMembershipType());
        DatePicker startDate = new DatePicker(parseDate(current == null ? null : current.getMembershipStartDate(), LocalDate.now()));
        TextField fee = field(planFee(plan.getValue()).toPlainString());
        plan.valueProperty().addListener((observable, oldPlan, selectedPlan) -> {
            if (selectedPlan != null) fee.setText(planFee(selectedPlan).toPlainString());
        });
        Node[] controls = { name, username, email, password, age, gender, team, status, plan, startDate, fee };
        String[] labels = { "Full name", "Username", "Email / Login ID", "Password", "Age / DOB", "Gender", "Team", "Player status",
                "Membership plan", "Membership start", "Membership fee" };
        for (int i = 0; i < labels.length; i++) { grid.add(new Label(labels[i]), 0, i); grid.add(controls[i], 1, i); }
        dialog.getDialogPane().setContent(grid);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != save) return null;
        if (name.getText().isBlank() || email.getText().isBlank()) { error("Player name and email are required."); return null; }
        if (current == null && password.getText().length() < 6) { error("Password must be at least 6 characters."); return null; }
        BigDecimal amount;
        try { amount = new BigDecimal(fee.getText().trim()); } catch (Exception e) { error("Enter a valid membership fee."); return null; }
        return new PlayerSubscriptionForm(name.getText().trim(), username.getText().trim(), email.getText().trim(), password.getText(),
                age.getText().trim(), gender.getText().trim(), teamValue(team), status.getValue(), plan.getValue(),
                startDate.getValue() == null ? LocalDate.now() : startDate.getValue(), amount);
    }

    private Membership membershipDialog(Membership current) {
        Dialog<ButtonType> dialog = new Dialog<>(); dialog.setTitle(current == null ? "Add Membership" : "Edit Membership");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE); dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(10); grid.setPadding(new Insets(14));
        List<Playermodel> clubPlayers = new ArrayList<>(players.getPlayersForClub(clubId(), clubName()));
        if (current != null && clubPlayers.stream().noneMatch(player -> samePlayer(player, current))) {
            Playermodel existingPlayer = new Playermodel();
            existingPlayer.setPlayer(current.getPlayerName());
            existingPlayer.setEmail(current.getPlayerId());
            clubPlayers.add(existingPlayer);
        }
        ComboBox<Playermodel> playerName = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(clubPlayers));
        playerName.setPrefWidth(330);
        playerName.setConverter(new StringConverter<>() {
            @Override public String toString(Playermodel player) { return player == null ? "" : safe(player.getPlayer()); }
            @Override public Playermodel fromString(String value) { return null; }
        });
        TextField playerId = field(current == null ? "" : current.getPlayerId());
        playerId.setEditable(false);
        playerName.valueProperty().addListener((observable, oldPlayer, selectedPlayer) -> {
            if (selectedPlayer != null) playerId.setText(firstNonBlank(selectedPlayer.getFirebaseUid(), selectedPlayer.getEmail(),
                    selectedPlayer.getUsername(), selectedPlayer.getPlayer()));
        });
        clubPlayers.stream().filter(player -> samePlayer(player, current)).findFirst().ifPresent(playerName::setValue);
        ComboBox<String> plan = combo(membershipPlans(), current == null ? "1 Month" : current.getPlanType());
        DatePicker start = new DatePicker(parseDate(current == null ? null : current.getStartDate(), LocalDate.now()));
        TextField fee = field(current == null ? planFee(plan.getValue()).toPlainString() : current.getFee().toPlainString());
        plan.valueProperty().addListener((observable, oldPlan, selectedPlan) -> {
            if (selectedPlan != null) fee.setText(planFee(selectedPlan).toPlainString());
        });
        ComboBox<String> status = combo(List.of("Active", "Expired", "Pending", "Cancelled"), current == null ? "Active" : current.getStatus());
        Node[] controls = { playerName, playerId, plan, start, fee, status };
        String[] labels = { "Player name", "Player ID / Email", "Plan", "Start date", "Fee", "Status" };
        for (int i=0;i<labels.length;i++){grid.add(new Label(labels[i]),0,i);grid.add(controls[i],1,i);} dialog.getDialogPane().setContent(grid);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != save) return null;
        if (playerName.getValue() == null || playerId.getText().isBlank()) { error("Select a player with a valid ID/email."); return null; }
        BigDecimal amount; try { amount=new BigDecimal(fee.getText().trim()); } catch(Exception e){error("Enter a valid fee.");return null;}
        Membership membership = current == null ? new Membership() : current;
        membership.setClubId(clubId()); membership.setClubName(clubName()); membership.setPlayerName(playerName.getValue().getPlayer().trim());
        membership.setPlayerId(playerId.getText().trim()); membership.setPlanType(plan.getValue()); membership.setPlanId(planId(plan.getValue())); membership.setDurationMonths(duration(plan.getValue()));
        LocalDate startValue = start.getValue() == null ? LocalDate.now() : start.getValue(); membership.setStartDate(startValue.toString());
        membership.setEndDate(startValue.plusMonths(duration(plan.getValue())).toString()); membership.setFee(amount); membership.setStatus(status.getValue());
        return membership;
    }

    private boolean samePlayer(Playermodel player, Membership membership) {
        if (player == null || membership == null) return false;
        String playerId = firstNonBlank(player.getFirebaseUid(), player.getEmail(), player.getUsername(), player.getPlayer());
        return playerId.equalsIgnoreCase(safe(membership.getPlayerId()))
                || safe(player.getPlayer()).equalsIgnoreCase(safe(membership.getPlayerName()));
    }

    private boolean same(String first, String second) {
        return first != null && second != null && !first.isBlank()
                && first.trim().equalsIgnoreCase(second.trim());
    }

    private Membership membershipFor(Playermodel player, String plan, LocalDate start, BigDecimal fee) {
        Membership membership = new Membership();
        membership.setClubId(clubId()); membership.setClubName(clubName()); membership.setPlayerName(player.getPlayer());
        membership.setPlayerId(firstNonBlank(player.getFirebaseUid(), player.getEmail(), player.getUsername(), player.getPlayer()));
        membership.setPlanType(plan); membership.setPlanId(planId(plan)); membership.setDurationMonths(duration(plan)); membership.setStartDate(start.toString());
        membership.setEndDate(start.plusMonths(duration(plan)).toString()); membership.setFee(fee); membership.setStatus("Active");
        return membership;
    }

    private List<String> membershipPlans() { List<String> names=availablePlans.stream().filter(p->!"Inactive".equalsIgnoreCase(p.getStatus())).map(MembershipPlan::getName).toList(); return names.isEmpty()?List.of("1 Month","3 Months","6 Months","Yearly"):names; }
    private BigDecimal planFee(String plan) { return availablePlans.stream().filter(p -> p.getName().equalsIgnoreCase(plan)).map(MembershipPlan::getFee).findFirst().orElse(BigDecimal.ZERO); }
    private int duration(String plan) { return availablePlans.stream().filter(p->p.getName().equalsIgnoreCase(plan)).map(MembershipPlan::getDurationMonths).findFirst().orElseGet(() -> switch(plan==null?"":plan){case "3 Months"->3;case "6 Months"->6;case "Yearly"->12;default->1;}); }
    private String planId(String plan) { return availablePlans.stream().filter(p->p.getName().equalsIgnoreCase(plan)).map(MembershipPlan::getPlanId).findFirst().orElse(""); }
    private ComboBox<String> teamCombo(String selected) {
        ComboBox<String> combo = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(TEAM_CATEGORIES));
        combo.setPrefWidth(330);
        if (selected != null && !selected.isBlank() && !combo.getItems().contains(selected)) {
            combo.getItems().add(selected);
        }
        if (selected != null && !selected.isBlank()) combo.setValue(selected);
        else combo.setPromptText("Select team");
        return combo;
    }
    private String teamValue(ComboBox<String> combo) { return combo.getValue() == null || "No teams available".equals(combo.getValue()) ? "" : combo.getValue(); }

    private TextField field(String value) { TextField field = new TextField(value == null || "Not set".equals(value) ? "" : value); field.setPrefWidth(330); return field; }
    private ComboBox<String> combo(List<String> values, String selected) { ComboBox<String> combo = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(values)); combo.setValue(values.contains(selected) ? selected : values.get(0)); combo.setPrefWidth(330); return combo; }
    private LocalDate parseDate(String value, LocalDate fallback) { try { return value == null || value.isBlank() ? fallback : LocalDate.parse(value); } catch(Exception e) { return fallback; } }
    private String firstNonBlank(String... values) { for(String value:values) if(value!=null&&!value.isBlank()) return value; return "unknown"; }

    private VBox operationSection(String collection, List<ClubOperation> list, Module returnTo) {
        FlowPane cards = cardsPane();
        list.forEach(item -> cards.getChildren().add(entityCard(item.getTitle(), safe(item.getCategory()), safe(item.getDetails()),
                safe(item.getStatus()) + (item.getAmount().signum() == 0 ? "" : "  |  " + money(item.getAmount())),
                new HBox(8, action("Edit", () -> editOperation(collection, item, returnTo), true),
                        action("Delete", () -> deleteOperation(collection, item, returnTo), false)))));
        return new VBox(14, action("Add " + collection.substring(0, collection.length()-1), () -> editOperation(collection, null, returnTo), true),
                emptyOr(cards, list, "No " + collection.toLowerCase() + " found"));
    }

    private void deleteOperation(String collection, ClubOperation item, Module returnTo) {
        if (!confirm("Delete " + item.getTitle() + "?")) return;
        saveAsync(() -> operations.delete(collection, item.getId()), returnTo, "Record deleted");
    }

    private VBox clubProfileCard() {
        return section("Club Profile", club == null ? "Club approval/profile is pending" : safe(club.getAffiliationStatus()),
                new Label(club == null ? "No linked club profile" : safe(club.getClubName()) + "  •  " + safe(club.getCity()) + "  •  " + safe(club.getEmail()) + "  •  Ground: " + safe(club.getGroundName())));
    }
    private Node previewPlayers(List<Playermodel> list) { VBox box = new VBox(7); list.stream().limit(4).forEach(p -> box.getChildren().add(new Label("Player  •  " + p.getPlayer() + "  •  " + safe(p.getTeam())))); return box; }
    private Node previewCoaches(List<Coach> list) { VBox box = new VBox(7); list.stream().limit(4).forEach(c -> box.getChildren().add(new Label("Coach  •  " + c.getCoach() + "  •  " + safe(c.getSpecialization())))); return box; }
    private void playerProfile(Playermodel p) { profile("Player Profile", List.of("Name: "+safe(p.getPlayer()),"Username: "+safe(p.getUsername()),"Email: "+safe(p.getEmail()),"Age/DOB: "+safe(p.getAge()),"Gender: "+safe(p.getGender()),"Club: "+clubName(),"Team: "+safe(p.getTeam()),"Status: "+safe(p.getStatus()),"Membership: "+safe(p.getMembershipType()),"Membership start: "+safe(p.getMembershipStartDate()),"Membership end: "+safe(p.getMembershipEndDate()),"Membership status: "+safe(p.getMembershipStatus()))); }
    private void coachProfile(Coach c) { profile("Coach Profile", List.of("Name: "+safe(c.getCoach()),"Email: "+safe(c.getEmail()),"Phone: "+safe(c.getPhone()),"Specialization: "+safe(c.getSpecialization()),"Qualification: "+safe(c.getCertification()),"Experience: "+c.getExperienceYears()+" years","Club: "+clubName(),"Team: "+safe(c.getTeam()),"Status: "+safe(c.getStatus()))); }

    private <T> void load(Supplier<T> supplier, java.util.function.Consumer<T> render) {
        loader.setVisible(true); body.getChildren().setAll(loader);
        CompletableFuture.supplyAsync(supplier).whenComplete((data, err) -> Platform.runLater(() -> {
            loader.setVisible(false); if (err != null) { error("Could not load club data: " + err.getMessage()); show(page("Something went wrong", "Please retry this module.")); }
            else render.accept(data);
        }));
    }
    private void saveAsync(Supplier<Boolean> save, Module returnTo, String success) {
        loader.setVisible(true); loader.setManaged(true); if (!body.getChildren().contains(loader)) body.getChildren().add(loader);
        CompletableFuture.supplyAsync(save).whenComplete((ok, err) -> Platform.runLater(() -> {
            loader.setVisible(false); loader.setManaged(false);
            if (err != null || !Boolean.TRUE.equals(ok)) error("Save failed. Please verify the data and Firebase connection.");
            else { info(success); ClubAdminRoutes.open(route(returnTo)); }
        }));
    }

    private VBox page(String title, String subtitle, Node... nodes) {
        Label h = new Label(title); h.getStyleClass().add("page-title"); Label s = new Label(subtitle); s.getStyleClass().add("page-subtitle");
        VBox page = new VBox(20, new VBox(4,h,s)); page.getChildren().addAll(nodes); page.getStyleClass().add("dashboard-content"); return page;
    }
    private void show(VBox content) { ScrollPane scroll = new ScrollPane(content); scroll.setFitToWidth(true); scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); body.getChildren().setAll(scroll, loader); loader.setVisible(false); loader.setManaged(false); }
    private VBox section(String title, String subtitle, Node... nodes) { Label h=new Label(title);h.getStyleClass().add("section-title");Label s=new Label(subtitle);s.getStyleClass().add("muted-text");VBox box=new VBox(12,h,s);box.getChildren().addAll(nodes);box.getStyleClass().add("section-card");return box; }
    private VBox entityCard(String title, String subtitle, String line1, String line2, Node actions) { Label h=new Label(safe(title));h.getStyleClass().add("entity-card-title");Label s=new Label(safe(subtitle));s.getStyleClass().add("entity-card-subtitle");Label a=new Label(safe(line1));a.setWrapText(true);Label b=new Label(safe(line2));b.getStyleClass().add("status-pill");VBox card=new VBox(10,h,s,a,b);if(actions!=null)card.getChildren().add(actions);card.getStyleClass().add("entity-card");return card; }
    private FlowPane cardsPane() { FlowPane p=new FlowPane(14,14);p.setPrefWrapLength(980);return p; }
    private Node emptyOr(Node content, List<?> list, String text) { if(!list.isEmpty())return content;Label l=new Label(text);l.getStyleClass().add("empty-state");return l; }
    private Tab tab(String title, Node content) { Tab tab=new Tab(title,content);tab.setClosable(false);return tab; }
    private StatCard stat(String icon,String title,Object value,String accent){StatCard c=new StatCard(icon,title,accent);c.setValue(String.valueOf(value));return c;}
    private Button action(String text,Runnable run,boolean primary){Button b=new Button(text);b.getStyleClass().add(primary?"primary-button":"secondary-button");b.setOnAction(e->run.run());return b;}
    private TextField search(String prompt){TextField f=new TextField();f.setPromptText(prompt);f.getStyleClass().add("search-field");return f;}
    private BigDecimal sumPayments(List<Payment> list,boolean paid){return list.stream().filter(p->paid=="PAID".equalsIgnoreCase(p.getStatus())).map(Payment::getAmount).filter(x->x!=null).reduce(BigDecimal.ZERO,BigDecimal::add);}
    private String money(BigDecimal value){return NumberFormat.getCurrencyInstance(new Locale("en","IN")).format(value==null?BigDecimal.ZERO:value);}
    private String clubId(){return session.clubId();}
    private String clubName(){return club==null?(session.clubId().isBlank()?session.name():session.clubId()):club.getClubName();}
    private String safe(String text){return text==null||text.isBlank()?"Not set":text;}

    private String blankIfMissing(String text){return text==null||text.isBlank()?"":text;}
    private VBox profileField(String label, String value){Label a=new Label(label.toUpperCase());a.getStyleClass().add("profile-field-label");Label b=new Label(value);b.setWrapText(true);b.getStyleClass().add("profile-field-value");VBox box=new VBox(4,a,b);box.getStyleClass().add("profile-field");return box;}
    private String initials(String name){String[] words=safe(name).trim().split("\\s+");return words.length==1?words[0].substring(0,Math.min(2,words[0].length())).toUpperCase():(words[0].substring(0,1)+words[words.length-1].substring(0,1)).toUpperCase();}
    private String route(Module m){return switch(m){case DASHBOARD->ClubAdminRoutes.DASHBOARD;case PLAYERS->ClubAdminRoutes.PLAYERS;case TEAMS->ClubAdminRoutes.TEAMS;case COACHES->ClubAdminRoutes.COACHES;case FEES->ClubAdminRoutes.FEES;case TOURNAMENTS->ClubAdminRoutes.TOURNAMENTS;case OPERATIONS->ClubAdminRoutes.OPERATIONS;case NOTIFICATIONS->ClubAdminRoutes.NOTIFICATIONS;case PROFILE->ClubAdminRoutes.PROFILE;};}

    private Map<String,String> form(String title,List<String> labels,List<String> values){Dialog<ButtonType>d=new Dialog<>();d.setTitle(title);ButtonType save=new ButtonType("Save",ButtonBar.ButtonData.OK_DONE);d.getDialogPane().getButtonTypes().addAll(save,ButtonType.CANCEL);GridPane g=new GridPane();g.setHgap(12);g.setVgap(10);g.setPadding(new Insets(12));List<TextField> fields=new ArrayList<>();for(int i=0;i<labels.size();i++){TextField f=new TextField(values.get(i));f.setPrefWidth(340);fields.add(f);g.add(new Label(labels.get(i)),0,i);g.add(f,1,i);}d.getDialogPane().setContent(g);Optional<ButtonType>result=d.showAndWait();if(result.isEmpty()||result.get()!=save)return null;java.util.LinkedHashMap<String,String>map=new java.util.LinkedHashMap<>();for(int i=0;i<labels.size();i++)map.put(labels.get(i),fields.get(i).getText().trim());return map;}
    private void profile(String title,List<String> rows){Dialog<ButtonType>d=new Dialog<>();d.setTitle(title);d.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);VBox box=new VBox(10);box.setPadding(new Insets(18));rows.forEach(r->box.getChildren().add(new Label(r)));d.getDialogPane().setContent(box);d.showAndWait();}
    private void error(String text){new Alert(Alert.AlertType.ERROR,text,ButtonType.OK).showAndWait();}
    private void info(String text){new Alert(Alert.AlertType.INFORMATION,text,ButtonType.OK).showAndWait();}
    private boolean confirm(String text){return new Alert(Alert.AlertType.CONFIRMATION,text,ButtonType.YES,ButtonType.NO).showAndWait().orElse(ButtonType.NO)==ButtonType.YES;}

    private record PlayerSubscriptionForm(String name,String username,String email,String password,String age,String gender,String team,
            String status,String plan,LocalDate startDate,BigDecimal fee) { }
    private record CoachForm(String name,String email,String password,String phone,String specialization,String qualification,String team,String status) { }
    private record DashboardData(List<Playermodel> players,List<Team> teams,List<Coach> coaches,List<ClubOperation> grounds,
            List<Membership> members,BigDecimal revenue,BigDecimal pending,BigDecimal expenses) { }
}
