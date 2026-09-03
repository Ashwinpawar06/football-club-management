package com.footballmanager.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.footballmanager.config.FirebaseConfig;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;

/**
 * Base DAO providing Google Cloud Firestore access and logging.
 */
public abstract class BaseDAO {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    protected Firestore getFirestore() {
        return FirebaseConfig.getFirestore();
    }

    protected CollectionReference getCollection(String collectionName) {
        return getFirestore().collection(collectionName);
    }

    protected DocumentReference getDocument(String collectionName, String documentId) {
        return getCollection(collectionName).document(documentId);
    }
}
