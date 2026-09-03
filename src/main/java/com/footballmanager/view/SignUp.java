package com.footballmanager.view;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.CoachController;
import com.footballmanager.controller.FirestoreController;
import com.footballmanager.controller.PlayerController;
import com.footballmanager.model.Role;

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
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.Objects;

public class SignUp {

    public Scene getSignUpScene() {

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PAGE TITLE

        Label title = new Label("Create Your Account");
        title.setStyle(
                "-fx-font-size:34px;-fx-font-weight:bold;-fx-text-fill:#252733;"
        );

        Label subtitle = new Label("Join the Football Club Management System");
        subtitle.setStyle(
                "-fx-font-size:15px;-fx-text-fill:#687080;"
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// ROLE SELECTION

        Label roleLabel = new Label("SIGN UP AS");
        roleLabel.setStyle(
                "-fx-font-size:12px;-fx-font-weight:bold;-fx-text-fill:#2D303B;"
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

        menu.setPrefSize(460, 54);
        menu.setMaxSize(460, 54);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// USERNAME FIELD

        TextField usernameField = new TextField();
        usernameField.setPromptText("Full Name");
        usernameField.setPrefSize(460, 54);
        usernameField.setMaxSize(460, 54);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// EMAIL FIELD

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");
        emailField.setPrefSize(460, 54);
        emailField.setMaxSize(460, 54);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// PASSWORD FIELD

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setPrefSize(460, 54);
        passwordField.setMaxSize(460, 54);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// CONFIRM PASSWORD FIELD

        PasswordField confirmPasswordField =new PasswordField();
        confirmPasswordField.setPromptText(
                "Confirm Password"
        );
        confirmPasswordField.setPrefSize(460, 54);
        confirmPasswordField.setMaxSize(460, 54);

        String inputStyle = "-fx-background-color:#FFFDFC;-fx-border-color:#E8D8C8;-fx-border-radius:12;-fx-background-radius:12;-fx-prompt-text-fill:#96919A;-fx-text-fill:#292C36;-fx-font-size:15px;-fx-padding:0 15;";
        menu.setStyle("-fx-background-color:#FFFDFC;-fx-border-color:#E8D8C8;-fx-border-radius:12;-fx-background-radius:12;-fx-text-fill:#292C36;-fx-font-size:15px;-fx-padding:0 14;");
        usernameField.setStyle(inputStyle);
        emailField.setStyle(inputStyle);
        passwordField.setStyle(inputStyle);
        confirmPasswordField.setStyle(inputStyle);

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
        signUpButton.setPrefWidth(460);
        signUpButton.setPrefHeight(56);
        signUpButton.setStyle("-fx-background-color:linear-gradient(to right, #EE7909, #F08A14);-fx-text-fill:white;-fx-font-size:16px;-fx-font-weight:bold;-fx-background-radius:12;-fx-cursor:hand;-fx-effect:dropshadow(gaussian, rgba(222,112,0,0.25), 12, 0.2, 0, 4);");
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

                    if ("Player".equals(selectedRole) || "Coach".equals(selectedRole)) {
                        Role role = Role.fromString(selectedRole);
                        ClubJoinRequestView requestView = new ClubJoinRequestView(
                                AuthController.getLocalId(), name, AuthController.getEmail(), role,
                                () -> com.footballmanager.util.NavigationManager.getInstance().showLogin());
                        com.footballmanager.util.NavigationManager.getInstance().navigate(requestView.getScene());
                    } else if ("Club Admin".equals(selectedRole)) {
                        ClubAssociationJoinView joinView = new ClubAssociationJoinView(
                                AuthController.getLocalId(), name, AuthController.getEmail());
                        com.footballmanager.util.NavigationManager.getInstance().navigate(joinView.getScene());
                    } else {
                        com.footballmanager.util.NavigationManager.getInstance().navigate(Login.loginScene);
                    }

                    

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

        backButton.setPrefWidth(230);
        backButton.setPrefHeight(38);

        backButton.setStyle("-fx-background-color:transparent;-fx-text-fill:#E97808;-fx-font-size:14px;-fx-font-weight:bold;-fx-underline:true;-fx-cursor:hand;");

        backButton.setOnAction(e -> {
            com.footballmanager.util.NavigationManager.getInstance().navigate(
                    Login.loginScene
            );
            

        });

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SIGN UP UI

        Label footballMark = new Label("⚽");
        footballMark.setPrefSize(54, 54);
        footballMark.setAlignment(Pos.CENTER);
        footballMark.setStyle("-fx-border-color:#EE7909;-fx-border-radius:27;-fx-background-radius:27;-fx-text-fill:#252733;-fx-font-size:23px;");

        VBox heading = new VBox(10, footballMark, title, subtitle);
        heading.setAlignment(Pos.CENTER);

        VBox signUpBox = new VBox(
                11,
                heading,
                spacer(6),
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

        signUpBox.setPrefSize(620, 760);
        signUpBox.setMaxSize(620, 760);

        signUpBox.setPadding(
                new Insets(42, 72, 36, 72)
        );

        signUpBox.setAlignment(
                Pos.CENTER
        );

        signUpBox.setStyle(
                "-fx-background-color:rgba(255,255,255,0.94);-fx-border-color:rgba(255,255,255,0.80);-fx-border-width:1;-fx-border-radius:28;-fx-background-radius:28;-fx-effect:dropshadow(gaussian, rgba(51,38,24,0.23), 28, 0.25, 0, 10);"
        );

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// BACKGROUND IMAGE

        StackPane root =
                new StackPane();

        ImageView img = new ImageView();
        var imageUrl = SignUp.class.getResource("asset/imagesChatGPT Image Sep 1, 2026, 11_00_15 AM.png");
        if (imageUrl != null) {
            img.setImage(new Image(Objects.requireNonNull(imageUrl).toExternalForm()));
        }

        img.fitWidthProperty().bind(
                root.widthProperty()
        );

        img.fitHeightProperty().bind(
                root.heightProperty()
        );

        img.setPreserveRatio(false);

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color:rgba(255,251,246,0.48);");
        root.getChildren().addAll(img, overlay, signUpBox);

////////////////////////////////////////////////////////////////////////////////////////////////////////
/// SCENE

        Scene scene =new Scene(
                        root,
                        1440,
                        850
                );

        com.footballmanager.util.NavigationManager.getInstance().navigate(
                scene
        );

        

        return scene;
    }

    private javafx.scene.layout.Region spacer(double height) {
        javafx.scene.layout.Region region = new javafx.scene.layout.Region();
        region.setPrefHeight(height);
        region.setMinHeight(height);
        return region;
    }
}
