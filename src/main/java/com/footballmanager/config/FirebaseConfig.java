package com.footballmanager.config;

import java.io.InputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

/**
 * Enterprise Firebase & Google Cloud Firestore Configuration.
 */
public class FirebaseConfig {

    private static final Logger logger = LoggerFactory.getLogger(FirebaseConfig.class);
    private static final String CREDENTIALS_FILE = "football-club-management-d22f6-firebase-adminsdk-fbsvc-055322f428.json";
    private static volatile Firestore firestoreInstance;

    static {
        initialize();
    }

    public static synchronized void initialize() {
        if (!FirebaseApp.getApps().isEmpty()) {
            if (firestoreInstance == null) {
                firestoreInstance = FirestoreClient.getFirestore();
            }
            return;
        }

        try (InputStream serviceAccount = FirebaseConfig.class.getClassLoader().getResourceAsStream(CREDENTIALS_FILE)) {
            if (serviceAccount == null) {
                logger.error("Firebase credentials file '{}' not found in resources.", CREDENTIALS_FILE);
                throw new IllegalStateException("Firebase credentials were not found in application resources.");
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setProjectId("football-club-management-d22f6")
                    .build();

            FirebaseApp.initializeApp(options);
            firestoreInstance = FirestoreClient.getFirestore();
            logger.info("Firebase Firestore initialized successfully for project: football-club-management-d22f6");
        } catch (Exception e) {
            logger.error("Firebase initialization failed: {}", e.getMessage(), e);
            throw new IllegalStateException("Firebase initialization failed", e);
        }
    }

    public static Firestore getFirestore() {
        if (firestoreInstance == null) {
            initialize();
        }
        return firestoreInstance;
    }
}
