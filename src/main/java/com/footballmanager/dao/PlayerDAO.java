package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.Player;
import com.footballmanager.model.Playermodel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Cricket & Football Player DAO backed directly by Google Cloud Firestore.
 */
public class PlayerDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Players";

    // =========================================================
    // PLAYERMODEL OPERATIONS
    // =========================================================

    public boolean savePlayer(Playermodel pm) {
        if (pm == null) return false;
        try {
            String docId = getDocumentId(pm);
            getFirestore().collection(COLLECTION_NAME).document(docId).set(pm, SetOptions.merge()).get();
            logger.info("Saved player to Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving player: {}", pm.getPlayer(), e);
            return false;
        }
    }

    public boolean saveRegistration(String username, String email, String firebaseUid) {
        try {
            Playermodel pm = new Playermodel(username, email, firebaseUid);
            String docId = (firebaseUid != null && !firebaseUid.isBlank()) ? firebaseUid.trim() : email.trim();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(pm, SetOptions.merge()).get();
            logger.info("Saved registered player in Firestore: {} (uid: {})", username, docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving player registration for: {}", username, e);
            return false;
        }
    }

    public List<Playermodel> getPlayers() {
        List<Playermodel> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Playermodel pm = doc.toObject(Playermodel.class);
                if (pm != null) {
                    normalizePlayer(pm, doc);
                    list.add(pm);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching all players from Firestore", e);
        }
        return list;
    }

    public List<Playermodel> getPlayersByClub(String clubName) {
        List<Playermodel> list = new ArrayList<>();
        if (clubName == null || clubName.trim().isEmpty()) return list;
        try {
            String target = clubName.trim();
            for (Playermodel p : getPlayers()) {
                if (target.equalsIgnoreCase(p.getClubName()) || target.equalsIgnoreCase(p.getTeam())) {
                    list.add(p);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching players by club: {}", clubName, e);
        }
        return list;
    }

    public List<Playermodel> getPlayersForClub(String clubId, String clubName) {
        java.util.Map<String, Playermodel> unique = new java.util.LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                    Playermodel player = doc.toObject(Playermodel.class); normalizePlayer(player, doc); unique.put(doc.getId(), player);
                }
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) {
                    Playermodel player = doc.toObject(Playermodel.class); normalizePlayer(player, doc); unique.put(doc.getId(), player);
                }
            }
        } catch (Exception e) { logger.error("Error retrieving scoped club players", e); }
        return new java.util.ArrayList<>(unique.values());
    }

    public List<Playermodel> getPlayersByTeam(String teamName) {
        List<Playermodel> list = new ArrayList<>();
        if (teamName == null || teamName.trim().isEmpty()) return list;
        try {
            String target = teamName.trim();
            for (Playermodel p : getPlayers()) {
                if (target.equalsIgnoreCase(p.getTeam())) {
                    list.add(p);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching players by team: {}", teamName, e);
        }
        return list;
    }

    public Playermodel getPlayerById(String idOrName) {
        if (idOrName == null || idOrName.trim().isEmpty()) return null;
        String query = idOrName.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(query).get().get();
            if (doc.exists()) {
                Playermodel pm = doc.toObject(Playermodel.class);
                if (pm != null) {
                    normalizePlayer(pm, doc);
                    return pm;
                }
            }
            // Search by username, player name, email, or firebaseUid
            for (Playermodel p : getPlayers()) {
                if (query.equalsIgnoreCase(p.getFirebaseUid()) ||
                    query.equalsIgnoreCase(p.getEmail()) ||
                    query.equalsIgnoreCase(p.getPlayer()) ||
                    query.equalsIgnoreCase(p.getUsername())) {
                    return p;
                }
            }
        } catch (Exception e) {
            logger.error("Error getting player by id/name: {}", idOrName, e);
        }
        return null;
    }

    public Playermodel getPlayerByEmail(String email) {
        if (email == null || email.trim().isEmpty()) return null;
        String target = email.trim();
        for (Playermodel p : getPlayers()) {
            if (target.equalsIgnoreCase(p.getEmail())) {
                return p;
            }
        }
        return null;
    }

    public Playermodel getPlayerByFirebaseUid(String uid) {
        if (uid == null || uid.trim().isEmpty()) return null;
        String target = uid.trim();
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(target).get().get();
            if (doc.exists()) {
                Playermodel pm = doc.toObject(Playermodel.class);
                if (pm != null) {
                    normalizePlayer(pm, doc);
                    return pm;
                }
            }
        } catch (Exception ignored) {}

        for (Playermodel p : getPlayers()) {
            if (target.equalsIgnoreCase(p.getFirebaseUid()) || target.equalsIgnoreCase(p.getEmail())) {
                return p;
            }
        }
        return null;
    }

    public boolean updatePlayer(Playermodel pm) {
        if (pm == null) return false;
        try {
            String docId = getDocumentId(pm);
            getFirestore().collection(COLLECTION_NAME).document(docId).set(pm, SetOptions.merge()).get();
            logger.info("Updated player in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error updating player: {}", pm.getPlayer(), e);
            return false;
        }
    }

    public boolean updatePlayer(String oldDocId, Playermodel pm) {
        if (pm == null) return false;
        try {
            String docId = (oldDocId != null && !oldDocId.isBlank()) ? oldDocId.trim() : getDocumentId(pm);
            getFirestore().collection(COLLECTION_NAME).document(docId).set(pm, SetOptions.merge()).get();
            logger.info("Updated player with key '{}': {}", docId, pm.getPlayer());
            return true;
        } catch (Exception e) {
            logger.error("Error updating player key: {}", oldDocId, e);
            return false;
        }
    }

    public boolean saveClubJoinRequest(String playerIdOrEmail, String clubName) {
        if (playerIdOrEmail == null || clubName == null) return false;
        try {
            Playermodel pm = getPlayerById(playerIdOrEmail);
            if (pm == null) {
                pm = getPlayerByEmail(playerIdOrEmail);
            }
            if (pm == null) {
                pm = new Playermodel();
                pm.setPlayer(playerIdOrEmail);
                pm.setUsername(playerIdOrEmail);
            }
            pm.setClubName(clubName);
            pm.setRequestStatus("Pending");
            pm.setStatus("Pending");
            return updatePlayer(pm);
        } catch (Exception e) {
            logger.error("Error saving club join request for: {}", playerIdOrEmail, e);
            return false;
        }
    }

    public boolean approveClubJoinRequest(String playerIdOrEmail, String clubName) {
        if (playerIdOrEmail == null) return false;
        try {
            Playermodel pm = getPlayerById(playerIdOrEmail);
            if (pm == null) {
                pm = getPlayerByEmail(playerIdOrEmail);
            }
            if (pm != null) {
                if (clubName != null && !clubName.isBlank()) {
                    pm.setClubName(clubName);
                }
                pm.setRequestStatus("Approved");
                pm.setStatus("Active");
                return updatePlayer(pm);
            }
        } catch (Exception e) {
            logger.error("Error approving club join request for: {}", playerIdOrEmail, e);
        }
        return false;
    }

    public boolean updateRequestStatus(String playerId, String requestStatus, String status) {
        try {
            Playermodel pm = getPlayerById(playerId);
            if (pm != null) {
                if (requestStatus != null) pm.setRequestStatus(requestStatus);
                if (status != null) pm.setStatus(status);
                return updatePlayer(pm);
            }
        } catch (Exception e) {
            logger.error("Error updating request status for: {}", playerId, e);
        }
        return false;
    }

    public boolean deletePlayer(String playerIdOrName) {
        if (playerIdOrName == null || playerIdOrName.trim().isEmpty()) return false;
        try {
            String target = playerIdOrName.trim();
            // Try direct doc delete
            getFirestore().collection(COLLECTION_NAME).document(target).delete().get();
            // Also check if doc exists by name/email
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME).get().get().getDocuments()) {
                Playermodel pm = doc.toObject(Playermodel.class);
                if (pm != null && (target.equalsIgnoreCase(doc.getId()) ||
                                   target.equalsIgnoreCase(pm.getPlayer()) ||
                                   target.equalsIgnoreCase(pm.getEmail()) ||
                                   target.equalsIgnoreCase(pm.getUsername()))) {
                    doc.getReference().delete().get();
                }
            }
            logger.info("Deleted player from Firestore: {}", target);
            return true;
        } catch (Exception e) {
            logger.error("Error deleting player: {}", playerIdOrName, e);
            return false;
        }
    }

    // =========================================================
    // MODEL.PLAYER COMPATIBILITY (BRIDGE)
    // =========================================================

    public List<Player> findAll() {
        List<Player> players = new ArrayList<>();
        for (Playermodel pm : getPlayers()) {
            players.add(toPlayer(pm));
        }
        return players;
    }

    public List<Player> findByClub(String clubName) {
        List<Player> players = new ArrayList<>();
        for (Playermodel pm : getPlayersByClub(clubName)) {
            players.add(toPlayer(pm));
        }
        return players;
    }

    public List<Player> findByTeam(String teamName) {
        List<Player> players = new ArrayList<>();
        for (Playermodel pm : getPlayersByTeam(teamName)) {
            players.add(toPlayer(pm));
        }
        return players;
    }

    public Player findById(int playerId) {
        Playermodel pm = getPlayerById(String.valueOf(playerId));
        return pm != null ? toPlayer(pm) : null;
    }

    public Player findByEmail(String email) {
        Playermodel pm = getPlayerByEmail(email);
        return pm != null ? toPlayer(pm) : null;
    }

    public boolean save(Player player) {
        if (player == null) return false;
        Playermodel pm = new Playermodel(
                player.getFullName(),
                String.valueOf(player.getAge() > 0 ? player.getAge() : 20),
                player.getGender() != null ? player.getGender() : "Male",
                player.getTeam() != null ? player.getTeam() : "",
                player.getStatus() != null ? player.getStatus() : "Active",
                "View"
        );
        pm.setEmail(player.getEmail());
        pm.setClubName(player.getClubName() != null ? player.getClubName() : "");
        return savePlayer(pm);
    }

    public boolean update(Player player) {
        return save(player);
    }

    public boolean delete(int playerId) {
        return deletePlayer(String.valueOf(playerId));
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private String getDocumentId(Playermodel pm) {
        if (pm.getFirebaseUid() != null && !pm.getFirebaseUid().isBlank()) {
            return pm.getFirebaseUid().trim();
        }
        if (pm.getEmail() != null && !pm.getEmail().isBlank()) {
            return pm.getEmail().trim();
        }
        if (pm.getPlayer() != null && !pm.getPlayer().isBlank()) {
            return pm.getPlayer().trim();
        }
        if (pm.getUsername() != null && !pm.getUsername().isBlank()) {
            return pm.getUsername().trim();
        }
        return "player_" + System.currentTimeMillis();
    }

    private void normalizePlayer(Playermodel pm, DocumentSnapshot doc) {
        if (pm.getPlayer() == null || pm.getPlayer().isBlank()) {
            pm.setPlayer(pm.getUsername() != null ? pm.getUsername() : doc.getId());
        }
        if (pm.getUsername() == null || pm.getUsername().isBlank()) {
            pm.setUsername(pm.getPlayer());
        }
        if (pm.getFirebaseUid() == null || pm.getFirebaseUid().isBlank()) {
            pm.setFirebaseUid(doc.getId());
        }
    }

    private Player toPlayer(Playermodel pm) {
        Player p = new Player();
        String name = pm.getPlayer() != null ? pm.getPlayer() : pm.getUsername();
        if (name != null) {
            String[] parts = name.split(" ", 2);
            p.setFirstName(parts[0]);
            p.setLastName(parts.length > 1 ? parts[1] : "");
        }
        p.setEmail(pm.getEmail());
        p.setGender(pm.getGender());
        p.setStatus(pm.getStatus());
        p.setClubName(pm.getClubName());
        p.setTeamName(pm.getTeam());
        try {
            if (pm.getAge() != null && !pm.getAge().isBlank()) {
                p.setJerseyNumber(10);
            }
        } catch (Exception ignored) {}
        return p;
    }
}
