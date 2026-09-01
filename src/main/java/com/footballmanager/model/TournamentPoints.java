package com.footballmanager.model;

/**
 * Tournament Points Table Entity with Played, Won, Lost, Points & Net Run Rate (NRR).
 */
public class TournamentPoints {

    private int pointId;
    private int tournamentId;
    private String tournamentName;
    private int teamId;
    private String teamName;
    private int played;
    private int won;
    private int lost;
    private int noResult;
    private int points;
    private double netRunRate;

    public TournamentPoints() {
    }

    public TournamentPoints(int pointId, int tournamentId, int teamId, String teamName, int played, int won, int lost, int noResult, int points, double netRunRate) {
        this.pointId = pointId;
        this.tournamentId = tournamentId;
        this.teamId = teamId;
        this.teamName = teamName;
        this.played = played;
        this.won = won;
        this.lost = lost;
        this.noResult = noResult;
        this.points = points;
        this.netRunRate = netRunRate;
    }

    public int getPointId() {
        return pointId;
    }

    public void setPointId(int pointId) {
        this.pointId = pointId;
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

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getPlayed() {
        return played;
    }

    public void setPlayed(int played) {
        this.played = played;
    }

    public int getWon() {
        return won;
    }

    public void setWon(int won) {
        this.won = won;
    }

    public int getLost() {
        return lost;
    }

    public void setLost(int lost) {
        this.lost = lost;
    }

    public int getNoResult() {
        return noResult;
    }

    public void setNoResult(int noResult) {
        this.noResult = noResult;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public double getNetRunRate() {
        return netRunRate;
    }

    public void setNetRunRate(double netRunRate) {
        this.netRunRate = netRunRate;
    }

    public String getFormattedNRR() {
        return String.format("%+.3f", netRunRate);
    }
}
