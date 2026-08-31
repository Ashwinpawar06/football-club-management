package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.Playermodel;

class PlayerClubRequestTest {

    @Test
    void approveClubJoinRequest_should_assign_player_to_selected_club() {
        Playermodel player = new Playermodel("Alex", "alex@example.com", "uid-123");

        PlayerController.approveClubJoinRequest(player, "City United");

        assertEquals("City United", player.getClubName());
        assertEquals("Approved", player.getRequestStatus());
        assertEquals("Active", player.getStatus());
        assertTrue(PlayerController.isPlayerVisibleInClub(player, "City United"));
        assertFalse(PlayerController.isPlayerVisibleInClub(player, "Rivals FC"));
    }

    @Test
    void newly_created_player_without_request_should_not_be_visible_to_club() {
        Playermodel createdPlayer = new Playermodel("Sam", "20", "Male", "U-19 Male", "Pending", "N/A");

        assertEquals("", createdPlayer.getClubName());
        assertFalse(PlayerController.isPlayerVisibleInClub(createdPlayer, "City United"));

        Playermodel requestedPlayer = new Playermodel("Sam", "20", "Male", "U-19 Male", "Pending", "N/A");
        requestedPlayer.setClubName("City United");
        requestedPlayer.setRequestStatus("Pending");
        requestedPlayer.setStatus("Pending");

        assertTrue(PlayerController.isPlayerVisibleInClub(requestedPlayer, "City United"));
    }

    @Test
    void filterPlayersForClub_should_hide_players_not_assigned_to_selected_club() {
        Playermodel clubPlayer = new Playermodel("Ava", "ava@example.com", "uid-ava");
        clubPlayer.setClubName("City United");
        clubPlayer.setRequestStatus("Approved");
        clubPlayer.setStatus("Active");

        Playermodel otherClubPlayer = new Playermodel("Ben", "ben@example.com", "uid-ben");
        otherClubPlayer.setClubName("Rivals FC");
        otherClubPlayer.setRequestStatus("Approved");
        otherClubPlayer.setStatus("Active");

        Playermodel unassignedPlayer = new Playermodel("Cara", "20", "Female", "U-19 Female", "Pending", "N/A");

        java.util.List<Playermodel> players = java.util.List.of(clubPlayer, otherClubPlayer, unassignedPlayer);

        java.util.List<Playermodel> filtered = PlayerController.filterPlayersForClub(players, "City United");

        assertEquals(1, filtered.size());
        assertEquals("Ava", filtered.get(0).getPlayer());
    }

    @Test
    void pending_request_should_not_be_treated_as_approved_assignment() {
        Playermodel pendingRequest = new Playermodel("Morgan", "morgan@example.com", "uid-morgan");
        pendingRequest.setClubName("City United");
        pendingRequest.setTeam("City United");
        pendingRequest.setRequestStatus("Pending");
        pendingRequest.setStatus("Pending");

        assertFalse(PlayerController.hasApprovedClubAssignment(pendingRequest));

        Playermodel approvedRequest = new Playermodel("Morgan", "morgan@example.com", "uid-morgan");
        approvedRequest.setClubName("City United");
        approvedRequest.setTeam("Under 19");
        approvedRequest.setRequestStatus("Approved");
        approvedRequest.setStatus("Active");

        assertTrue(PlayerController.hasApprovedClubAssignment(approvedRequest));
    }

    @Test
    void approved_player_should_keep_club_and_selected_team_separate() {
        Playermodel player = new Playermodel("Jordan", "jordan@example.com", "uid-456");
        player.setClubName("City United");
        player.setTeam("U-19 Boys");

        PlayerController.approveClubJoinRequest(player, "City United");

        assertEquals("City United", player.getClubName());
        assertEquals("U-19 Boys", player.getTeam());
        assertEquals("Approved", player.getRequestStatus());
        assertEquals("Active", player.getStatus());
    }

    @Test
    void approved_player_without_selected_team_should_not_copy_club_name_into_team_field() {
        Playermodel player = new Playermodel("Taylor", "taylor@example.com", "uid-789");

        PlayerController.approveClubJoinRequest(player, "City United");

        assertEquals("City United", player.getClubName());
        assertTrue(player.getTeam() == null || player.getTeam().trim().isEmpty());
        assertEquals("Approved", player.getRequestStatus());
        assertEquals("Active", player.getStatus());
    }
}
