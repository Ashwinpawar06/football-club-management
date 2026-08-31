package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Tournament;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class TournamentDAO {
      private Firestore db = FirebaseConfig.getFirestore();

    public void saveTournament(Tournament tournament){
        try{
            db.collection("Tournaments")
            .document(tournament.getTournament())
            .create(tournament);

            System.out.println("Data Inserted");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public List<Tournament> getTournament(){
        List<Tournament> list = new ArrayList<>();
        try{
            ApiFuture<QuerySnapshot> future = db.collection("Tournaments")
                .get();

            QuerySnapshot snapshot = future.get();
            for(DocumentSnapshot doc : snapshot.getDocuments()){
                Tournament tournament = doc.toObject(Tournament.class);
                list.add(tournament);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

    public Tournament getTournamentById(String tournamentId) {
        try {
            DocumentSnapshot doc = db.collection("Tournaments")
                    .document(tournamentId)
                    .get()
                    .get();
            if (doc.exists()) {
                return doc.toObject(Tournament.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateTournament(Tournament tournament) {
        try {
            db.collection("Tournaments")
                    .document(tournament.getTournament())
                    .set(tournament)
                    .get();
            System.out.println("Tournament Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteTournament(String tournamentId) {
        try {
            db.collection("Tournaments")
                    .document(tournamentId)
                    .delete()
                    .get();
            System.out.println("Tournament Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
