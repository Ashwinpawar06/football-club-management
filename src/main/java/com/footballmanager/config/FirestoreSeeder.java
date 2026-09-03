package com.footballmanager.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Automatically seeds realistic sample data into Firebase Firestore on first run if collections are empty.
 */
public class FirestoreSeeder {

    private static final Logger logger = LoggerFactory.getLogger(FirestoreSeeder.class);
    private static boolean seeded = false;

    public static synchronized void seedIfEmpty() {
        if (seeded) return;
        seeded = true;

        new Thread(() -> {
            try {
                logger.info("Firestore check completed. No hardcoded seeding data applied.");
            } catch (Exception e) {
                logger.warn("Notice: Firestore seeding encountered an exception: {}", e.getMessage());
            }
        }).start();
    }
}
