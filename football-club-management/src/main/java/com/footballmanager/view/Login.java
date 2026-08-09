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
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;


    
public class Login extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Dropdown login options Button
        MenuItem sp = new MenuItem("Sports Association Admin");
        MenuItem cl = new MenuItem("Club Admin");
        MenuItem ch = new MenuItem("Coach");
        MenuItem pl = new MenuItem("Player");

        MenuButton menu = new MenuButton("Sports Association");
        menu.getItems().addAll(sp, cl, ch, pl);
        menu.setPrefWidth(320);
        menu.setPrefHeight(40);

        Text roleText = new Text("Role");
        VBox vb1 = new VBox(8, roleText, menu);



        // Username
        Text t1 = new Text("Username");

        TextField username = new TextField();
        username.setPromptText("Enter your username");
        username.setPrefWidth(320);
        username.setPrefHeight(40);

        VBox vb2 = new VBox(8, t1, username);



        // Password
        Text t2 = new Text("Password");

        PasswordField password = new PasswordField();
        password.setPromptText("Enter your password");
        password.setPrefWidth(320);
        password.setPrefHeight(40);

        VBox vb3 = new VBox(8, t2, password);




        // Login Button
        Button loginButton = new Button("Sign In");
        loginButton.setPrefWidth(320);
        loginButton.setPrefHeight(42);

        loginButton.setStyle(
                "-fx-background-color:#2563EB;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-background-radius:5;"
        );



        // Forgot Password
        Label forgot = new Label("Forgot Password?");
        forgot.setStyle(
                "-fx-text-fill:#2563EB;" +
                "-fx-font-size:14px;"
        );



        // Login Card Heading
        Text heading = new Text("Sign in to your account");
        heading.setStyle(
                "-fx-font-size:24;" +
                "-fx-font-weight:bold;"
        );



        // App Title
        Text title = new Text("Football Sports Association");
        title.setStyle(
                "-fx-font-size:28;" +
                "-fx-font-weight:bold;"
        );

        Text subtitle = new Text("Management System");
        subtitle.setStyle(
                "-fx-font-size:18;" +
                "-fx-fill:gray;"
        );



        // Logo
        Label logo = new Label("⚽");
        logo.setPrefSize(80, 80);
        logo.setAlignment(Pos.CENTER);

        logo.setStyle(
                "-fx-background-color:#2563EB;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:30;-fx-background-radius:15;"
        );



        // Login Card
        VBox card = new VBox(
                20,
                heading,
                vb1,
                vb2,
                vb3,
                loginButton,
                forgot
        );

        card.setAlignment(Pos.CENTER);
        
        card.setPrefSize(450, 500);
        card.setMinSize(550, 500);
        card.setMaxSize(450, 0);

        card.setStyle("-fx-background-color:white;-fx-background-radius:12;-fx-border-color:#DDDDDD; -fx-border-radius:12;");



        // Footer
        Label footer = new Label("© 2026 Football Sports Association. All rights reserved.");
        footer.setStyle("-fx-text-fill:gray;-fx-font-size:13px;");



        // Main Layout
        VBox vb = new VBox(
                18,
                logo,
                title,
                subtitle,
                card,
                footer
        );

        vb.setAlignment(Pos.CENTER);
        
        

        vb.setStyle("-fx-background-color:#F5F7FA; -fx-padding:20px 20px");



        // Scene
        Scene scene = new Scene(vb, 1900, 1200);

        stage.setTitle("Football Sports Association");
        stage.setScene(scene);
        stage.show();
    }


}

