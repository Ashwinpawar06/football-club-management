package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Coach;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class CoachDAO {

    private Firestore db = FirebaseConfig.getFirestore();

    public void saveCoach(Coach coach1){
        try{
            db.collection("Coaches")
            .document(coach1.getEmail())
            .set(coach1)
            .get();

            System.out.println("Data Inserted");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void saveCoachRequest(Coach coach) {
        try {
            db.collection("Coaches")
                    .document(coach.getEmail())
                    .set(coach)
                    .get();
            System.out.println("Coach Request Saved");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean saveClubJoinRequest(String coachId, String clubName) {
        try {
            if (coachId == null || coachId.trim().isEmpty() || clubName == null || clubName.trim().isEmpty()) {
                return false;
            }
            Coach coach = getCoachById(coachId);
            if (coach == null) {
                return false;
            }
            coach.setClubName(clubName.trim());
            coach.setRequestStatus("Pending");
            coach.setStatus("Pending");
            return updateCoach(coachId, coach);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean approveClubJoinRequest(String coachId, String clubName) {
        try {
            if (coachId == null || coachId.trim().isEmpty() || clubName == null || clubName.trim().isEmpty()) {
                return false;
            }
            Coach coach = getCoachById(coachId);
            if (coach == null) {
                return false;
            }
            coach.setClubName(clubName.trim());
            coach.setRequestStatus("Approved");
            coach.setStatus("Active");
            return updateCoach(coachId, coach);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Coach> getCoaches(){
        List<Coach> list = new ArrayList<>();
        try{
            ApiFuture<QuerySnapshot> future = db.collection("Coaches")
                .get();

            QuerySnapshot snapshot = future.get();
            for(DocumentSnapshot doc : snapshot.getDocuments()){
                Coach coach = doc.toObject(Coach.class);
                list.add(coach);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

    public List<Coach> getCoachesByClub(String clubName) {
        List<Coach> list = new ArrayList<>();
        try {
            if (clubName == null || clubName.trim().isEmpty()) {
                return list;
            }
            QuerySnapshot snapshot = db.collection("Coaches")
                    .whereEqualTo("clubName", clubName.trim())
                    .get().get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                Coach coach = doc.toObject(Coach.class);
                if (coach != null) {
                    list.add(coach);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Coach getCoachById(String coachId) {
        try {
            DocumentSnapshot doc = db.collection("Coaches")
                    .document(coachId)
                    .get()
                    .get();
            if (doc.exists()) {
                return doc.toObject(Coach.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateCoach(Coach coach) {
        return updateCoach(coach.getEmail(), coach);
    }

    public boolean updateCoach(String documentId, Coach coach) {
        try {
            if (documentId == null || documentId.trim().isEmpty() || coach == null) {
                return false;
            }
            db.collection("Coaches")
                    .document(documentId.trim())
                    .set(coach)
                    .get();
            System.out.println("Coach Updated");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void deleteCoach(String coachId) {
        try {
            db.collection("Coaches")
                    .document(coachId)
                    .delete()
                    .get();
            System.out.println("Coach Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}