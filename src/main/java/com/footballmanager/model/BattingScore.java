package com.footballmanager.model;

/**
 * Individual Batsman Scorecard in a Match Innings.
 */
public class BattingScore {

    private int scoreId;
    private int inningsId;
    private int playerId;
    private String playerName;
    private int runsScored;
    private int ballsFaced;
    private int fours;
    private int sixes;
    private String dismissalType; // NOT_OUT, BOWLED, CAUGHT, LBW, RUN_OUT, STUMPED, HIT_WICKET
    private boolean isOnStrike;

    public BattingScore() {
        this.dismissalType = "NOT_OUT";
    }

    public BattingScore(int scoreId, int inningsId, int playerId, String playerName, int runsScored, int ballsFaced, int fours, int sixes, String dismissalType) {
        this.scoreId = scoreId;
        this.inningsId = inningsId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.runsScored = runsScored;
        this.ballsFaced = ballsFaced;
        this.fours = fours;
        this.sixes = sixes;
        this.dismissalType = dismissalType;
    }

    public int getScoreId() {
        return scoreId;
    }

    public void setScoreId(int scoreId) {
        this.scoreId = scoreId;
    }

    public int getInningsId() {
        return inningsId;
    }

    public void setInningsId(int inningsId) {
        this.inningsId = inningsId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getRunsScored() {
        return runsScored;
    }

    public void setRunsScored(int runsScored) {
        this.runsScored = runsScored;
    }

    public int getBallsFaced() {
        return ballsFaced;
    }

    public void setBallsFaced(int ballsFaced) {
        this.ballsFaced = ballsFaced;
    }

    public int getFours() {
        return fours;
    }

    public void setFours(int fours) {
        this.fours = fours;
    }

    public int getSixes() {
        return sixes;
    }

    public void setSixes(int sixes) {
        this.sixes = sixes;
    }

    public String getDismissalType() {
        return dismissalType;
    }

    public void setDismissalType(String dismissalType) {
        this.dismissalType = dismissalType;
    }

    public boolean isOnStrike() {
        return isOnStrike;
    }

    public void setOnStrike(boolean onStrike) {
        isOnStrike = onStrike;
    }

    public double getStrikeRate() {
        if (ballsFaced == 0) return 0.0;
        return (runsScored * 100.0) / ballsFaced;
    }

    public String getScorecardLine() {
        return (playerName != null ? playerName : "Player") + (isOnStrike ? " *" : "") + "  " +
                runsScored + " (" + ballsFaced + "b, 4s:" + fours + ", 6s:" + sixes + ", SR: " +
                String.format("%.1f", getStrikeRate()) + ") - " + dismissalType;
    }
}
