package com.footballmanager.model;

import java.time.LocalDateTime;

/**
 * Football fixture shared by the Association, clubs, coaches and players.
 */
public class Match {

    private int matchId;
    private String clubId;
    private String clubName;
    private int tournamentId;
    private String tournamentName;
    private String category;
    private String createdByRole;
    private int teamAId;
    private String teamAName;
    private String homeClubName;
    private int teamBId;
    private String teamBName;
    private String awayClubName;
    private int locationId;
    private String venueName;
    private LocalDateTime matchDate;
    private String format;
    private int tossWinnerTeamId;
    private String tossDecision; // BAT, BOWL
    private String status; // SCHEDULED, LIVE, COMPLETED, ABANDONED
    private String resultSummary;

    // Transient Live Scores
    private String currentScoreTeamA;
    private String currentScoreTeamB;

    public Match() {
        this.status = "SCHEDULED";
        this.format = "Football";
        this.tossDecision = "BAT";
    }

    public Match(int matchId, int tournamentId, int teamAId, int teamBId, int locationId, LocalDateTime matchDate, String format, String status) {
        this();
        this.matchId = matchId;
        this.tournamentId = tournamentId;
        this.teamAId = teamAId;
        this.teamBId = teamBId;
        this.locationId = locationId;
        this.matchDate = matchDate;
        this.format = format;
        this.status = status;
    }

    public int getMatchId() {
        return matchId;
    }

    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(int tournamentId) {
        this.tournamentId = tournamentId;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCreatedByRole() { return createdByRole; }
    public void setCreatedByRole(String createdByRole) { this.createdByRole = createdByRole; }

    public int getTeamAId() {
        return teamAId;
    }

    public void setTeamAId(int teamAId) {
        this.teamAId = teamAId;
    }

    public String getTeamAName() {
        return teamAName;
    }

    public void setTeamAName(String teamAName) {
        this.teamAName = teamAName;
    }

    public String getHomeClubName() { return homeClubName; }
    public void setHomeClubName(String homeClubName) { this.homeClubName = homeClubName; }

    public int getTeamBId() {
        return teamBId;
    }

    public void setTeamBId(int teamBId) {
        this.teamBId = teamBId;
    }

    public String getTeamBName() {
        return teamBName;
    }

    public void setTeamBName(String teamBName) {
        this.teamBName = teamBName;
    }

    public String getAwayClubName() { return awayClubName; }
    public void setAwayClubName(String awayClubName) { this.awayClubName = awayClubName; }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public LocalDateTime getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDateTime matchDate) {
        this.matchDate = matchDate;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public int getTossWinnerTeamId() {
        return tossWinnerTeamId;
    }

    public void setTossWinnerTeamId(int tossWinnerTeamId) {
        this.tossWinnerTeamId = tossWinnerTeamId;
    }

    public String getTossDecision() {
        return tossDecision;
    }

    public void setTossDecision(String tossDecision) {
        this.tossDecision = tossDecision;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResultSummary() {
        return resultSummary;
    }

    public void setResultSummary(String resultSummary) {
        this.resultSummary = resultSummary;
    }

    public String getCurrentScoreTeamA() {
        return currentScoreTeamA;
    }

    public void setCurrentScoreTeamA(String currentScoreTeamA) {
        this.currentScoreTeamA = currentScoreTeamA;
    }

    public String getCurrentScoreTeamB() {
        return currentScoreTeamB;
    }

    public void setCurrentScoreTeamB(String currentScoreTeamB) {
        this.currentScoreTeamB = currentScoreTeamB;
    }

    public String getMatchTitle() {
        return (teamAName != null ? teamAName : "Team A") + " vs " + (teamBName != null ? teamBName : "Team B");
    }

    @Override
    public String toString() {
        return getMatchTitle() + " (" + format + " - " + status + ")";
    }
}
