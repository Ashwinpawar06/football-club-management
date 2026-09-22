package com.footballmanager.controller;

import java.util.List;

import com.footballmanager.dao.PlayerDAO;
import com.footballmanager.model.Playermodel;

public class PlayerController {

    private PlayerDAO dao = new PlayerDAO();

    public static void approveClubJoinRequest(Playermodel player, String clubName) {
        if (player == null) {
            return;
        }
        player.setClubName(clubName);
        player.setRequestStatus("Approved");
        player.setStatus("Active");
    }

    public static boolean hasApprovedClubAssignment(Playermodel player) {
        if (player == null) {
            return false;
        }

        String assignedClub = player.getClubName();
        String requestStatus = player.getRequestStatus();
        String status = player.getStatus();

        return assignedClub != null && !assignedClub.trim().isEmpty()
                && ("Approved".equalsIgnoreCase(requestStatus)
                        || "Active".equalsIgnoreCase(status));
    }

    public static boolean isPlayerVisibleInClub(Playermodel player, String clubName) {
        if (player == null || clubName == null || clubName.trim().isEmpty()) {
            return false;
        }

        String assignedClub = player.getClubName();
        String teamName = player.getTeam();
        String requestStatus = player.getRequestStatus();
        String status = player.getStatus();

        boolean isPendingRequest = assignedClub != null && !assignedClub.trim().isEmpty()
                && ("Pending".equalsIgnoreCase(requestStatus)
                        || "Pending".equalsIgnoreCase(status));

        boolean isApprovedAssignment = hasApprovedClubAssignment(player);

        if (!isPendingRequest && !isApprovedAssignment) {
            return false;
        }

        return clubName.equalsIgnoreCase(assignedClub)
                || clubName.equalsIgnoreCase(teamName);
    }

    public static List<Playermodel> filterPlayersForClub(List<Playermodel> players, String clubName) {
        if (players == null || clubName == null || clubName.trim().isEmpty()) {
            return java.util.Collections.emptyList();
        }

        return players.stream()
                .filter(player -> isPlayerVisibleInClub(player, clubName))
                .toList();
    }

    public boolean saveRegistration(String username, String email, String firebaseUid) {
        return dao.saveRegistration(username, email, firebaseUid);
    }

    public Playermodel getPlayerByEmail(String email) {
        return dao.getPlayerByEmail(email);
    }

    public Playermodel getPlayerByFirebaseUid(String firebaseUid) {
        return dao.getPlayerByFirebaseUid(firebaseUid);
    }

    public Playermodel getPlayerForLogin(String firebaseUid, String email) {
        Playermodel player = dao.getPlayerByFirebaseUid(firebaseUid);
        return player == null ? dao.getPlayerByEmail(email) : player;
    }

    public boolean updateRequestStatus(String playerId, String requestStatus, String status) {
        return dao.updateRequestStatus(playerId, requestStatus, status);
    }

    public boolean savePlayer(String player, String age, String gender, String team, String status, String action) {
        Playermodel p = new Playermodel(player, age, gender, team, status, action);
        return dao.savePlayer(p);
    }

    public List<Playermodel> getPlayers() {
        return dao.getPlayers();
    }

    public List<Playermodel> getPlayersByTeam(String team) {
        return dao.getPlayersByTeam(team);
    }

    public Playermodel getPlayerById(String playerId) {
        return dao.getPlayerById(playerId);
    }

    public boolean updatePlayer(Playermodel player) {
        return dao.updatePlayer(player);
    }

    public boolean updatePlayer(Playermodel player, String oldPlayerId) {
        return dao.updatePlayer(oldPlayerId, player);
    }

    public boolean saveClubJoinRequest(String playerId, String clubName) {
        return dao.saveClubJoinRequest(playerId, clubName);
    }

    public boolean approveClubJoinRequest(String playerId, String clubName) {
        return dao.approveClubJoinRequest(playerId, clubName);
    }

    public List<Playermodel> getPlayersByClub(String clubName) {
        return dao.getPlayersByClub(clubName);
    }

    public boolean deletePlayer(String playerId) {
        return dao.deletePlayer(playerId);
    }
}
