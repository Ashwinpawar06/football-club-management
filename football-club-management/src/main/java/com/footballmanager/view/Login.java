package com.footballmanager.view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Login extends Application{

private Scene loginScene;
public static Stage loginStage;

public void start(Stage stage) {

    loginStage = stage;
    Label title = new Label("Football Club Management System");
    title.setStyle(
            "-fx-font-size:26px;-fx-font-weight:bold;"
    );

    Label roleLabel = new Label("Select Role");

    MenuButton menu = new MenuButton("Select Role");
    MenuItem sportsAssociationAdmin = new MenuItem("Sports Association Admin");
    MenuItem clubAdmin = new MenuItem("Club Admin");
    MenuItem coach = new MenuItem("Coach");
    MenuItem player = new MenuItem("Player");
    menu.getItems().addAll(sportsAssociationAdmin, clubAdmin, coach, player);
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
    usernameField.setPromptText("Username");

    PasswordField passwordField = new PasswordField();
    passwordField.setPromptText("Password");

    Button loginButton = new Button("Login");

    loginButton.setPrefWidth(150);
    loginButton.setPrefHeight(40);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LOGIN NAVIGATION

    loginButton.setOnAction(e -> {
        String selectedRole = menu.getText();

        // Sports Association Admin Navigation
        if (selectedRole.equals("Sports Association Admin")) {
            openSportsAssociationDashboard();
        }

        // Club Admin Navigation
        else if (selectedRole.equals("Club Admin")) {
            openClubAdminDashboard();
        }

        // Coach Navigation
        else if (selectedRole.equals("Coach")) {
            openCoachDashboard();
        }

        // Player Navigation
        else if (selectedRole.equals("Player")) {
            openPlayerDashboard();
        }

    });

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// LOGIN UI
/// 

    VBox loginBox = new VBox(
            15,
            title,
            roleLabel,
            menu,
            usernameField,
            passwordField,
            loginButton
    );

    loginBox.setAlignment(Pos.CENTER);

    // ImageView Img = new ImageView("asset\\images\\football.png");

    BorderPane root = new BorderPane();

    // root.setLeft(Img);

    root.setCenter(loginBox);

    loginScene = new Scene(root);
    loginStage.setScene(loginScene);
    loginStage.setMaximized(true);
    loginStage.show();

}

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SPORTS ASSOCIATION ADMIN NAVIGATION

private void openSportsAssociationDashboard() {

    SportsAssociationDashboard dashboard = new SportsAssociationDashboard();

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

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

    loginStage.setScene(dashboard.getDashboardScene(callBackLogin, callBackClubs, callBackTournaments));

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

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(clubs.getClubsScene(callBackDashboard, callBackTournaments, callBackLogin));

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

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(tournaments.getTournamentsScene(callBackDashboard, callBackClubs, callBackLogin));

}

////////////////////////////////////////////////////////////////////////////////////////////////////////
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

            loginStage.setScene(loginScene);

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

    loginStage.setScene(dashboard.getDashboardScene(callBackDashboard, callBackLogin, callBackCoaches, callBackPlayers));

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

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(coaches.getCoachesScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin));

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

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(players.getPlayersScene(callBackDashboard, callBackCoaches, callBackPlayers, callBackLogin));

}

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// COACH NAVIGATION

private void openCoachDashboard() {

    CoachDashboard dashboard = new CoachDashboard();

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

    Runnable callBackPerformance = new Runnable() {

        public void run() {

            openPerformance();

        }

    };

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(dashboard.getDashboardScene(callBackDashboard, callBackAttendance, callBackPerformance, callBackLogin));

}

private void openAttendance() {

    Attendance attendance = new Attendance();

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

    Runnable callBackPerformance = new Runnable() {

        public void run() {

            openPerformance();

        }

    };

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(attendance.getAttendanceScene(callBackDashboard, callBackAttendance, callBackPerformance, callBackLogin));

}

private void openPerformance() {

    Performance performance = new Performance();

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

    Runnable callBackPerformance = new Runnable() {

        public void run() {

            openPerformance();

        }

    };

    Runnable callBackLogin = new Runnable() {

        public void run() {

            loginStage.setScene(loginScene);

        }

    };

    loginStage.setScene(performance.getPerformanceScene(callBackDashboard, callBackAttendance, callBackPerformance, callBackLogin));

}

////////////////////////////////////////////////////////////////////////////////////////////////////////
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

    loginStage.setScene(dashboard.getDashboardScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin));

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

    loginStage.setScene(myPerformance.getMyPerformanceScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin));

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

    loginStage.setScene(profile.getProfileScene(callBackDashboard, callBackMyPerformance, callBackProfile, callBackLogin));

}

}