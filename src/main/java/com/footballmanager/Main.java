package com.footballmanager;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.config.FirestoreSeeder;
//import com.footballmanager.view.Login;
import com.footballmanager.view.Login;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Football Club Management System with Firebase Firestore...");
        try {
            FirebaseConfig.initialize();
            FirestoreSeeder.seedIfEmpty();
        } catch (Exception e) {
            System.err.println("Firebase pre-initialization warning: " + e.getMessage());
        }
        Application.launch(Login.class, args);
        System.out.println("Football Club Management System has been closed.");
    }
}