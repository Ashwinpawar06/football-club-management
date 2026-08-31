package com.footballmanager.config;



import java.io.InputStream;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;


public class FirebaseConfig {
    static{
        getFirebaseConfig();
    }

    private static void getFirebaseConfig() {
        if (!FirebaseApp.getApps().isEmpty()) {
            return;
        }
        try (InputStream serviceAccount = FirebaseConfig.class.getClassLoader().getResourceAsStream(
                "football-club-management-d22f6-firebase-adminsdk-fbsvc-055322f428.json")) {
            if (serviceAccount == null) {
                throw new IllegalStateException("Firebase credentials were not found in the application resources.");
            }
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
            FirebaseApp.initializeApp(options);
        } catch (Exception e) {
            throw new IllegalStateException("Firebase initialization failed", e);
        }
    }
    public static Firestore getFirestore(){
        return FirestoreClient.getFirestore();
    
    }
}
