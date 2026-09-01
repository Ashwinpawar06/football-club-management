package com.footballmanager.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.footballmanager.model.Attendance;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Cricket & Football Attendance DAO backed by Google Cloud Firestore ('Attendance' collection).
 */
public class AttendanceDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Attendance";

    public boolean recordAttendance(String playerName, String date, String status, String remarks) {
        if (playerName == null || playerName.trim().isEmpty()) return false;
        try {
            String normPlayer = playerName.trim();
            String attDate = (date != null && !date.isBlank()) ? date.trim() : LocalDate.now().toString();
            String normStatus = normalizeStatus(status);
            String docId = normPlayer + "_" + attDate;

            Map<String, Object> data = new HashMap<>();
            data.put("playerName", normPlayer);
            data.put("date", attDate);
            data.put("status", normStatus);
            data.put("remarks", remarks != null ? remarks : "");
            data.put("savedAt", LocalDateTime.now().toString());

            getFirestore().collection(COLLECTION_NAME).document(docId).set(data, SetOptions.merge()).get();
            logger.info("Recorded attendance in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error recording attendance for: {}", playerName, e);
            return false;
        }
    }

    public boolean recordAttendance(int playerId, Integer sessionId, Integer matchId, LocalDate date, String status, String remarks) {
        return recordAttendance("Player_" + playerId, date != null ? date.toString() : LocalDate.now().toString(), status, remarks);
    }

    public List<Map<String, String>> findAttendanceByPlayerName(String playerName) {
        List<Map<String, String>> list = new ArrayList<>();
        if (playerName == null || playerName.trim().isEmpty()) return list;
        try {
            String target = playerName.trim();
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                String docPlayer = doc.getString("playerName");
                if (target.equalsIgnoreCase(docPlayer) || doc.getId().startsWith(target + "_")) {
                    Map<String, String> rec = new HashMap<>();
                    rec.put("date", doc.getString("date") != null ? doc.getString("date") : "");
                    rec.put("status", doc.getString("status") != null ? doc.getString("status") : "");
                    rec.put("remarks", doc.getString("remarks") != null ? doc.getString("remarks") : "");
                    list.add(rec);
                }
            }
            list.sort(Comparator.comparing((Map<String, String> r) -> r.get("date"), Comparator.reverseOrder()));
        } catch (Exception e) {
            logger.error("Error fetching attendance for: {}", playerName, e);
        }
        return list;
    }

    public List<Attendance> findByPlayerId(int playerId) {
        List<Attendance> list = new ArrayList<>();
        for (Map<String, String> m : findAttendanceByPlayerName("Player_" + playerId)) {
            Attendance a = new Attendance();
            a.setPlayerId(playerId);
            a.setPlayerName("Player_" + playerId);
            a.setStatus(m.get("status"));
            a.setRemarks(m.get("remarks"));
            try {
                if (m.get("date") != null && !m.get("date").isBlank()) {
                    a.setAttendanceDate(LocalDate.parse(m.get("date")));
                }
            } catch (Exception ignored) {}
            list.add(a);
        }
        return list;
    }

    public Map<String, Integer> getAttendanceStats(int playerId) {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", 0);
        stats.put("present", 0);
        stats.put("absent", 0);
        stats.put("late", 0);

        for (Map<String, String> r : findAttendanceByPlayerName("Player_" + playerId)) {
            stats.put("total", stats.get("total") + 1);
            String st = r.get("status") != null ? r.get("status").toLowerCase() : "";
            if (st.contains("present")) stats.put("present", stats.get("present") + 1);
            else if (st.contains("absent")) stats.put("absent", stats.get("absent") + 1);
            else if (st.contains("late")) stats.put("late", stats.get("late") + 1);
        }
        return stats;
    }

    private String normalizeStatus(String input) {
        if (input == null || input.isBlank()) return "Present";
        String lower = input.trim().toLowerCase(Locale.ROOT);
        if (lower.startsWith("p")) return "Present";
        if (lower.startsWith("a")) return "Absent";
        if (lower.startsWith("l")) return "Late";
        return input.trim();
    }
}
