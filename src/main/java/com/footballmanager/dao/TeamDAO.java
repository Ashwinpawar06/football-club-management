package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Team;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Team Squad Data Access Object backed by Google Cloud Firestore ('Teams' collection).
 */
public class TeamDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Teams";

    public List<Team> findAll() {
        List<Team> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Team t = doc.toObject(Team.class);
                if (t != null) {
                    if (t.getTeamName() == null || t.getTeamName().isBlank()) {
                        t.setTeamName(doc.getId());
                    }
                    list.add(t);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving all teams from Firestore", e);
        }
        return list;
    }

    public List<Team> findByClubId(int clubId) {
        return findAll();
    }

    public List<Team> findForClub(String clubId, String clubName) {
        java.util.Map<String, Team> unique = new java.util.LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) unique.put(doc.getId(), doc.toObject(Team.class));
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) unique.put(doc.getId(), doc.toObject(Team.class));
            }
        } catch (Exception e) { logger.error("Error retrieving scoped club teams", e); }
        return new java.util.ArrayList<>(unique.values());
    }

    public Team findById(int teamId) {
        for (Team t : findAll()) {
            if (t.getTeamId() == teamId) return t;
        }
        return null;
    }

    public boolean save(Team team) {
        if (team == null || team.getTeamName() == null || team.getTeamName().trim().isEmpty()) return false;
        try {
            String docId = team.getTeamName().trim();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(team, SetOptions.merge()).get();
            logger.info("Saved team to Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving team: {}", team.getTeamName(), e);
            return false;
        }
    }
}
