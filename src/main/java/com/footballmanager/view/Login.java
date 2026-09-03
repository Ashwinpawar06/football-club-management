package com.footballmanager.view;

import com.footballmanager.model.Role;
import com.footballmanager.service.AuthService;
import com.footballmanager.service.AuthService.AuthResult;
import com.footballmanager.util.NavigationManager;
import com.footballmanager.util.AssociationRoutes;
import com.footballmanager.util.ClubAdminRoutes;
import com.footballmanager.util.SessionManager;
import com.footballmanager.view.AssociationModuleView.Module;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ParallelTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.geometry.Insets;

import java.util.Objects;
import java.util.List;

public class Login extends Application {

    public static Scene loginScene;
    public static Stage loginStage;

    @Override
    public void start(Stage stage) {

        loginStage = stage;
        NavigationManager.getInstance().initialize(stage);

        Label title = new Label("Welcome back");
        title.setStyle(
                "-fx-font-size:42px;-fx-font-weight:bold;-fx-text-fill:#252733;");

        Label subtitle = new Label("Login to continue your sports journey");
        subtitle.setStyle("-fx-font-size:17px;-fx-text-fill:#636675;");

        Label roleLabel = new Label("SIGN IN AS");
        roleLabel.setStyle("-fx-font-size:13px;-fx-font-weight:bold;-fx-text-fill:#2D303B;");

        MenuButton menu = new MenuButton("Select Role");

        MenuItem sportsAssociationAdmin = new MenuItem("Sports Association Admin");

        MenuItem clubAdmin = new MenuItem("Club Admin");

        MenuItem coach = new MenuItem("Coach");

        MenuItem player = new MenuItem("Player");

        menu.getItems().addAll(
                sportsAssociationAdmin,
                clubAdmin,
                coach,
                player);

        sportsAssociationAdmin.setOnAction(e -> {

            menu.setText("Sports Association Admin");

        });

        clubAdmin.setOnAction(e -> {

            menu.setText("Club Admin");

        });

        coach.setOnAction(e -> {

            menu.setText("Coach");

        });

        player.setOnAction(e -> {

            menu.setText("Player");

        });

        TextField usernameField = new TextField();

        usernameField.setPromptText("Email or Username");

        usernameField.setPrefSize(460, 64);
        usernameField.setMaxSize(460, 64);

        PasswordField passwordField = new PasswordField();

        passwordField.setPromptText("Password");

        passwordField.setPrefSize(460, 64);
        passwordField.setMaxSize(460, 64);

        Button loginButton = new Button("Login");

        loginButton.setPrefWidth(460);
        loginButton.setPrefHeight(66);

        Button signUpButton = new Button("Sign Up");

        menu.setPrefSize(460, 64);
        menu.setMaxSize(460, 64);
        menu.setStyle("-fx-background-color:#FFFDFC;-fx-border-color:#E8D8C8;-fx-border-radius:13;-fx-background-radius:13;-fx-text-fill:#292C36;-fx-font-size:16px;-fx-padding:0 14;");
        usernameField.setStyle("-fx-background-color:#FFFDFC;-fx-border-color:#E8D8C8;-fx-border-radius:13;-fx-background-radius:13;-fx-prompt-text-fill:#96919A;-fx-text-fill:#292C36;-fx-font-size:16px;-fx-padding:0 15;");
        passwordField.setStyle("-fx-background-color:#FFFDFC;-fx-border-color:#E8D8C8;-fx-border-radius:13;-fx-background-radius:13;-fx-prompt-text-fill:#96919A;-fx-text-fill:#292C36;-fx-font-size:16px;-fx-padding:0 15;");
        loginButton.setText("→  Login");
        loginButton.setStyle("-fx-background-color:linear-gradient(to right, #EE7909, #F08A14);-fx-text-fill:#FFFFFF;-fx-font-size:18px;-fx-font-weight:bold;-fx-background-radius:13;-fx-cursor:hand;-fx-effect:dropshadow(gaussian, rgba(222,112,0,0.25), 12, 0.2, 0, 4);");
        signUpButton.setStyle("-fx-background-color:transparent;-fx-text-fill:#E97808;-fx-font-size:16px;-fx-font-weight:bold;-fx-underline:true;-fx-cursor:hand;");

        Label lb = new Label("New to the platform?");

        lb.setStyle(
                "-fx-font-size:14px;-fx-text-fill:#363945;");

        Label messageLabel = new Label();

        messageLabel.setStyle(
                "-fx-text-fill:#C2414C;-fx-font-size:12px;");

        ////////////////////////////////////////////////////////////////////////
        /// AUTHENTICATION SERVICE

        AuthService authService = new AuthService();

        ////////////////////////////////////////////////////////////////////////
        /// SIGN UP BUTTON

        signUpButton.setOnAction(e -> {

            SignUp signUp = new SignUp();

            com.footballmanager.util.NavigationManager.getInstance().navigate(
                    signUp.getSignUpScene());

        });

        ////////////////////////////////////////////////////////////////////////
        /// LOGIN AUTHENTICATION

        loginButton.setOnAction(e -> {

            String selectedRole = menu.getText();

            String email = usernameField.getText().trim();

            String password = passwordField.getText();

            ////////////////////////////////////////////////////////////////////
            /// VALIDATE ROLE

            if (selectedRole.equals("Select Role")) {

                messageLabel.setText(
                        "Please select a role");

                return;
            }

            ////////////////////////////////////////////////////////////////////
            /// VALIDATE EMAIL AND PASSWORD

            if (email.isEmpty() || password.isEmpty()) {

                messageLabel.setText(
                        "Please enter email and password");

                return;
            }

            loginButton.setDisable(true);
            messageLabel.setText("");
            Role requestedRole = Role.fromString(selectedRole);
            authService.signIn(email, password, requestedRole)
                    .whenComplete((result, error) -> Platform.runLater(() -> {
                        loginButton.setDisable(false);
                        if (error != null) {
                            messageLabel.setText("Login failed. Check your connection and try again.");
                            return;
                        }
                        handleLoginResult(result, messageLabel);
                    }));
        });

        Label emailLabel = new Label("EMAIL ADDRESS");
        emailLabel.setStyle("-fx-font-size:13px;-fx-font-weight:bold;-fx-text-fill:#2D303B;");
        Label passwordLabel = new Label("PASSWORD");
        passwordLabel.setStyle("-fx-font-size:13px;-fx-font-weight:bold;-fx-text-fill:#2D303B;");

        Label cardMark = new Label("⚽");
        cardMark.setPrefSize(68, 68);
        cardMark.setAlignment(Pos.CENTER);
        cardMark.setStyle("-fx-border-color:#EE7909;-fx-border-radius:34;-fx-background-radius:34;-fx-text-fill:#2B2E37;-fx-font-size:27px;");
        VBox cardBrand = new VBox(12, cardMark, title, subtitle);
        cardBrand.setAlignment(Pos.CENTER);

        CheckBox rememberMe = new CheckBox("Remember me");
        rememberMe.setStyle("-fx-text-fill:#343741;-fx-font-size:14px;-fx-cursor:hand;");
        Label forgotPassword = new Label("Forgot Password?");
        forgotPassword.setStyle("-fx-text-fill:#E97808;-fx-font-size:14px;-fx-font-weight:bold;-fx-cursor:hand;");
        Region optionGap = new Region();
        HBox.setHgrow(optionGap, Priority.ALWAYS);
        HBox optionsRow = new HBox(rememberMe, optionGap, forgotPassword);
        optionsRow.setAlignment(Pos.CENTER_LEFT);

        VBox signUpRow = new VBox(2, lb, signUpButton);
        signUpRow.setAlignment(Pos.CENTER);

        VBox loginBox = new VBox(10,
                cardBrand,
                spacer(10),
                roleLabel, menu,
                spacer(4),
                emailLabel, usernameField,
                spacer(4),
                passwordLabel, passwordField,
                spacer(8), optionsRow,
                loginButton, messageLabel,
                spacer(4), signUpRow);
        loginBox.setPrefSize(610, 760);
        loginBox.setMaxSize(610, 760);
        loginBox.setPadding(new Insets(54, 74, 48, 74));
        loginBox.setStyle("-fx-background-color:rgba(255,255,255,0.94);" +
                "-fx-border-color:rgba(255,255,255,0.80);-fx-border-width:1;" +
                "-fx-border-radius:30;-fx-background-radius:30;" +
                "-fx-effect:dropshadow(gaussian, rgba(51,38,24,0.23), 28, 0.25, 0, 10);");
        loginBox.setAlignment(Pos.CENTER_LEFT);

        Label brandMark = new Label("FC");
        brandMark.setPrefSize(54, 54);
        brandMark.setAlignment(Pos.CENTER);
        brandMark.setStyle("-fx-background-color:#91D84A;-fx-background-radius:27;-fx-text-fill:#07111C;-fx-font-weight:bold;-fx-font-size:17px;");
        Label brand = new Label("ClubFlow");
        brand.setStyle("-fx-text-fill:white;-fx-font-size:20px;-fx-font-weight:bold;");
        HBox brandRow = new HBox(12, brandMark, brand);
        brandRow.setAlignment(Pos.CENTER_LEFT);

        Label heroTitle = new Label("PLAY.\nCOMPETE.\nWIN.");
        heroTitle.setStyle("-fx-text-fill:white;-fx-font-size:43px;-fx-font-weight:bold;-fx-line-spacing:-8px;");
        Label heroText = new Label("Build stronger teams. Track performance.\nManage every moment of your club.");
        heroText.setStyle("-fx-text-fill:rgba(255,255,255,0.76);-fx-font-size:16px;-fx-line-spacing:3px;");
        Label status = new Label("●   CLUB MANAGEMENT, SIMPLIFIED");
        status.setText("CLUB MANAGEMENT, SIMPLIFIED");
        status.setStyle("-fx-text-fill:#A7DE51;-fx-font-size:11px;-fx-font-weight:bold;");
        VBox hero = new VBox(22, brandRow, spacer(85), heroTitle, heroText, spacer(38), status);
        hero.setMaxWidth(500);
        hero.setPadding(new Insets(58, 66, 58, 66));
        hero.setAlignment(Pos.TOP_LEFT);

        StackPane root = new StackPane();

        ImageView img = new ImageView();

        var imageUrl = Login.class.getResource("/asset/images/ChatGPT Image Sep 1, 2026, 11_00_15 AM.png");
        if (imageUrl != null) {
            img.setImage(new Image(Objects.requireNonNull(imageUrl).toExternalForm()));
        } else {
            System.err.println("Missing login background image: /asset/images/ChatGPT Image Sep 1, 2026, 11_00_15 AM.png");
        }

        img.fitWidthProperty().bind(
                root.widthProperty());

        img.fitHeightProperty().bind(
                root.heightProperty());

        img.setPreserveRatio(false);

        StackPane lightOverlay = new StackPane();
        lightOverlay.setStyle("-fx-background-color:rgba(255,251,246,0.52);");
        StackPane.setAlignment(loginBox, Pos.CENTER);
        Label animatedFootball1 = createAnimatedFootball();
        Label animatedFootball2 = createAnimatedFootball();
        Label animatedFootball3 = createAnimatedFootball();
        List<Label> animatedFootballs = List.of(animatedFootball1, animatedFootball2, animatedFootball3);
        root.getChildren().addAll(img, lightOverlay, loginBox,
                animatedFootball1, animatedFootball2, animatedFootball3);

        loginScene = new Scene(
                root,
                1440,
                850);

        NavigationManager.getInstance().registerLoginScene(loginScene);
        ParallelTransition footballIntro = createFootballIntro(animatedFootballs);
        stage.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene == loginScene) {
                Platform.runLater(() -> {
                    footballIntro.stop();
                    animatedFootballs.forEach(football -> football.setVisible(true));
                    footballIntro.playFromStart();
                });
            } else {
                footballIntro.stop();
                animatedFootballs.forEach(football -> football.setVisible(false));
            }
        });
        configureAssociationRoutes();
        configureClubAdminRoutes();
        Scene splashScene = new StartupSplash(() -> NavigationManager.getInstance().showLogin()).getScene();
        NavigationManager.getInstance().navigate(splashScene);

        loginStage.show();

    }

    private Label createAnimatedFootball() {
        Label football = new Label("⚽");
        StackPane.setAlignment(football, Pos.CENTER);
        football.setMouseTransparent(true);
        football.setVisible(false);
        football.setMinSize(54, 54);
        football.setPrefSize(54, 54);
        football.setAlignment(Pos.CENTER);
        football.setStyle("-fx-font-size:38px;-fx-background-color:rgba(255,255,255,0.92);"
                + "-fx-background-radius:27;-fx-border-color:#EE7909;-fx-border-radius:27;"
                + "-fx-effect:dropshadow(gaussian, rgba(0,0,0,0.38), 12, 0.3, 0, 6);");
        return football;
    }

    private ParallelTransition createFootballIntro(List<Label> footballs) {
        ParallelTransition animation = new ParallelTransition(
                footballBounce(footballs.get(0), -1.0, 0.00),
                footballBounce(footballs.get(1), 0.15, 0.16),
                footballBounce(footballs.get(2), 1.0, 0.32));
        animation.setOnFinished(event -> footballs.forEach(football -> football.setVisible(false)));
        return animation;
    }

    private Timeline footballBounce(Label football, double direction, double delay) {
        double far = 350 * direction;
        double middle = 185 * direction;
        double opposite = -230 * direction;
        return new Timeline(
                frame(football, 0.00,    0, -315,    0, 1.00, 1.00, 0.0, Interpolator.LINEAR),
                frame(football, delay,   0, -315,    0, 1.00, 1.00, 0.0, Interpolator.LINEAR),
                frame(football, delay + 0.02, 0, -315, 10 * direction, 1.00, 1.00, 1.0, Interpolator.LINEAR),
                frame(football, 0.95,  far,  315,  300 * direction, 1.10, 0.82, 1.0, Interpolator.EASE_IN),
                frame(football, 1.50, middle, -65,  520 * direction, 1.00, 1.00, 1.0, Interpolator.EASE_OUT),
                frame(football, 2.05, opposite, 315, 760 * direction, 1.10, 0.82, 1.0, Interpolator.EASE_IN),
                frame(football, 2.55, -middle, 35, 950 * direction, 1.00, 1.00, 1.0, Interpolator.EASE_OUT),
                frame(football, 3.10, middle, 315, 1190 * direction, 1.08, 0.86, 1.0, Interpolator.EASE_IN),
                frame(football, 3.55, far, 120, 1360 * direction, 1.00, 1.00, 1.0, Interpolator.EASE_OUT),
                frame(football, 4.05, opposite, 315, 1580 * direction, 1.06, 0.88, 1.0, Interpolator.EASE_IN),
                frame(football, 4.45, -middle, 205, 1720 * direction, 1.00, 1.00, 1.0, Interpolator.EASE_OUT),
                frame(football, 4.80, 0, 315, 1880 * direction, 1.05, 0.90, 1.0, Interpolator.EASE_IN),
                frame(football, 5.00, 0, 315, 1980 * direction, 1.00, 1.00, 0.0, Interpolator.EASE_BOTH));
    }

    private KeyFrame frame(Label football, double seconds, double x, double y, double angle,
                           double scaleX, double scaleY, double opacity, Interpolator interpolator) {
        return new KeyFrame(Duration.seconds(seconds),
                new KeyValue(football.translateXProperty(), x, interpolator),
                new KeyValue(football.translateYProperty(), y, interpolator),
                new KeyValue(football.rotateProperty(), angle, interpolator),
                new KeyValue(football.scaleXProperty(), scaleX, interpolator),
                new KeyValue(football.scaleYProperty(), scaleY, interpolator),
                new KeyValue(football.opacityProperty(), opacity, interpolator));
    }

    private void handleLoginResult(AuthResult result, Label messageLabel) {
        if (result == null || !result.successful()) {
            messageLabel.setText(result == null ? "Login failed." : result.message());
            return;
        }

        messageLabel.setText("");
        switch (result.role()) {
            case ASSOCIATION_ADMIN, SUPER_ADMIN -> openSportsAssociationDashboard();
            case CLUB_ADMIN -> openClubAdminModule(ClubAdminPortalView.Module.DASHBOARD);
            case COACH -> {
                if (SessionManager.getInstance().requireSession().clubId().isBlank()) openClubSelectionRequest();
                else openCoachDashboard();
            }
            case PLAYER -> {
                if (SessionManager.getInstance().requireSession().clubId().isBlank()) openClubSelectionRequest();
                else openPlayerDashboard();
            }
        }
    }

    private void openClubSelectionRequest() {
        SessionManager.Session current = SessionManager.getInstance().requireSession();
        ClubJoinRequestView view = new ClubJoinRequestView(current.userId(), current.name(), current.email(), current.role(),
                () -> NavigationManager.getInstance().showLogin());
        SessionManager.getInstance().clearSession();
        NavigationManager.getInstance().navigate(view.getScene());
    }

    private void returnToLogin() {
        NavigationManager.getInstance().showLogin();
    }

    private void configureAssociationRoutes() {
        AssociationRoutes.register(AssociationRoutes.DASHBOARD, this::openSportsAssociationDashboard);
        AssociationRoutes.register(AssociationRoutes.CLUBS, this::openClubs);
        AssociationRoutes.register(AssociationRoutes.TOURNAMENTS, this::openTournaments);
        AssociationRoutes.register(AssociationRoutes.PLAYERS, () -> openAssociationModule(Module.PLAYERS));
        AssociationRoutes.register(AssociationRoutes.MATCHES, () -> openAssociationModule(Module.MATCHES));
        AssociationRoutes.register(AssociationRoutes.APPROVALS, () -> openAssociationModule(Module.APPROVALS));
        AssociationRoutes.register(AssociationRoutes.REPORTS, () -> openAssociationModule(Module.REPORTS));
        AssociationRoutes.register(AssociationRoutes.NOTIFICATIONS, this::openAssociationNotifications);
        AssociationRoutes.register(AssociationRoutes.LOGOUT, this::returnToLogin);
    }

    private void configureClubAdminRoutes() {
        ClubAdminRoutes.register(ClubAdminRoutes.DASHBOARD, () -> openClubAdminModule(ClubAdminPortalView.Module.DASHBOARD));
        ClubAdminRoutes.register(ClubAdminRoutes.PLAYERS, () -> openClubAdminModule(ClubAdminPortalView.Module.PLAYERS));
        ClubAdminRoutes.register(ClubAdminRoutes.TEAMS, () -> openClubAdminModule(ClubAdminPortalView.Module.TEAMS));
        ClubAdminRoutes.register(ClubAdminRoutes.COACHES, () -> openClubAdminModule(ClubAdminPortalView.Module.COACHES));
        ClubAdminRoutes.register(ClubAdminRoutes.FEES, () -> openClubAdminModule(ClubAdminPortalView.Module.FEES));
        ClubAdminRoutes.register(ClubAdminRoutes.TOURNAMENTS, () -> openClubAdminModule(ClubAdminPortalView.Module.TOURNAMENTS));
        ClubAdminRoutes.register(ClubAdminRoutes.OPERATIONS, () -> openClubAdminModule(ClubAdminPortalView.Module.OPERATIONS));
        ClubAdminRoutes.register(ClubAdminRoutes.NOTIFICATIONS, () -> openClubAdminModule(ClubAdminPortalView.Module.NOTIFICATIONS));
        ClubAdminRoutes.register(ClubAdminRoutes.PROFILE, () -> openClubAdminModule(ClubAdminPortalView.Module.PROFILE));
        ClubAdminRoutes.register(ClubAdminRoutes.LOGOUT, this::returnToLogin);
    }

    private void openClubAdminModule(ClubAdminPortalView.Module module) {
        NavigationManager.getInstance().navigate(new ClubAdminPortalView().getScene(module), Role.CLUB_ADMIN);
    }

    private void openAssociationModule(Module module) {
        AssociationModuleView view = new AssociationModuleView();
        NavigationManager.getInstance().navigate(
                view.getScene(module),
                Role.ASSOCIATION_ADMIN,
                Role.SUPER_ADMIN);
    }

    private Region spacer(double height) {
        Region region = new Region();
        region.setMinHeight(height);
        region.setPrefHeight(height);
        return region;
    }

    ////////////////////////////////////////////////////////////////////////
    /// SPORTS ASSOCIATION ADMIN NAVIGATION

    private void openSportsAssociationDashboard() {

        SportsAssociationDashboard dashboard = new SportsAssociationDashboard();

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        Runnable callBackClubs = new Runnable() {

            public void run() {

                openClubs();

            }

        };

        Runnable callBackTournaments = new Runnable() {

            public void run() {

                openTournaments();

            }

        };

        Runnable callBackNotifications = new Runnable() {

            public void run() {

                openAssociationNotifications();

            }

        };

        NavigationManager.getInstance().navigate(
                dashboard.getDashboardScene(
                        callBackLogin,
                        callBackClubs,
                        callBackTournaments,
                        callBackNotifications),
                Role.ASSOCIATION_ADMIN,
                Role.SUPER_ADMIN);

    }

    private void openAssociationNotifications() {

        AssociationNotifications notifications = new AssociationNotifications();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openSportsAssociationDashboard();

            }

        };

        Runnable callBackClubs = new Runnable() {

            public void run() {

                openClubs();

            }

        };

        Runnable callBackTournaments = new Runnable() {

            public void run() {

                openTournaments();

            }

        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                notifications.getNotificationsScene(
                        callBackDashboard,
                        callBackClubs,
                        callBackTournaments,
                        callBackLogin));

    }

    private void openClubs() {

        Clubs clubs = new Clubs();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openSportsAssociationDashboard();

            }

        };

        Runnable callBackTournaments = new Runnable() {

            public void run() {

                openTournaments();

            }

        };

        Runnable callBackNotifications = new Runnable() {

            public void run() {

                openAssociationNotifications();

            }

        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                clubs.getClubsScene(
                        callBackDashboard,
                        callBackTournaments,
                        callBackNotifications,
                        callBackLogin));

    }

    private void openTournaments() {

        Tournaments tournaments = new Tournaments();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openSportsAssociationDashboard();

            }

        };

        Runnable callBackClubs = new Runnable() {

            public void run() {

                openClubs();

            }

        };

        Runnable callBackNotifications = new Runnable() {

            public void run() {

                openAssociationNotifications();

            }

        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                tournaments.getTournamentsScene(
                        callBackDashboard,
                        callBackClubs,
                        callBackNotifications,
                        callBackLogin));

    }

    ////////////////////////////////////////////////////////////////////////
    /// CLUB ADMIN NAVIGATION

    private void openClubAdminDashboard() {

        ClubAdminDashboard dashboard = new ClubAdminDashboard();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openClubAdminDashboard();

            }

        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        Runnable callBackCoaches = new Runnable() {

            public void run() {
                try {
                    openCoaches();
                } catch (Exception exception) {
                    new javafx.scene.control.Alert(
                            javafx.scene.control.Alert.AlertType.ERROR,
                            "Could not open Coaches: " + exception.getMessage()).showAndWait();
                }

            }

        };

        Runnable callBackPlayers = new Runnable() {

            public void run() {
                try {
                    openPlayers();
                } catch (Exception exception) {
                    new javafx.scene.control.Alert(
                            javafx.scene.control.Alert.AlertType.ERROR,
                            "Could not open Players: " + exception.getMessage()).showAndWait();
                }

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openClubAdminNotifications();
            }
        };

        NavigationManager.getInstance().navigate(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackLogin,
                        callBackCoaches,
                        callBackPlayers,
                        callBackNotifications),
                Role.CLUB_ADMIN);

    }

    private void openClubAdminNotifications() {

        ClubAdminNotifications notifications = new ClubAdminNotifications();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openClubAdminDashboard();
            }
        };

        Runnable callBackCoaches = new Runnable() {
            public void run() {
                openCoaches();
            }
        };

        Runnable callBackPlayers = new Runnable() {
            public void run() {
                openPlayers();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(
                notifications.getClubAdminNotificationsScene(
                        callBackDashboard,
                        callBackCoaches,
                        callBackPlayers,
                        callBackLogin));
    }

    private void openCoaches() {

        Coaches coaches = new Coaches();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openClubAdminDashboard();

            }

        };

        Runnable callBackCoaches = new Runnable() {

            public void run() {

                openCoaches();

            }

        };

        Runnable callBackPlayers = new Runnable() {

            public void run() {

                openPlayers();

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openClubAdminNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                coaches.getCoachesScene(
                        callBackDashboard,
                        callBackCoaches,
                        callBackPlayers,
                        callBackLogin,
                        callBackNotifications));

    }

    private void openPlayers() {

        Players players = new Players();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openClubAdminDashboard();

            }

        };

        Runnable callBackCoaches = new Runnable() {

            public void run() {

                openCoaches();

            }

        };

        Runnable callBackPlayers = new Runnable() {

            public void run() {

                openPlayers();

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openClubAdminNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                players.getPlayersScene(
                        callBackDashboard,
                        callBackCoaches,
                        callBackPlayers,
                        callBackLogin,
                        callBackNotifications));

    }

    ////////////////////////////////////////////////////////////////////////
    /// COACH NAVIGATION

    private void openCoachDashboard() {

        CoachDashboard dashboard = new CoachDashboard();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackTournament,
                        callBackPerformance,
                        callBackLogin,
                        callBackAttendance,
                        callBackProfile,
                        callBackNotifications),
                Role.COACH);

    }

    private void openCoachProfile() {
        CoachProfile profile = new CoachProfile();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        NavigationManager.getInstance().navigate(profile.getProfileScene(
                callBackDashboard,
                callBackAttendance,
                callBackTournament,
                callBackPerformance,
                callBackProfile,
                callBackLogin,
                callBackNotifications));
    }

    private void openCoachNotifications() {
        CoachNotifications notifications = new CoachNotifications();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        NavigationManager.getInstance().navigate(notifications.getNotificationsScene(
                callBackDashboard,
                callBackTournament,
                callBackPerformance,
                callBackAttendance,
                callBackLogin,
                callBackProfile));
    }

    private void openCoachTournaments() {

        CoachTournaments tournaments = new CoachTournaments();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(tournaments.getTournamentScene(
                callBackDashboard,
                callBackTournament,
                callBackPerformance,
                callBackLogin,
                callBackAttendance,
                callBackProfile,
                callBackNotifications));
    }

    private void openAttendance() {

        Attendance attendance = new Attendance();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(
                attendance.getAttendanceScene(
                        callBackDashboard,
                        callBackAttendance,
                        callBackTournament,
                        callBackPerformance,
                        callBackLogin,
                        callBackProfile,
                        callBackNotifications));

    }

    private void openPerformance() {

        Performance performance = new Performance();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openCoachDashboard();
            }
        };

        Runnable callBackTournament = new Runnable() {
            public void run() {
                openCoachTournaments();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openAttendance();
            }
        };

        Runnable callBackPerformance = new Runnable() {
            public void run() {
                openPerformance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(
                performance.getPerformanceScene(
                        callBackDashboard,
                        callBackAttendance,
                        callBackTournament,
                        callBackPerformance,
                        callBackLogin,
                        callBackProfile,
                        callBackNotifications));

    }

    ////////////////////////////////////////////////////////////////////////
    /// PLAYER NAVIGATION

    private void openPlayerDashboard() {

        PlayerDashboard dashboard = new PlayerDashboard();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openPlayerDashboard();

            }

        };

        Runnable callBackMyPerformance = new Runnable() {

            public void run() {

                openMyPerformance();

            }

        };

        Runnable callBackAttendance = new Runnable() {

            public void run() {

                openPlayerAttendance();

            }

        };

        Runnable callBackProfile = new Runnable() {

            public void run() {

                openProfile();

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackMyPerformance,
                        callBackProfile,
                        callBackLogin,
                        callBackAttendance,
                        "Overview",
                        callBackNotifications,
                        callBackTournaments),
                Role.PLAYER);

    }

    private void openPlayerAttendance() {

        PlayerDashboard attendanceDashboard = new PlayerDashboard();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openPlayerDashboard();
            }
        };

        Runnable callBackMyPerformance = new Runnable() {
            public void run() {
                openMyPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openPlayerAttendance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openProfile();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        NavigationManager.getInstance().navigate(attendanceDashboard.getDashboardScene(
                callBackDashboard,
                callBackMyPerformance,
                callBackProfile,
                callBackLogin,
                callBackAttendance,
                "Attendance",
                callBackNotifications,
                callBackTournaments));
    }

    private void openMyPerformance() {

        MyPerformance myPerformance = new MyPerformance();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openPlayerDashboard();

            }

        };

        Runnable callBackMyPerformance = new Runnable() {

            public void run() {

                openMyPerformance();

            }

        };

        Runnable callBackAttendance = new Runnable() {

            public void run() {

                openPlayerAttendance();

            }

        };

        Runnable callBackProfile = new Runnable() {

            public void run() {

                openProfile();

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                myPerformance.getMyPerformanceScene(
                        callBackDashboard,
                        callBackMyPerformance,
                        callBackProfile,
                        callBackLogin,
                        callBackAttendance,
                        callBackNotifications,
                        callBackTournaments));

    }

    private void openProfile() {

        Profile profile = new Profile();

        Runnable callBackDashboard = new Runnable() {

            public void run() {

                openPlayerDashboard();

            }

        };

        Runnable callBackMyPerformance = new Runnable() {

            public void run() {

                openMyPerformance();

            }

        };

        Runnable callBackAttendance = new Runnable() {

            public void run() {

                openPlayerAttendance();

            }

        };

        Runnable callBackProfile = new Runnable() {

            public void run() {

                openProfile();

            }

        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        Runnable callBackLogin = new Runnable() {

            public void run() {

                returnToLogin();

            }

        };

        NavigationManager.getInstance().navigate(
                profile.getProfileScene(
                        callBackDashboard,
                        callBackMyPerformance,
                        callBackProfile,
                        callBackLogin,
                        callBackAttendance,
                        callBackNotifications,
                        callBackTournaments));

    }

    private void openPlayerTournaments() {
        PlayerTournaments tournaments = new PlayerTournaments();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openPlayerDashboard();
            }
        };

        Runnable callBackMyPerformance = new Runnable() {
            public void run() {
                openMyPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openPlayerAttendance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openProfile();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        NavigationManager.getInstance().navigate(tournaments.getTournamentScene(
                callBackDashboard,
                callBackMyPerformance,
                callBackAttendance,
                callBackProfile,
                callBackLogin,
                callBackNotifications));
    }

    private void openPlayerNotifications() {
        PlayerNotifications notifications = new PlayerNotifications();

        Runnable callBackDashboard = new Runnable() {
            public void run() {
                openPlayerDashboard();
            }
        };

        Runnable callBackMyPerformance = new Runnable() {
            public void run() {
                openMyPerformance();
            }
        };

        Runnable callBackAttendance = new Runnable() {
            public void run() {
                openPlayerAttendance();
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openProfile();
            }
        };

        Runnable callBackLogin = new Runnable() {
            public void run() {
                returnToLogin();
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        NavigationManager.getInstance().navigate(notifications.getNotificationsScene(
                callBackDashboard,
                callBackMyPerformance,
                callBackAttendance,
                callBackProfile,
                callBackLogin,
                callBackTournaments));
    }

}
