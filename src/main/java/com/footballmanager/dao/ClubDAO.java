package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Club;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Cricket & Football Club DAO backed directly by Google Cloud Firestore ('Clubs' collection).
 */
public class ClubDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Clubs";

    public List<Club> findAll() {
        List<Club> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Club club = doc.toObject(Club.class);
                if (club != null) {
                    normalizeClub(club, doc);
                    list.add(club);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving all clubs from Firestore", e);
        }
        return list;
    }

    public List<Club> getClubs() {
        return findAll();
    }

    public List<Club> findApprovedClubs() {
        return findByStatus("Approved");
    }

    public List<Club> findPendingRequests() {
        return findByStatus("Pending");
    }

    public List<Club> findByStatus(String status) {
        List<Club> list = new ArrayList<>();
        if (status == null) return list;
        String targetStatus = status.trim();
        for (Club c : findAll()) {
            if (targetStatus.equalsIgnoreCase(c.getStatus())) {
                list.add(c);
            }
        }
        return list;
    }

    public Club findById(int clubId) {
        return findByName(String.valueOf(clubId));
    }

    public Club getClubById(String clubIdOrName) {
        return findByName(clubIdOrName);
    }

    public Club findByName(String name) {
        if (name == null || name.trim().isEmpty()) return null;
        String target = name.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(target).get().get();
            if (doc.exists()) {
                Club club = doc.toObject(Club.class);
                if (club != null) {
                    normalizeClub(club, doc);
                    return club;
                }
            }
            for (Club c : findAll()) {
                if (target.equalsIgnoreCase(c.getClubName()) ||
                    target.equalsIgnoreCase(String.valueOf(c.getClubId()))) {
                    return c;
                }
            }
        } catch (Exception e) {
            logger.error("Error finding club by name: {}", name, e);
        }
        return null;
    }

    public boolean save(Club club) {
        return saveClub(club);
    }

    public boolean saveClub(Club club) {
        if (club == null || club.getClubName() == null || club.getClubName().trim().isEmpty()) {
            return false;
        }
        try {
            String docId = club.getClubName().trim();
            if (club.getStatus() == null || club.getStatus().isBlank()) {
                club.setStatus("Approved");
            }
            getFirestore().collection(COLLECTION_NAME).document(docId).set(club, SetOptions.merge()).get();
            logger.info("Saved club in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving club: {}", club.getClubName(), e);
            return false;
        }
    }

    public boolean update(Club club) {
        return saveClub(club);
    }

    public boolean updateClubStatus(Club club, String status) {
        if (club == null || status == null) return false;
        club.setStatus(status);
        return saveClub(club);
    }

    public boolean updateStatus(int clubId, String status) {
        Club c = findById(clubId);
        if (c != null) {
            return updateClubStatus(c, status);
        }
        return false;
    }

    public boolean delete(int clubId) {
        return deleteClub(String.valueOf(clubId));
    }

    public boolean deleteClub(String clubNameOrId) {
        if (clubNameOrId == null || clubNameOrId.trim().isEmpty()) return false;
        try {
            String target = clubNameOrId.trim();
            getFirestore().collection(COLLECTION_NAME).document(target).delete().get();
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME).get().get().getDocuments()) {
                Club c = doc.toObject(Club.class);
                if (c != null && (target.equalsIgnoreCase(doc.getId()) ||
                                   target.equalsIgnoreCase(c.getClubName()))) {
                    doc.getReference().delete().get();
                }
            }
            logger.info("Deleted club from Firestore: {}", target);
            return true;
        } catch (Exception e) {
            logger.error("Error deleting club: {}", clubNameOrId, e);
            return false;
        }
    }

    private void normalizeClub(Club c, DocumentSnapshot doc) {
        if (c.getClubName() == null || c.getClubName().isBlank()) {
            c.setClubName(doc.getId());
        }
        if (c.getStatus() == null || c.getStatus().isBlank()) {
            c.setStatus("Approved");
        }
    }
}
