package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.FirestoreController;
import com.footballmanager.controller.RoleUtil;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.concurrent.Task;

import java.util.Objects;

public class Login extends Application {

    public static Scene loginScene;
    public static Stage loginStage;

    @Override
    public void start(Stage stage) {

        loginStage = stage;

        Label title = new Label("Football Club Management");
        title.setStyle(
                "-fx-font-size:24px;-fx-font-weight:bold;-fx-text-fill:#1E292B;");

        Label roleLabel = new Label("Select Role");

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

        usernameField.setPromptText("Email");

        usernameField.setPrefSize(300, 40);
        usernameField.setMaxSize(300, 40);

        PasswordField passwordField = new PasswordField();

        passwordField.setPromptText("Password");

        passwordField.setPrefSize(300, 40);
        passwordField.setMaxSize(300, 40);

        Button loginButton = new Button("Login");

        loginButton.setPrefWidth(150);
        loginButton.setPrefHeight(40);

        Button signUpButton = new Button("Sign Up");

        menu.setPrefSize(300, 40);
        menu.setMaxSize(300, 40);
        menu.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-text-fill:#1E292B;");
        usernameField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");
        passwordField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");
        loginButton.setStyle("-fx-background-color:#167B82;-fx-text-fill:white;-fx-font-size:15px;-fx-font-weight:bold;-fx-background-radius:14;-fx-effect:dropshadow(gaussian, rgba(22,123,130,0.35), 8, 0.25, 0, 3);");
        signUpButton.setStyle("-fx-background-color:#EEF3F1;-fx-text-fill:#167B82;-fx-font-size:13px;-fx-font-weight:bold;-fx-background-radius:12;-fx-border-color:#D7E3E2;-fx-border-width:1;");

        Label lb = new Label("Didn't have an account?");

        lb.setStyle(
                "-fx-font-size:11px;-fx-text-fill:#167B82;-fx-font-weight:bold;");

        Label messageLabel = new Label();

        messageLabel.setStyle(
                "-fx-text-fill:red;-fx-font-size:12px;");

        ////////////////////////////////////////////////////////////////////////
        /// AUTH CONTROLLER

        AuthController controller = new AuthController();

        ////////////////////////////////////////////////////////////////////////
        /// FIRESTORE CONTROLLER

        FirestoreController firestoreController = new FirestoreController();

        ////////////////////////////////////////////////////////////////////////
        /// SIGN UP BUTTON

        signUpButton.setOnAction(e -> {

            SignUp signUp = new SignUp();

            Login.loginStage.setScene(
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
            Task<String> loginTask = new Task<>() {
                @Override
                protected String call() {
                    if (!controller.signIn(email, password)) {
                        return "LOGIN_FAILED";
                    }
                    return firestoreController.getUserRole(
                            AuthController.getLocalId(),
                            AuthController.getIdToken());
                }
            };

            loginTask.setOnSucceeded(taskEvent -> {
                loginButton.setDisable(false);
                String firebaseRole = loginTask.getValue();

                if ("LOGIN_FAILED".equals(firebaseRole)) {
                    String authError = AuthController.getLastErrorMessage();
                    messageLabel.setText(authError == null || authError.isBlank()
                            ? "Invalid email or password"
                            : authError);
                    return;
                }

                if (firebaseRole == null) {
                    messageLabel.setText("Unable to load account role. Check your Firebase connection.");
                    return;
                }

                if ("USER_PROFILE_NOT_FOUND".equals(firebaseRole)) {
                    firebaseRole = selectedRole;
                }

                String canonicalSelectedRole = RoleUtil.normalizeRole(selectedRole);
                String canonicalFirebaseRole = RoleUtil.normalizeRole(firebaseRole);

                if (!canonicalSelectedRole.equals(canonicalFirebaseRole)) {
                    messageLabel.setText("Selected role does not match account role");
                    return;
                }

                messageLabel.setText("");

                System.out.println(
                        "Login Successfully");

                System.out.println(
                        "UID: " + AuthController.getLocalId());

                System.out.println(
                        "Email: " + AuthController.getEmail());

                System.out.println(
                        "Firestore Role: " + firebaseRole);

                //////////////////////////////////////////////////////////////////
                /// ROLE NAVIGATION

                if (RoleUtil.normalizeRole(firebaseRole).equals(RoleUtil.normalizeRole("Sports Association Admin"))) {

                    openSportsAssociationDashboard();

                }

                else if (RoleUtil.normalizeRole(firebaseRole).equals(RoleUtil.normalizeRole("Club Admin"))) {

                    openClubAdminDashboard();

                }

                else if (RoleUtil.normalizeRole(firebaseRole).equals(RoleUtil.normalizeRole("Coach"))) {

                    openCoachDashboard();

                }

                else if (RoleUtil.normalizeRole(firebaseRole).equals(RoleUtil.normalizeRole("Player"))) {

                    openPlayerDashboard();

                }

                else {

                    messageLabel.setText(
                            "Invalid account role");

                }

            });
            loginTask.setOnFailed(taskEvent -> {
                loginButton.setDisable(false);
                Throwable error = loginTask.getException();
                messageLabel.setText("Login failed: " + (error == null ? "Firebase unavailable" : error.getMessage()));
            });
            Thread loginThread = new Thread(loginTask, "firebase-login");
            loginThread.setDaemon(true);
            loginThread.start();
        });

        VBox loginBox = new VBox(
                15,
                title,
                roleLabel,
                menu,
                usernameField,
                passwordField,
                loginButton,
                messageLabel,
                lb,
                signUpButton);

        loginBox.setPrefSize(400, 450);

        loginBox.setMaxSize(400, 450);

        loginBox.setMinSize(400, 450);

        loginBox.setPadding(
                new Insets(30));

        loginBox.setStyle(
                "-fx-background-color:rgba(255,255,255,0.82);" +
                        "-fx-border-color:rgba(22,123,130,0.25);" +
                        "-fx-border-width:1;" +
                        "-fx-border-radius:22;" +
                        "-fx-background-radius:22;" +
                        "-fx-effect:dropshadow(gaussian, rgba(30,41,43,0.18), 18, 0.25, 0, 6);");

        loginBox.setAlignment(
                Pos.CENTER);

        StackPane root = new StackPane();

        ImageView img = new ImageView();

        var imageUrl = Login.class.getResource("/asset/images/mainpage.png");
        if (imageUrl != null) {
            img.setImage(new Image(Objects.requireNonNull(imageUrl).toExternalForm()));
        } else {
            System.err.println("Missing login background image: /asset/images/mainpage.png");
        }

        img.fitWidthProperty().bind(
                root.widthProperty());

        img.fitHeightProperty().bind(
                root.heightProperty());

        img.setPreserveRatio(false);

        root.getChildren().addAll(
                img,
                loginBox);

        loginScene = new Scene(
                root,
                1920,
                1080);

        loginStage.setScene(
                loginScene);

        loginStage.setMaximized(true);

        loginStage.show();

    }

    ////////////////////////////////////////////////////////////////////////
    /// SPORTS ASSOCIATION ADMIN NAVIGATION

    private void openSportsAssociationDashboard() {

        SportsAssociationDashboard dashboard = new SportsAssociationDashboard();

        Runnable callBackLogin = new Runnable() {

            public void run() {

                loginStage.setScene(
                        loginScene);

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

        loginStage.setScene(
                dashboard.getDashboardScene(
                        callBackLogin,
                        callBackClubs,
                        callBackTournaments,
                        callBackNotifications));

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

                loginStage.setScene(loginScene);

            }

        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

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

        loginStage.setScene(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackLogin,
                        callBackCoaches,
                        callBackPlayers,
                        callBackNotifications));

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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(
                notifications.getNotificationsScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackTournament,
                        callBackPerformance,
                        callBackLogin,
                        callBackAttendance,
                        callBackProfile,
                        callBackNotifications));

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
                loginStage.setScene(loginScene);
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openCoachNotifications();
            }
        };

        loginStage.setScene(profile.getProfileScene(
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
                loginStage.setScene(loginScene);
            }
        };

        Runnable callBackProfile = new Runnable() {
            public void run() {
                openCoachProfile();
            }
        };

        loginStage.setScene(notifications.getNotificationsScene(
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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(tournaments.getTournamentScene(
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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(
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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
                dashboard.getDashboardScene(
                        callBackDashboard,
                        callBackMyPerformance,
                        callBackProfile,
                        callBackLogin,
                        callBackAttendance,
                        "Overview",
                        callBackNotifications,
                        callBackTournaments));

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
                loginStage.setScene(loginScene);
            }
        };

        loginStage.setScene(attendanceDashboard.getDashboardScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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

                loginStage.setScene(
                        loginScene);

            }

        };

        loginStage.setScene(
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
                loginStage.setScene(loginScene);
            }
        };

        Runnable callBackNotifications = new Runnable() {
            public void run() {
                openPlayerNotifications();
            }
        };

        loginStage.setScene(tournaments.getTournamentScene(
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
                loginStage.setScene(loginScene);
            }
        };

        Runnable callBackTournaments = new Runnable() {
            public void run() {
                openPlayerTournaments();
            }
        };

        loginStage.setScene(notifications.getNotificationsScene(
                callBackDashboard,
                callBackMyPerformance,
                callBackAttendance,
                callBackProfile,
                callBackLogin,
                callBackTournaments));
    }

}
