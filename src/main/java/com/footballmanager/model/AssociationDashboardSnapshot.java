package com.footballmanager.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/** Immutable data returned to the Association dashboard. */
public record AssociationDashboardSnapshot(
        int totalClubs,
        int totalPlayers,
        int totalCoaches,
        int activeTournaments,
        int upcomingMatches,
        int completedMatches,
        int pendingApprovals,
        BigDecimal totalRevenue,
        List<Club> recentClubRequests,
        Map<String, Integer> playersPerClub,
        Map<String, Integer> tournamentParticipation,
        Map<String, Integer> monthlyRegistrations,
        Map<String, Integer> clubGrowth,
        Map<String, BigDecimal> revenueOverview) {

    public AssociationDashboardSnapshot {
        totalRevenue = totalRevenue == null ? BigDecimal.ZERO : totalRevenue;
        recentClubRequests = List.copyOf(recentClubRequests);
        playersPerClub = Map.copyOf(playersPerClub);
        tournamentParticipation = Map.copyOf(tournamentParticipation);
        monthlyRegistrations = Map.copyOf(monthlyRegistrations);
        clubGrowth = Map.copyOf(clubGrowth);
        revenueOverview = Map.copyOf(revenueOverview);
    }
}
