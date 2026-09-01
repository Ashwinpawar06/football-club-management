package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Location;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Location / Cricket Ground DAO backed by Google Cloud Firestore ('Locations' collection).
 */
public class LocationDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Locations";

    public List<Location> findAll() {
        List<Location> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Location loc = doc.toObject(Location.class);
                if (loc != null) {
                    if (loc.getVenueName() == null || loc.getVenueName().isBlank()) {
                        loc.setVenueName(doc.getId());
                    }
                    list.add(loc);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving locations from Firestore", e);
        }
        return list;
    }

    public Location findById(int locationId) {
        for (Location loc : findAll()) {
            if (loc.getLocationId() == locationId) return loc;
        }
        return null;
    }

    public boolean save(Location loc) {
        if (loc == null || loc.getVenueName() == null || loc.getVenueName().trim().isEmpty()) return false;
        try {
            String docId = loc.getVenueName().trim();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(loc, SetOptions.merge()).get();
            logger.info("Saved location in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving location: {}", loc.getVenueName(), e);
            return false;
        }
    }
}
