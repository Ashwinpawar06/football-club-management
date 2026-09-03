package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.Tournament;
import com.footballmanager.model.TournamentPoints;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;
import com.google.cloud.Timestamp;

/**
 * Enterprise Tournament & Standings DAO backed by Google Cloud Firestore.
 */
public class TournamentDAO extends BaseDAO {

    private static final String TOURNAMENT_COLLECTION = "Tournaments";
    private static final String POINTS_COLLECTION = "TournamentPoints";

    public List<Tournament> getTournament() {
        return findAll();
    }

    public List<Tournament> findAll() {
        List<Tournament> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(TOURNAMENT_COLLECTION).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Tournament t = doc.toObject(Tournament.class);
                if (t != null) {
                    normalizeTournament(t, doc);
                    list.add(t);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving tournaments from Firestore", e);
        }
        return list;
    }

    public Tournament getTournamentById(String tournamentIdStr) {
        if (tournamentIdStr == null || tournamentIdStr.trim().isEmpty()) return null;
        String query = tournamentIdStr.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(TOURNAMENT_COLLECTION).document(query).get().get();
            if (doc.exists()) {
                Tournament t = doc.toObject(Tournament.class);
                if (t != null) {
                    normalizeTournament(t, doc);
                    return t;
                }
            }

            for (Tournament t : findAll()) {
                if (query.equalsIgnoreCase(String.valueOf(t.getTournamentId())) ||
                    query.equalsIgnoreCase(t.getTournament()) ||
                    query.equalsIgnoreCase(t.getName())) {
                    return t;
                }
            }
        } catch (Exception e) {
            logger.error("Error finding tournament by ID/Name: {}", tournamentIdStr, e);
        }
        return null;
    }

    public Tournament findById(int tournamentId) {
        return getTournamentById(String.valueOf(tournamentId));
    }

    public Tournament findByName(String name) {
        return getTournamentById(name);
    }

    public boolean saveTournament(Tournament tournament) {
        if (tournament == null) return false;
        try {
            String docId = getDocId(tournament);
            tournament.setStatus(tournament.getNormalizedStatus());
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("tournamentId", tournament.getTournamentId());
            data.put("associationId", tournament.getAssociationId());
            data.put("associationName", value(tournament.getAssociationName()));
            data.put("tournament", tournament.getName());
            data.put("name", tournament.getName());
            data.put("format", value(tournament.getFormat()));
            data.put("start", value(tournament.getStart()));
            data.put("end", value(tournament.getEnd()));
            data.put("venue", value(tournament.getVenue()));
            data.put("teams", value(tournament.getTeams()));
            data.put("status", tournament.getStatus());
            data.put("updatedAt", Timestamp.now());
            getFirestore().collection(TOURNAMENT_COLLECTION).document(docId)
                    .set(data, SetOptions.merge()).get();
            logger.info("Saved tournament in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving tournament: {}", tournament.getTournament(), e);
            return false;
        }
    }

    public void updateTournament(Tournament tournament) {
        saveTournament(tournament);
    }

    public void deleteTournament(String tournamentIdStr) {
        if (tournamentIdStr == null || tournamentIdStr.trim().isEmpty()) return;
        try {
            String target = tournamentIdStr.trim();
            getFirestore().collection(TOURNAMENT_COLLECTION).document(target).delete().get();
            for (QueryDocumentSnapshot doc : getFirestore().collection(TOURNAMENT_COLLECTION).get().get().getDocuments()) {
                Tournament t = doc.toObject(Tournament.class);
                if (t != null && (target.equalsIgnoreCase(doc.getId()) ||
                                   target.equalsIgnoreCase(t.getTournament()) ||
                                   target.equalsIgnoreCase(t.getName()) ||
                                   target.equalsIgnoreCase(String.valueOf(t.getTournamentId())))) {
                    doc.getReference().delete().get();
                }
            }
            logger.info("Deleted tournament from Firestore: {}", target);
        } catch (Exception e) {
            logger.error("Error deleting tournament: {}", tournamentIdStr, e);
        }
    }

    public List<TournamentPoints> getPointsTable(int tournamentId) {
        List<TournamentPoints> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(POINTS_COLLECTION).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                TournamentPoints tp = doc.toObject(TournamentPoints.class);
                if (tp != null && (tp.getTournamentId() == tournamentId || tournamentId == 0)) {
                    list.add(tp);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving points table for tournament: {}", tournamentId, e);
        }
        return list;
    }

    public boolean saveTournamentPoints(TournamentPoints tp) {
        if (tp == null) return false;
        try {
            String docId = (tp.getTournamentName() != null ? tp.getTournamentName().trim() : "tour")
                    + "_" + (tp.getTeamName() != null ? tp.getTeamName().trim() : "team");
            getFirestore().collection(POINTS_COLLECTION).document(docId).set(tp, SetOptions.merge()).get();
            return true;
        } catch (Exception e) {
            logger.error("Error saving tournament points", e);
            return false;
        }
    }

    private String getDocId(Tournament t) {
        if (t.getTournament() != null && !t.getTournament().isBlank()) {
            return t.getTournament().trim();
        }
        if (t.getName() != null && !t.getName().isBlank()) {
            return t.getName().trim();
        }
        if (t.getTournamentId() > 0) {
            return String.valueOf(t.getTournamentId());
        }
        return "tournament_" + System.currentTimeMillis();
    }

    private String value(String text) {
        return text == null ? "" : text.trim();
    }

    private void normalizeTournament(Tournament t, DocumentSnapshot doc) {
        if (t.getTournament() == null || t.getTournament().isBlank()) {
            t.setTournament(t.getName() != null ? t.getName() : doc.getId());
        }
        if (t.getName() == null || t.getName().isBlank()) {
            t.setName(t.getTournament());
        }
        if (t.getStatus() == null || t.getStatus().isBlank()) {
            t.setStatus("Upcoming");
        }
        if (t.getFormat() == null || t.getFormat().isBlank()) {
            t.setFormat("T20");
        }
    }
}
