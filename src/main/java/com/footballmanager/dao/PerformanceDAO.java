package com.footballmanager.dao;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.PerformanceModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PerformanceDAO {

    private Firestore db = FirebaseConfig.getFirestore();

    // SAVE / UPDATE PERFORMANCE
    public boolean savePerformance(
            String playerName,
            String position,
            int goals,
            int assists,
            double rating,
            String attendance,
            String remarks
    ) {

        try {

            if (playerName == null ||
                    playerName.trim().isEmpty()) {

                return false;
            }

            Map<String, Object> performance =
                    new HashMap<>();

            performance.put("playerName", playerName);
            performance.put("position", position);
            performance.put("goals", goals);
            performance.put("assists", assists);
            performance.put("rating", rating);
            performance.put("attendance", attendance);
            performance.put("remarks", remarks);

            db.collection("Performance")
                    .document(playerName)
                    .set(performance)
                    .get();

            System.out.println(
                    "Performance saved for: "
                            + playerName
            );

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // GET PERFORMANCE OF ONE PLAYER
    public PerformanceModel getPerformance(
            String playerName
    ) {

        try {

            if (playerName == null ||
                    playerName.trim().isEmpty()) {

                return null;
            }

            DocumentSnapshot doc =
                    db.collection("Performance")
                            .document(playerName)
                            .get()
                            .get();

            if (doc.exists()) {

                String name =
                        doc.getString("playerName");

                String position =
                        doc.getString("position");

                Long goalsValue =
                        doc.getLong("goals");

                Long assistsValue =
                        doc.getLong("assists");

                Double ratingValue =
                        doc.getDouble("rating");

                String attendance =
                        doc.getString("attendance");

                String remarks =
                        doc.getString("remarks");


                int goals =
                        goalsValue != null
                                ? goalsValue.intValue()
                                : 0;

                int assists =
                        assistsValue != null
                                ? assistsValue.intValue()
                                : 0;

                double rating =
                        ratingValue != null
                                ? ratingValue
                                : 0.0;


                return new PerformanceModel(
                        name != null ? name : playerName,
                        position != null ? position : "N/A",
                        goals,
                        assists,
                        rating,
                        attendance != null
                                ? attendance
                                : "Not Rated",
                        remarks != null
                                ? remarks
                                : ""
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    // GET ALL PERFORMANCE
    public List<PerformanceModel> getAllPerformance() {

        List<PerformanceModel> list =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Performance").get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot doc :
                    snapshot.getDocuments()) {

                String name =
                        doc.getString("playerName");

                String position =
                        doc.getString("position");

                Long goalsValue =
                        doc.getLong("goals");

                Long assistsValue =
                        doc.getLong("assists");

                Double ratingValue =
                        doc.getDouble("rating");

                String attendance =
                        doc.getString("attendance");

                String remarks =
                        doc.getString("remarks");


                int goals =
                        goalsValue != null
                                ? goalsValue.intValue()
                                : 0;

                int assists =
                        assistsValue != null
                                ? assistsValue.intValue()
                                : 0;

                double rating =
                        ratingValue != null
                                ? ratingValue
                                : 0.0;


                PerformanceModel performance =
                        new PerformanceModel(
                                name != null
                                        ? name
                                        : doc.getId(),

                                position != null
                                        ? position
                                        : "N/A",

                                goals,
                                assists,
                                rating,

                                attendance != null
                                        ? attendance
                                        : "Not Rated",

                                remarks != null
                                        ? remarks
                                        : ""
                        );

                list.add(performance);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}