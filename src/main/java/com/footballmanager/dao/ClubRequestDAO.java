package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Club;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class ClubRequestDAO {

    private final Firestore db = FirebaseConfig.getFirestore();

    // =========================================================
    // SAVE CLUB REQUEST
    // =========================================================

    public boolean saveClub(Club club) {

        try {

            if (club == null) {
                System.out.println("Club is null");
                return false;
            }

            if (club.getClubName() == null ||
                club.getClubName().trim().isEmpty()) {

                System.out.println("Club name is empty");
                return false;
            }

            String documentId = club.getClubName().trim();

            db.collection("Clubs")
                    .document(documentId)
                    .set(club)
                    .get();

            System.out.println(
                    "Club request saved successfully: "
                    + documentId
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error saving club request:"
            );

            e.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // GET ALL CLUBS
    // =========================================================

    public List<Club> getClubs() {

        List<Club> clubs = new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Clubs").get();

            QuerySnapshot snapshot = future.get();

            System.out.println(
                    "Number of club documents found: "
                    + snapshot.size()
            );

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                Club club =
                        document.toObject(Club.class);

                if (club != null) {

                    clubs.add(club);

                    System.out.println(
                            "Club loaded: "
                            + club.getClubName()
                            + " | Status: "
                            + club.getStatus()
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error loading clubs from Firebase:"
            );

            e.printStackTrace();
        }

        return clubs;
    }

    // =========================================================
    // UPDATE CLUB STATUS
    // =========================================================

    public boolean updateClubStatus(
            Club club,
            String status) {

        try {

            if (club == null) {

                System.out.println(
                        "Cannot update status: club is null"
                );

                return false;
            }

            if (club.getClubName() == null ||
                club.getClubName().trim().isEmpty()) {

                System.out.println(
                        "Cannot update status: club name is empty"
                );

                return false;
            }

            if (status == null ||
                status.trim().isEmpty()) {

                System.out.println(
                        "Cannot update status: status is empty"
                );

                return false;
            }

            String documentId =
                    club.getClubName().trim();

            db.collection("Clubs")
                    .document(documentId)
                    .update(
                            "status",
                            status
                    )
                    .get();

            System.out.println(
                    "Club status updated successfully: "
                    + documentId
                    + " -> "
                    + status
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error updating club status:"
            );

            e.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // GET CLUB BY ID
    // =========================================================

    public Club getClubById(String clubId) {

        try {

            if (clubId == null ||
                clubId.trim().isEmpty()) {

                return null;
            }

            DocumentSnapshot document =
                    db.collection("Clubs")
                            .document(clubId.trim())
                            .get()
                            .get();

            if (document.exists()) {

                return document.toObject(Club.class);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // =========================================================
    // DELETE CLUB
    // =========================================================

    public boolean deleteClub(String clubId) {

        try {

            if (clubId == null ||
                clubId.trim().isEmpty()) {

                return false;
            }

            db.collection("Clubs")
                    .document(clubId.trim())
                    .delete()
                    .get();

            System.out.println(
                    "Club deleted: " + clubId
            );

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}