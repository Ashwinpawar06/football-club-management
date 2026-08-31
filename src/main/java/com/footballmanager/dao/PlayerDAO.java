package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.List;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Playermodel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class PlayerDAO {

    private Firestore db = FirebaseConfig.getFirestore();

    public boolean savePlayer(Playermodel player) {
        try {
            if (player == null || player.getPlayer() == null || player.getPlayer().trim().isEmpty()) {
                return false;
            }
                db.collection("Players")
                    .document(player.getPlayer())
                    .set(player)
                    .get();
            System.out.println("Player Inserted");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Playermodel> getPlayers() {
        List<Playermodel> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("Players").get();
            QuerySnapshot snapshot = future.get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                Playermodel player = doc.toObject(Playermodel.class);
                list.add(player);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Playermodel> getPlayersByTeam(String team) {
        List<Playermodel> list = new ArrayList<>();
        try {
            if (team == null || team.trim().isEmpty()) return list;
            QuerySnapshot snapshot = db.collection("Players")
                    .whereEqualTo("team", team.trim())
                    .get().get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                Playermodel player = doc.toObject(Playermodel.class);
                if (player != null && ("Approved".equalsIgnoreCase(player.getRequestStatus())
                        || "Active".equalsIgnoreCase(player.getStatus()))) {
                    list.add(player);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

        public boolean saveRegistration(String username, String email, String firebaseUid) {
        try {
            if (username == null || username.trim().isEmpty() || email == null || email.trim().isEmpty()
                || firebaseUid == null || firebaseUid.trim().isEmpty()) {
                return false;
            }
            db.collection("Players").document(firebaseUid.trim())
                .set(new Playermodel(username.trim(), email.trim(), firebaseUid.trim())).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Playermodel getPlayerByEmail(String email) {
        try {
            if (email == null || email.trim().isEmpty()) return null;
            QuerySnapshot snapshot = db.collection("Players")
                    .whereEqualTo("email", email.trim()).limit(1).get().get();
            if (!snapshot.isEmpty()) return snapshot.getDocuments().get(0).toObject(Playermodel.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Playermodel getPlayerByFirebaseUid(String firebaseUid) {
        try {
            if (firebaseUid == null || firebaseUid.trim().isEmpty()) return null;
            DocumentSnapshot document = db.collection("Players").document(firebaseUid.trim()).get().get();
            if (document.exists()) return document.toObject(Playermodel.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateRequestStatus(String playerId, String requestStatus, String status) {
        try {
            if (playerId == null || playerId.trim().isEmpty()) return false;
            db.collection("Players").document(playerId).update(
                    "requestStatus", requestStatus, "status", status).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean saveClubJoinRequest(String playerId, String clubName) {
        try {
            if (playerId == null || playerId.trim().isEmpty() || clubName == null || clubName.trim().isEmpty()) {
                return false;
            }
            Playermodel player = getPlayerById(playerId);
            if (player == null) {
                return false;
            }
            player.setClubName(clubName.trim());
            player.setRequestStatus("Pending");
            player.setStatus("Pending");
            return updatePlayer(playerId, player);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean approveClubJoinRequest(String playerId, String clubName) {
        try {
            if (playerId == null || playerId.trim().isEmpty() || clubName == null || clubName.trim().isEmpty()) {
                return false;
            }
            Playermodel player = getPlayerById(playerId);
            if (player == null) {
                return false;
            }
            player.setClubName(clubName.trim());
            player.setRequestStatus("Approved");
            player.setStatus("Active");
            return updatePlayer(playerId, player);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Playermodel> getPlayersByClub(String clubName) {
        List<Playermodel> list = new ArrayList<>();
        try {
            if (clubName == null || clubName.trim().isEmpty()) {
                return list;
            }
            QuerySnapshot snapshot = db.collection("Players")
                    .whereEqualTo("clubName", clubName.trim())
                    .get().get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                Playermodel player = doc.toObject(Playermodel.class);
                if (player != null) {
                    list.add(player);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Playermodel getPlayerById(String playerId) {
        try {
            DocumentSnapshot doc = db.collection("Players")
                    .document(playerId)
                    .get()
                    .get();
            if (doc.exists()) {
                return doc.toObject(Playermodel.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updatePlayer(Playermodel player) {
        return updatePlayer(player == null ? null : player.getPlayer(), player);
    }

    public boolean updatePlayer(String oldPlayerId, Playermodel player) {
        try {
            if (player == null || player.getPlayer() == null || player.getPlayer().trim().isEmpty()
                    || oldPlayerId == null || oldPlayerId.trim().isEmpty()) {
                return false;
            }
                String documentId = player.getFirebaseUid() == null || player.getFirebaseUid().trim().isEmpty()
                    ? oldPlayerId : player.getFirebaseUid().trim();
                db.collection("Players")
                    .document(documentId)
                    .set(player)
                    .get();
                if (!oldPlayerId.equals(documentId)) {
                db.collection("Players").document(oldPlayerId).delete().get();
            }
            System.out.println("Player Updated");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePlayer(String playerId) {
        try {
            if (playerId == null || playerId.trim().isEmpty()) {
                return false;
            }
            db.collection("Players")
                    .document(playerId)
                    .delete()
                    .get();
            System.out.println("Player Deleted");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
