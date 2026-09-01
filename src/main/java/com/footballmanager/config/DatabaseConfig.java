package com.footballmanager.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Database Configuration (Migrated completely to Google Cloud Firestore).
 * All database operations are backed directly by Firebase Firestore.
 */
public class DatabaseConfig {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);

    static {
        logger.info("Initializing Firebase Firestore persistence layer...");
        FirebaseConfig.initialize();
        FirestoreSeeder.seedIfEmpty();
    }

    public static boolean isH2Fallback() {
        return false;
    }

    public static void shutdown() {
        logger.info("Database shutdown complete.");
    }
}
