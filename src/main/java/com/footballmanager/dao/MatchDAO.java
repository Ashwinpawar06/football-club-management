package com.footballmanager.dao;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.BattingScore;
import com.footballmanager.model.BowlingFigure;
import com.footballmanager.model.Match;
import com.footballmanager.model.MatchInnings;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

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
                Match m = mapMatch(doc);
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
                    Match match = mapMatch(doc); normalizeMatch(match, doc); unique.put(doc.getId(), match);
                }
            }
            if (teamNames != null) for (String team : teamNames) {
                if (team == null || team.isBlank()) continue;
                for (String field : List.of("teamAName", "teamBName", "teamA", "teamB")) {
                    for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                            .whereEqualTo(field, team).get().get().getDocuments()) {
                        Match match = mapMatch(doc); normalizeMatch(match, doc); unique.put(doc.getId(), match);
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
                Match m = mapMatch(doc);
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
            if (match.getMatchId() <= 0) {
                match.setMatchId((int) (System.currentTimeMillis() % Integer.MAX_VALUE));
            }
            String docId = String.valueOf(match.getMatchId());
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("matchId", match.getMatchId());
            data.put("clubId", safe(match.getClubId()));
            data.put("clubName", safe(match.getClubName()));
            data.put("tournamentId", match.getTournamentId());
            data.put("tournamentName", safe(match.getTournamentName()));
            data.put("category", safe(match.getCategory()));
            data.put("createdByRole", safe(match.getCreatedByRole()));
            data.put("teamAId", match.getTeamAId());
            data.put("teamAName", safe(match.getTeamAName()));
            data.put("homeClubName", safe(match.getHomeClubName()));
            data.put("teamBId", match.getTeamBId());
            data.put("teamBName", safe(match.getTeamBName()));
            data.put("awayClubName", safe(match.getAwayClubName()));
            data.put("locationId", match.getLocationId());
            data.put("venueName", safe(match.getVenueName()));
            data.put("matchDate", match.getMatchDate() == null ? "" : match.getMatchDate().toString());
            data.put("format", safe(match.getFormat()));
            data.put("status", safe(match.getStatus()));
            data.put("resultSummary", safe(match.getResultSummary()));
            data.put("currentScoreTeamA", safe(match.getCurrentScoreTeamA()));
            data.put("currentScoreTeamB", safe(match.getCurrentScoreTeamB()));
            getFirestore().collection(COLLECTION_NAME).document(docId).set(data).get();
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
        if (m == null) return;
        if (m.getTeamAName() == null && doc.contains("teamA")) {
            m.setTeamAName(doc.getString("teamA"));
        }
        if (m.getTeamBName() == null && doc.contains("teamB")) {
            m.setTeamBName(doc.getString("teamB"));
        }
    }

    private Match mapMatch(DocumentSnapshot doc) {
        Match match = new Match();
        match.setMatchId(intValue(doc.get("matchId")));
        match.setClubId(stringValue(doc, "clubId"));
        match.setClubName(stringValue(doc, "clubName"));
        match.setTournamentId(intValue(doc.get("tournamentId")));
        match.setTournamentName(stringValue(doc, "tournamentName"));
        match.setCategory(stringValue(doc, "category"));
        match.setCreatedByRole(stringValue(doc, "createdByRole"));
        match.setTeamAId(intValue(doc.get("teamAId")));
        match.setTeamAName(firstValue(doc, "teamAName", "teamA"));
        match.setHomeClubName(stringValue(doc, "homeClubName"));
        match.setTeamBId(intValue(doc.get("teamBId")));
        match.setTeamBName(firstValue(doc, "teamBName", "teamB"));
        match.setAwayClubName(stringValue(doc, "awayClubName"));
        match.setLocationId(intValue(doc.get("locationId")));
        match.setVenueName(firstValue(doc, "venueName", "venue"));
        match.setFormat(defaultValue(stringValue(doc, "format"), "Football"));
        match.setStatus(defaultValue(stringValue(doc, "status"), "SCHEDULED"));
        match.setResultSummary(stringValue(doc, "resultSummary"));
        match.setCurrentScoreTeamA(stringValue(doc, "currentScoreTeamA"));
        match.setCurrentScoreTeamB(stringValue(doc, "currentScoreTeamB"));
        Object date = doc.get("matchDate");
        if (date instanceof com.google.cloud.Timestamp timestamp) {
            match.setMatchDate(LocalDateTime.ofInstant(timestamp.toDate().toInstant(), java.time.ZoneId.systemDefault()));
        } else if (date != null && !date.toString().isBlank()) {
            try { match.setMatchDate(LocalDateTime.parse(date.toString())); } catch (Exception ignored) { }
        }
        return match;
    }

    private String firstValue(DocumentSnapshot doc, String first, String second) {
        String value = stringValue(doc, first);
        return value.isBlank() ? stringValue(doc, second) : value;
    }
    private String stringValue(DocumentSnapshot doc, String field) {
        Object value = doc.get(field);
        return value == null ? "" : value.toString();
    }
    private int intValue(Object value) {
        if (value instanceof Number number) return number.intValue();
        try { return value == null ? 0 : Integer.parseInt(value.toString()); } catch (Exception ignored) { return 0; }
    }
    private String safe(String value) { return value == null ? "" : value.trim(); }
    private String defaultValue(String value, String fallback) { return value == null || value.isBlank() ? fallback : value; }
}
