package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.FirestoreController;
import com.footballmanager.controller.PlayerController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class SignUp {

    public Scene getSignUpScene() {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PAGE TITLE

        Label title = new Label("Create Your Account");
        title.setStyle(
                "-fx-font-size:30px;-fx-font-weight:bold;-fx-text-fill:#1E292B;"
        );

        Label subtitle = new Label("Join the Football Club Management System");
        subtitle.setStyle(
                "-fx-font-size:16px;-fx-text-fill:#1E292B;"
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// ROLE SELECTION

        Label roleLabel = new Label("Select Role");
        roleLabel.setStyle(
                "-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#1E292B;"
        );

        MenuButton menu = new MenuButton("Select Role");

        MenuItem sportsAssociationAdmin =new MenuItem("Sports Association Admin");

        MenuItem clubAdmin =new MenuItem("Club Admin");

        MenuItem coach =new MenuItem("Coach");

        MenuItem player =new MenuItem("Player");

        menu.getItems().addAll(
                sportsAssociationAdmin,
                clubAdmin,
                coach,
                player
        );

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

        menu.setPrefSize(320, 42);
        menu.setMaxSize(320, 42);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// USERNAME FIELD

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setPrefSize(320, 42);
        usernameField.setMaxSize(320, 42);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// EMAIL FIELD

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setPrefSize(320, 42);
        emailField.setMaxSize(320, 42);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PASSWORD FIELD

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setPrefSize(320, 42);
        passwordField.setMaxSize(320, 42);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// CONFIRM PASSWORD FIELD

        PasswordField confirmPasswordField =new PasswordField();
        confirmPasswordField.setPromptText(
                "Confirm Password"
        );
        confirmPasswordField.setPrefSize(320, 42);
        confirmPasswordField.setMaxSize(320, 42);

        menu.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-text-fill:#1E292B;");
        usernameField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");
        emailField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");
        passwordField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");
        confirmPasswordField.setStyle("-fx-background-color:#FFFFFF;-fx-border-color:#D9E3E2;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#7D8B8D;");

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// MESSAGE LABEL

        Label messageLabel = new Label();
        messageLabel.setStyle(
                "-fx-font-size:13px;-fx-text-fill:red;"
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// AUTH CONTROLLER

        AuthController controller =new AuthController();

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// FIRESTORE CONTROLLER

        FirestoreController firestoreController =new FirestoreController();

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SIGN UP BUTTON

        Button signUpButton =new Button("Create Account");
        signUpButton.setPrefWidth(200);
        signUpButton.setPrefHeight(42);
        signUpButton.setStyle("-fx-background-color:#167B82;-fx-text-fill:white;-fx-font-size:15px;-fx-font-weight:bold;-fx-background-radius:14;-fx-effect:dropshadow(gaussian, rgba(22,123,130,0.35), 8, 0.25, 0, 3);");
        signUpButton.setOnAction(e -> {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// GET VALUES

            String name =
                    usernameField.getText().trim();

            String email =
                    emailField.getText().trim();

            String password =
                    passwordField.getText();

            String confirmPassword =
                    confirmPasswordField.getText();

            String selectedRole =
                    menu.getText();

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// VALIDATE ROLE

            if (selectedRole.equals("Select Role")) {

                messageLabel.setText(
                        "Please select a role"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// VALIDATE USERNAME

            if (name.isEmpty()) {

                messageLabel.setText(
                        "Please enter username"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// VALIDATE EMAIL

            if (email.isEmpty()) {

                messageLabel.setText(
                        "Please enter email"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// VALIDATE PASSWORD

            if (password.isEmpty()) {

                messageLabel.setText(
                        "Please enter password"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// VALIDATE CONFIRM PASSWORD

            if (confirmPassword.isEmpty()) {

                messageLabel.setText(
                        "Please confirm password"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// CHECK PASSWORD

            if (!password.equals(confirmPassword)) {

                messageLabel.setText(
                        "Passwords do not match"
                );

                return;
            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// FIREBASE SIGN UP

            boolean flag =
                    controller.signUp(
                            email,
                            password
                    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SIGN UP SUCCESS

            if (flag) {

                System.out.println(
                        "Account Created Successfully"
                );

                System.out.println(
                        "UID: "+ AuthController.getLocalId()
                );

                System.out.println(
                        "Email: "+ AuthController.getEmail()
                );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SAVE USER DATA IN FIRESTORE

                boolean firestoreFlag =firestoreController.saveUser(
                                AuthController.getLocalId(),
                                name,
                                AuthController.getEmail(),
                                selectedRole,
                                AuthController.getIdToken()
                        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
//// FIRESTORE SUCCESS

                if (firestoreFlag) {

                                        if ("Coach".equals(selectedRole)) {
                                                new CoachController().saveCoachRequest(name, AuthController.getEmail());
                                        }

                                        if ("Player".equals(selectedRole)
                                                            && !new PlayerController().saveRegistration(name, AuthController.getEmail(),
                                                                    AuthController.getLocalId())) {
                                                messageLabel.setStyle("-fx-font-size:13px;-fx-text-fill:red;");
                                                messageLabel.setText("Account created, but player request could not be saved");
                                                return;
                                        }

                    messageLabel.setStyle("-fx-font-size:13px;-fx-text-fill:#16A34A;"
                    );

                    messageLabel.setText(
                            "Account created successfully"
                    );

                    System.out.println(
                            "User saved in Firestore"
                    );

////////////////////////////////////////////////////////////////////////////////////////////////////////
//// GO BACK TO LOGIN

                    Login.loginStage.setScene(
                            Login.loginScene
                    );

                    Login.loginStage.setMaximized(true);

                }

////////////////////////////////////////////////////////////////////////////////////////////////////////
//// FIRESTORE FAILED

                else {

                    messageLabel.setText(
                            "Account created but user data could not be saved"
                    );

                    System.out.println(
                            "Firestore Save Failed"
                    );

                }

            }

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SIGN UP FAILED

            else {

                messageLabel.setText(
                        "Account creation failed"
                );

                System.out.println(
                        "Account Creation Failed"
                );

            }

        });

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// BACK TO LOGIN BUTTON

        Button backButton =new Button("Back to Login");

        backButton.setPrefWidth(200);
        backButton.setPrefHeight(38);

        backButton.setStyle("-fx-background-color:transparent;-fx-text-fill:#167B82;-fx-font-size:14px;-fx-font-weight:bold;");

        backButton.setOnAction(e -> {
            Login.loginStage.setScene(
                    Login.loginScene
            );
            Login.loginStage.setMaximized(true);

        });

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SIGN UP UI

        VBox signUpBox = new VBox(
                12,
                title,
                subtitle,
                roleLabel,
                menu,
                usernameField,
                emailField,
                passwordField,
                confirmPasswordField,
                signUpButton,
                messageLabel,
                backButton
        );

        signUpBox.setPrefSize(
                450,
                620
        );

        signUpBox.setMaxSize(
                450,
                620
        );

        signUpBox.setMinSize(
                450,
                620
        );

        signUpBox.setPadding(
                new Insets(35)
        );

        signUpBox.setAlignment(
                Pos.CENTER
        );

        signUpBox.setStyle(
                "-fx-background-color:rgba(255,255,255,0.82);-fx-border-color:rgba(22,123,130,0.25);-fx-border-width:1;-fx-border-radius:22;-fx-background-radius:22;-fx-effect:dropshadow(gaussian, rgba(30,41,43,0.18), 18, 0.25, 0, 6);"
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// BACKGROUND IMAGE

        StackPane root =
                new StackPane();

        ImageView img =
                new ImageView(
                        "asset\\images\\Signuppageimage.png"
                );

        img.fitWidthProperty().bind(
                root.widthProperty()
        );

        img.fitHeightProperty().bind(
                root.heightProperty()
        );

        img.setPreserveRatio(false);

        root.getChildren().addAll(
                img,
                signUpBox
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SCENE

        Scene scene =new Scene(
                        root,
                        1920,
                        1080
                );

        Login.loginStage.setScene(
                scene
        );

        Login.loginStage.setMaximized(true);

        return scene;
    }
}