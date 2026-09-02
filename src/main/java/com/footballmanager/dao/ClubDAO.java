package com.footballmanager.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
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

    /** Resolves only the club owned by the authenticated Club Admin. */
    public Club findForAdmin(String clubId, String userId, String email) {
        try {
            if (clubId != null && !clubId.isBlank()) {
                DocumentSnapshot direct = getFirestore().collection(COLLECTION_NAME).document(clubId.trim()).get().get();
                if (direct.exists()) { Club club = direct.toObject(Club.class); normalizeClub(club, direct); return club; }
            }
            if (userId != null && !userId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("adminUserId", userId.trim()).limit(1).get().get().getDocuments()) {
                    Club club = doc.toObject(Club.class); normalizeClub(club, doc); return club;
                }
            }
            if (email != null && !email.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("email", email.trim()).limit(1).get().get().getDocuments()) {
                    Club club = doc.toObject(Club.class); normalizeClub(club, doc); return club;
                }
            }
        } catch (Exception e) {
            logger.error("Could not resolve club for authenticated admin", e);
        }
        return null;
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
            if (club.getAffiliationStatus() == null || club.getAffiliationStatus().isBlank()) {
                club.setAffiliationStatus(club.getStatus());
            }
            if (club.getCreatedAt() == null || club.getCreatedAt().isBlank()) {
                club.setCreatedAt(LocalDateTime.now().toString());
            }
            getFirestore().collection(COLLECTION_NAME).document(docId).set(club, SetOptions.merge()).get();
            logger.info("Saved club in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving club: {}", club.getClubName(), e);
            return false;
        }
    }

    public boolean saveClub(Club club, String originalDocumentId) {
        if (!saveClub(club)) {
            return false;
        }
        if (originalDocumentId != null
                && !originalDocumentId.isBlank()
                && !originalDocumentId.trim().equals(club.getClubName().trim())) {
            try {
                getFirestore().collection(COLLECTION_NAME).document(originalDocumentId.trim()).delete().get();
            } catch (Exception e) {
                logger.error("Saved renamed club but could not remove old document: {}", originalDocumentId, e);
                return false;
            }
        }
        return true;
    }

    public boolean renewAffiliation(Club club, LocalDate renewalDate) {
        if (club == null || renewalDate == null) {
            return false;
        }
        club.setRenewalDate(renewalDate.toString());
        club.setAffiliationStatus("Affiliated");
        club.setStatus("Active");
        return saveClub(club);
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
        c.setDocumentId(doc.getId());
        if (c.getClubName() == null || c.getClubName().isBlank()) {
            c.setClubName(doc.getId());
        }
        if (c.getStatus() == null || c.getStatus().isBlank()) {
            c.setStatus("Approved");
        }
        if (c.getAffiliationStatus() == null || c.getAffiliationStatus().isBlank()) {
            c.setAffiliationStatus(c.getStatus());
        }
        if (c.getCity() == null || c.getCity().isBlank()) {
            c.setCity(c.getLocation());
        }
    }
}
