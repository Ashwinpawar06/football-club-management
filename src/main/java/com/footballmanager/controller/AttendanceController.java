package com.footballmanager.controller;

import com.footballmanager.config.FirebaseConfig;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AttendanceController {

    private final Firestore db = FirebaseConfig.getFirestore();

    public String normalizeStatus(String input) {
        if (input == null) {
            return "Unknown";
        }

        String normalized = input.trim();
        if (normalized.isEmpty()) {
            return "Unknown";
        }

        switch (normalized.toLowerCase(Locale.ROOT)) {
            case "present":
            case "p":
                return "Present";
            case "absent":
            case "a":
                return "Absent";
            case "late":
            case "l":
                return "Late";
            default:
                return "Unknown";
        }
    }

    public boolean savePlayerAttendance(String playerName, String date, String status) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return false;
        }

        String normalizedPlayer = playerName.trim();
        String attendanceDate = date == null || date.trim().isEmpty()
                ? LocalDate.now().toString()
                : date.trim();
        String normalizedStatus = normalizeStatus(status);

        if ("Unknown".equals(normalizedStatus)) {
            return false;
        }

        try {
            String attendanceId = normalizedPlayer + "_" + attendanceDate;
            Map<String, Object> attendance = new HashMap<>();
            attendance.put("playerName", normalizedPlayer);
            attendance.put("date", attendanceDate);
            attendance.put("status", normalizedStatus);
            attendance.put("savedAt", LocalDateTime.now().toString());

            db.collection("Attendance")
                    .document(attendanceId)
                    .set(attendance)
                    .get();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String, String>> getAttendanceByPlayer(String playerName) {
        List<Map<String, String>> list = new ArrayList<>();
        if (playerName == null || playerName.trim().isEmpty()) {
            return list;
        }

        try {
            QuerySnapshot snapshot = db.collection("Attendance")
                    .whereEqualTo("playerName", playerName.trim())
                    .get()
                    .get();

            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                String date = doc.getString("date");
                String status = doc.getString("status");
                if (date == null || date.trim().isEmpty() || status == null || status.trim().isEmpty()) {
                    continue;
                }

                Map<String, String> record = new HashMap<>();
                record.put("date", date);
                record.put("status", status);
                list.add(record);
            }

            list.sort(Comparator.comparing((Map<String, String> record) -> record.get("date"),
                    Comparator.reverseOrder()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
