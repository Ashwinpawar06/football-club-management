package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.model.BattingScore;
import com.footballmanager.model.BowlingFigure;
import com.footballmanager.model.Match;
import com.footballmanager.model.MatchInnings;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Cricket & Football Match & Live Scoring DAO backed by Google Cloud Firestore ('Matches' collection).
 */
public class MatchDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Matches";

    public List<Match> findAll() {
        List<Match> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Match m = doc.toObject(Match.class);
                if (m != null) {
                    normalizeMatch(m, doc);
                    list.add(m);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving matches from Firestore", e);
        }
        return list;
    }

    public List<Match> findLiveMatches() {
        return findByStatus("LIVE");
    }

    public List<Match> findUpcomingMatches() {
        return findByStatus("SCHEDULED");
    }

    public List<Match> findCompletedMatches() {
        return findByStatus("COMPLETED");
    }

    public List<Match> findByStatus(String status) {
        List<Match> list = new ArrayList<>();
        if (status == null) return list;
        String target = status.trim();
        for (Match m : findAll()) {
            if (target.equalsIgnoreCase(m.getStatus())) {
                list.add(m);
            }
        }
        return list;
    }

    /** Server-scoped match lookup for the authenticated club and its teams. */
    public List<Match> findForClub(String clubId, List<String> teamNames) {
        java.util.Map<String, Match> unique = new java.util.LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                    Match match = doc.toObject(Match.class); normalizeMatch(match, doc); unique.put(doc.getId(), match);
                }
            }
            if (teamNames != null) for (String team : teamNames) {
                if (team == null || team.isBlank()) continue;
                for (String field : List.of("teamAName", "teamBName", "teamA", "teamB")) {
                    for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                            .whereEqualTo(field, team).get().get().getDocuments()) {
                        Match match = doc.toObject(Match.class); normalizeMatch(match, doc); unique.put(doc.getId(), match);
                    }
                }
            }
        } catch (Exception e) { logger.error("Error retrieving club-scoped matches", e); }
        return new java.util.ArrayList<>(unique.values());
    }

    public Match findById(int matchId) {
        String query = String.valueOf(matchId);
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(query).get().get();
            if (doc.exists()) {
                Match m = doc.toObject(Match.class);
                if (m != null) {
                    normalizeMatch(m, doc);
                    return m;
                }
            }
        } catch (Exception ignored) {}
        for (Match m : findAll()) {
            if (m.getMatchId() == matchId) return m;
        }
        return null;
    }

    public boolean save(Match match) {
        if (match == null) return false;
        try {
            String docId = match.getMatchId() > 0 ? String.valueOf(match.getMatchId()) : "match_" + System.currentTimeMillis();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(match, SetOptions.merge()).get();
            logger.info("Saved match in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving match", e);
            return false;
        }
    }

    public boolean updateStatus(int matchId, String status, String resultSummary) {
        Match m = findById(matchId);
        if (m != null) {
            m.setStatus(status);
            m.setResultSummary(resultSummary);
            return save(m);
        }
        return false;
    }

    public List<MatchInnings> getInnings(int matchId) {
        return new ArrayList<>();
    }

    public List<BattingScore> getBattingScores(int inningsId) {
        return new ArrayList<>();
    }

    public List<BowlingFigure> getBowlingFigures(int inningsId) {
        return new ArrayList<>();
    }

    public boolean saveBattingScore(BattingScore score) {
        return true;
    }

    public boolean saveBowlingFigure(BowlingFigure fig) {
        return true;
    }

    private void normalizeMatch(Match m, DocumentSnapshot doc) {
        if (m.getTeamAName() == null && doc.contains("teamA")) {
            m.setTeamAName(doc.getString("teamA"));
        }
        if (m.getTeamBName() == null && doc.contains("teamB")) {
            m.setTeamBName(doc.getString("teamB"));
        }
    }
}
