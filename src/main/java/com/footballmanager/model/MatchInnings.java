package com.footballmanager.model;

/**
 * Innings summary model for a Cricket Match (1st Innings / 2nd Innings).
 */
public class MatchInnings {

    private int inningsId;
    private int matchId;
    private int battingTeamId;
    private String battingTeamName;
    private int bowlingTeamId;
    private String bowlingTeamName;
    private int inningsNumber; // 1 or 2
    private int totalRuns;
    private int totalWickets;
    private int totalBalls;    // overs = totalBalls / 6 + (totalBalls % 6) / 10.0
    private int extrasWides;
    private int extrasNoballs;
    private int extrasByes;
    private int extrasLegbyes;

    public MatchInnings() {
    }

    public MatchInnings(int inningsId, int matchId, int battingTeamId, int bowlingTeamId, int inningsNumber) {
        this.inningsId = inningsId;
        this.matchId = matchId;
        this.battingTeamId = battingTeamId;
        this.bowlingTeamId = bowlingTeamId;
        this.inningsNumber = inningsNumber;
    }

    public int getInningsId() {
        return inningsId;
    }

    public void setInningsId(int inningsId) {
        this.inningsId = inningsId;
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getBattingTeamId() {
        return battingTeamId;
    }

    public void setBattingTeamId(int battingTeamId) {
        this.battingTeamId = battingTeamId;
    }

    public String getBattingTeamName() {
        return battingTeamName;
    }

    public void setBattingTeamName(String battingTeamName) {
        this.battingTeamName = battingTeamName;
    }

    public int getBowlingTeamId() {
        return bowlingTeamId;
    }

    public void setBowlingTeamId(int bowlingTeamId) {
        this.bowlingTeamId = bowlingTeamId;
    }

    public String getBowlingTeamName() {
        return bowlingTeamName;
    }

    public void setBowlingTeamName(String bowlingTeamName) {
        this.bowlingTeamName = bowlingTeamName;
    }

    public int getInningsNumber() {
        return inningsNumber;
    }

    public void setInningsNumber(int inningsNumber) {
        this.inningsNumber = inningsNumber;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }

    public int getTotalWickets() {
        return totalWickets;
    }

    public void setTotalWickets(int totalWickets) {
        this.totalWickets = totalWickets;
    }

    public int getTotalBalls() {
        return totalBalls;
    }

    public void setTotalBalls(int totalBalls) {
        this.totalBalls = totalBalls;
    }

    public int getExtrasWides() {
        return extrasWides;
    }

    public void setExtrasWides(int extrasWides) {
        this.extrasWides = extrasWides;
    }

    public int getExtrasNoballs() {
        return extrasNoballs;
    }

    public void setExtrasNoballs(int extrasNoballs) {
        this.extrasNoballs = extrasNoballs;
    }

    public int getExtrasByes() {
        return extrasByes;
    }

    public void setExtrasByes(int extrasByes) {
        this.extrasByes = extrasByes;
    }

    public int getExtrasLegbyes() {
        return extrasLegbyes;
    }

    public void setExtrasLegbyes(int extrasLegbyes) {
        this.extrasLegbyes = extrasLegbyes;
    }

    public int getTotalExtras() {
        return extrasWides + extrasNoballs + extrasByes + extrasLegbyes;
    }

    public String getFormattedOvers() {
        int fullOvers = totalBalls / 6;
        int remainingBalls = totalBalls % 6;
        return fullOvers + "." + remainingBalls;
    }

    public double getRunRate() {
        if (totalBalls == 0) return 0.0;
        double overs = (totalBalls / 6) + ((totalBalls % 6) / 6.0);
        return totalRuns / overs;
    }

    public String getScoreSummary() {
        return totalRuns + "/" + totalWickets + " (" + getFormattedOvers() + " ov, RR: " + String.format("%.2f", getRunRate()) + ")";
    }
}
