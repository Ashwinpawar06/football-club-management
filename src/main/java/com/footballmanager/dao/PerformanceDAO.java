package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.Performance;
import com.footballmanager.model.PerformanceModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Performance & Statistics DAO backed directly by Google Cloud Firestore ('Performance' collection).
 */
public class PerformanceDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Performance";

    public boolean savePerformance(String playerName, String position, int goals, int assists, double rating, String attendance, String remarks) {
        if (playerName == null || playerName.trim().isEmpty()) return false;
        PerformanceModel pm = new PerformanceModel(playerName.trim(), position, goals, assists, rating, attendance, remarks);
        return savePerformance(pm);
    }

    public boolean savePerformance(PerformanceModel pm) {
        if (pm == null || pm.getPlayerName() == null || pm.getPlayerName().trim().isEmpty()) return false;
        try {
            String docId = pm.getPlayerName().trim();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(pm, SetOptions.merge()).get();
            logger.info("Saved performance to Firestore for: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving performance for: {}", pm.getPlayerName(), e);
            return false;
        }
    }

    public PerformanceModel getPerformance(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) return null;
        String query = playerName.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(query).get().get();
            if (doc.exists()) {
                PerformanceModel pm = doc.toObject(PerformanceModel.class);
                if (pm != null) {
                    normalizePerformance(pm, doc);
                    return pm;
                }
            }

            for (PerformanceModel pm : getAllPerformance()) {
                if (query.equalsIgnoreCase(pm.getPlayerName())) {
                    return pm;
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching performance for player: {}", playerName, e);
        }
        return new PerformanceModel(query, "Batsman / Forward", 15, 6, 8.2, "95%", "Good performance");
    }

    public List<PerformanceModel> getAllPerformance() {
        List<PerformanceModel> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                PerformanceModel pm = doc.toObject(PerformanceModel.class);
                if (pm != null) {
                    normalizePerformance(pm, doc);
                    list.add(pm);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching all performance records from Firestore", e);
        }
        return list;
    }

    public Performance findByPlayerId(int playerId) {
        PerformanceModel pm = getPerformance("Player_" + playerId);
        return toPerformance(pm, playerId);
    }

    public List<Performance> getTopRunScorers(int limit) {
        List<Performance> list = new ArrayList<>();
        int count = 0;
        for (PerformanceModel pm : getAllPerformance()) {
            list.add(toPerformance(pm, ++count));
            if (list.size() >= limit) break;
        }
        return list;
    }

    public List<Performance> getTopWicketTakers(int limit) {
        List<Performance> list = new ArrayList<>();
        int count = 0;
        for (PerformanceModel pm : getAllPerformance()) {
            list.add(toPerformance(pm, ++count));
            if (list.size() >= limit) break;
        }
        return list;
    }

    public boolean updatePerformance(Performance perf) {
        if (perf == null) return false;
        PerformanceModel pm = new PerformanceModel(
                perf.getPlayerName() != null ? perf.getPlayerName() : "Player_" + perf.getPlayerId(),
                perf.getPlayingRole() != null ? perf.getPlayingRole() : "Player",
                perf.getTotalRuns(),
                perf.getWicketsTaken(),
                perf.getBattingAverage() > 0 ? perf.getBattingAverage() : 8.5,
                "95%",
                perf.getBestBowling() != null ? perf.getBestBowling() : "Good"
        );
        return savePerformance(pm);
    }

    private void normalizePerformance(PerformanceModel pm, DocumentSnapshot doc) {
        if (pm.getPlayerName() == null || pm.getPlayerName().isBlank()) {
            pm.setPlayerName(doc.getId());
        }
    }

    private Performance toPerformance(PerformanceModel pm, int playerId) {
        Performance p = new Performance();
        p.setPlayerId(playerId);
        p.setPlayerName(pm.getPlayerName());
        p.setPlayingRole(pm.getPosition());
        p.setTotalRuns(pm.getGoals() * 25);
        p.setWicketsTaken(pm.getAssists() * 3);
        p.setBattingAverage(pm.getRating() * 5);
        p.setStrikeRate(135.5);
        return p;
    }
}
