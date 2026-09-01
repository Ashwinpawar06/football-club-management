package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Association;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * State / District Association DAO backed by Google Cloud Firestore ('Associations' collection).
 */
public class AssociationDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Associations";

    public List<Association> findAll() {
        List<Association> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Association assoc = doc.toObject(Association.class);
                if (assoc != null) {
                    if (assoc.getAssociationName() == null || assoc.getAssociationName().isBlank()) {
                        assoc.setAssociationName(doc.getId());
                    }
                    list.add(assoc);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving associations from Firestore", e);
        }
        return list;
    }

    public Association findById(int associationId) {
        for (Association a : findAll()) {
            if (a.getAssociationId() == associationId) return a;
        }
        return null;
    }

    public boolean save(Association assoc) {
        if (assoc == null || assoc.getAssociationName() == null || assoc.getAssociationName().trim().isEmpty()) return false;
        try {
            String docId = assoc.getAssociationName().trim();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(assoc, SetOptions.merge()).get();
            logger.info("Saved association in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving association", e);
            return false;
        }
    }
}
