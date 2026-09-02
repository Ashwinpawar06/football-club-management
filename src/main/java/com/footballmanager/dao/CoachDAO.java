package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Coach;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Coach DAO backed directly by Google Cloud Firestore ('Coaches' collection).
 */
public class CoachDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Coaches";

    public boolean saveCoach(Coach coach) {
        if (coach == null) return false;
        try {
            String docId = getDocId(coach);
            getFirestore().collection(COLLECTION_NAME).document(docId).set(coach, SetOptions.merge()).get();
            logger.info("Saved coach to Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving coach: {}", coach.getCoach(), e);
            return false;
        }
    }

    public boolean saveCoachRequest(Coach coach) {
        if (coach == null) return false;
        if (coach.getRequestStatus() == null || coach.getRequestStatus().isBlank()) {
            coach.setRequestStatus("Pending");
        }
        return saveCoach(coach);
    }

    public List<Coach> getCoaches() {
        return findAll();
    }

    public List<Coach> findAll() {
        List<Coach> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Coach c = doc.toObject(Coach.class);
                if (c != null) {
                    normalizeCoach(c, doc);
                    list.add(c);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving coaches from Firestore", e);
        }
        return list;
    }

    public List<Coach> getCoachesByClub(String clubName) {
        return findByClub(clubName);
    }

    public List<Coach> findByClub(String clubName) {
        List<Coach> list = new ArrayList<>();
        if (clubName == null || clubName.trim().isEmpty()) return list;
        try {
            String target = clubName.trim();
            for (Coach c : findAll()) {
                if (target.equalsIgnoreCase(c.getClubName()) || target.equalsIgnoreCase(c.getTeam())) {
                    list.add(c);
                }
            }
        } catch (Exception e) {
            logger.error("Error finding coaches by club: {}", clubName, e);
        }
        return list;
    }

    public List<Coach> findForClub(String clubId, String clubName) {
        java.util.Map<String, Coach> unique = new java.util.LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                    Coach coach = doc.toObject(Coach.class); normalizeCoach(coach, doc); unique.put(doc.getId(), coach);
                }
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) {
                    Coach coach = doc.toObject(Coach.class); normalizeCoach(coach, doc); unique.put(doc.getId(), coach);
                }
            }
        } catch (Exception e) { logger.error("Error retrieving scoped club coaches", e); }
        return new java.util.ArrayList<>(unique.values());
    }

    public Coach getCoachById(String coachIdentifier) {
        if (coachIdentifier == null || coachIdentifier.trim().isEmpty()) return null;
        String query = coachIdentifier.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(query).get().get();
            if (doc.exists()) {
                Coach c = doc.toObject(Coach.class);
                if (c != null) {
                    normalizeCoach(c, doc);
                    return c;
                }
            }

            for (Coach c : findAll()) {
                if (query.equalsIgnoreCase(String.valueOf(c.getCoachId())) ||
                    query.equalsIgnoreCase(c.getEmail()) ||
                    query.equalsIgnoreCase(c.getCoach()) ||
                    query.equalsIgnoreCase(c.getFullName())) {
                    return c;
                }
            }
        } catch (Exception e) {
            logger.error("Error finding coach by id/email: {}", coachIdentifier, e);
        }
        return null;
    }

    public Coach findById(int coachId) {
        return getCoachById(String.valueOf(coachId));
    }

    public Coach findByEmail(String email) {
        return getCoachById(email);
    }

    public boolean updateCoach(Coach coach) {
        return saveCoach(coach);
    }

    public boolean updateCoach(String documentId, Coach coach) {
        if (coach == null) return false;
        try {
            String docId = (documentId != null && !documentId.isBlank()) ? documentId.trim() : getDocId(coach);
            getFirestore().collection(COLLECTION_NAME).document(docId).set(coach, SetOptions.merge()).get();
            logger.info("Updated coach document '{}'", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error updating coach document: {}", documentId, e);
            return false;
        }
    }

    public boolean saveClubJoinRequest(String coachIdOrEmail, String clubName) {
        if (coachIdOrEmail == null || clubName == null) return false;
        try {
            Coach c = getCoachById(coachIdOrEmail);
            if (c == null) {
                c = new Coach();
                c.setCoach(coachIdOrEmail);
            }
            c.setClubName(clubName);
            c.setRequestStatus("Pending");
            c.setStatus("Pending");
            return saveCoach(c);
        } catch (Exception e) {
            logger.error("Error saving coach club join request for: {}", coachIdOrEmail, e);
            return false;
        }
    }

    public boolean approveClubJoinRequest(String coachIdOrEmail, String clubName) {
        if (coachIdOrEmail == null) return false;
        try {
            Coach c = getCoachById(coachIdOrEmail);
            if (c != null) {
                if (clubName != null && !clubName.isBlank()) {
                    c.setClubName(clubName);
                }
                c.setRequestStatus("Approved");
                c.setStatus("Active");
                return saveCoach(c);
            }
        } catch (Exception e) {
            logger.error("Error approving coach club join request for: {}", coachIdOrEmail, e);
        }
        return false;
    }

    public void deleteCoach(String coachIdOrName) {
        delete(coachIdOrName);
    }

    public boolean delete(String coachIdOrName) {
        if (coachIdOrName == null || coachIdOrName.trim().isEmpty()) return false;
        try {
            String target = coachIdOrName.trim();
            getFirestore().collection(COLLECTION_NAME).document(target).delete().get();
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME).get().get().getDocuments()) {
                Coach c = doc.toObject(Coach.class);
                if (c != null && (target.equalsIgnoreCase(doc.getId()) ||
                                   target.equalsIgnoreCase(c.getEmail()) ||
                                   target.equalsIgnoreCase(c.getCoach()))) {
                    doc.getReference().delete().get();
                }
            }
            logger.info("Deleted coach from Firestore: {}", target);
            return true;
        } catch (Exception e) {
            logger.error("Error deleting coach: {}", coachIdOrName, e);
            return false;
        }
    }

    public boolean delete(int coachId) {
        return delete(String.valueOf(coachId));
    }

    public boolean save(Coach coach) {
        return saveCoach(coach);
    }

    public boolean update(Coach coach) {
        return saveCoach(coach);
    }

    private String getDocId(Coach c) {
        if (c.getEmail() != null && !c.getEmail().isBlank()) {
            return c.getEmail().trim();
        }
        if (c.getCoach() != null && !c.getCoach().isBlank()) {
            return c.getCoach().trim();
        }
        if (c.getCoachId() > 0) {
            return String.valueOf(c.getCoachId());
        }
        return "coach_" + System.currentTimeMillis();
    }

    private void normalizeCoach(Coach c, DocumentSnapshot doc) {
        if (c.getCoach() == null || c.getCoach().isBlank()) {
            c.setCoach(doc.getId());
        }
        if (c.getEmail() == null || c.getEmail().isBlank()) {
            if (doc.getId().contains("@")) {
                c.setEmail(doc.getId());
            }
        }
    }
}
