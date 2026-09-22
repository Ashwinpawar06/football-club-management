package com.footballmanager.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.Club;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Team;

class AssociationDashboardDAOTest {

    @Test
    void playersPerClubUsesDirectClubAndLegacyTeamAssignments() {
        Club city = new Club();
        city.setClubName("City FC");

        Playermodel direct = new Playermodel();
        direct.setClubName("city fc");

        Playermodel legacy = new Playermodel();
        legacy.setTeam("City Seniors");

        Team team = new Team();
        team.setTeamName("City Seniors");
        team.setClubName("City FC");

        Map<String, Integer> counts = AssociationDashboardDAO.countPlayersByClub(
                List.of(direct, legacy), List.of(team), List.of(city));

        assertEquals(Map.of("City FC", 2), counts);
    }

    @Test
    void playersPerClubExcludesStaleClubsAndIncludesRealClubsWithZeroPlayers() {
        Club realClub = new Club();
        realClub.setClubName("My Real Club");

        Playermodel stalePlayer = new Playermodel();
        stalePlayer.setClubName("Pune Warriors FC");

        Map<String, Integer> counts = AssociationDashboardDAO.countPlayersByClub(
                List.of(stalePlayer), List.of(), List.of(realClub));

        assertEquals(Map.of("My Real Club", 0), counts);
    }
}
