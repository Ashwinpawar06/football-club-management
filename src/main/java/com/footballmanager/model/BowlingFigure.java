package com.footballmanager.model;

/**
 * Individual Bowler Spell & Figures in a Match Innings.
 */
public class BowlingFigure {

    private int figureId;
    private int inningsId;
    private int playerId;
    private String bowlerName;
    private int ballsBowled;
    private int maidens;
    private int runsConceded;
    private int wicketsTaken;
    private int wides;
    private int noballs;
    private boolean isCurrentBowler;

    public BowlingFigure() {
    }

    public BowlingFigure(int figureId, int inningsId, int playerId, String bowlerName, int ballsBowled, int maidens, int runsConceded, int wicketsTaken, int wides, int noballs) {
        this.figureId = figureId;
        this.inningsId = inningsId;
        this.playerId = playerId;
        this.bowlerName = bowlerName;
        this.ballsBowled = ballsBowled;
        this.maidens = maidens;
        this.runsConceded = runsConceded;
        this.wicketsTaken = wicketsTaken;
        this.wides = wides;
        this.noballs = noballs;
    }

    public int getFigureId() {
        return figureId;
    }

    public void setFigureId(int figureId) {
        this.figureId = figureId;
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

    public String getBowlerName() {
        return bowlerName;
    }

    public void setBowlerName(String bowlerName) {
        this.bowlerName = bowlerName;
    }

    public int getBallsBowled() {
        return ballsBowled;
    }

    public void setBallsBowled(int ballsBowled) {
        this.ballsBowled = ballsBowled;
    }

    public int getMaidens() {
        return maidens;
    }

    public void setMaidens(int maidens) {
        this.maidens = maidens;
    }

    public int getRunsConceded() {
        return runsConceded;
    }

    public void setRunsConceded(int runsConceded) {
        this.runsConceded = runsConceded;
    }

    public int getWicketsTaken() {
        return wicketsTaken;
    }

    public void setWicketsTaken(int wicketsTaken) {
        this.wicketsTaken = wicketsTaken;
    }

    public int getWides() {
        return wides;
    }

    public void setWides(int wides) {
        this.wides = wides;
    }

    public int getNoballs() {
        return noballs;
    }

    public void setNoballs(int noballs) {
        this.noballs = noballs;
    }

    public boolean isCurrentBowler() {
        return isCurrentBowler;
    }

    public void setCurrentBowler(boolean currentBowler) {
        isCurrentBowler = currentBowler;
    }

    public String getFormattedOvers() {
        int fullOvers = ballsBowled / 6;
        int rem = ballsBowled % 6;
        return fullOvers + "." + rem;
    }

    public double getEconomy() {
        if (ballsBowled == 0) return 0.0;
        double overs = (ballsBowled / 6) + ((ballsBowled % 6) / 6.0);
        return runsConceded / overs;
    }

    public String getFiguresSummary() {
        return (bowlerName != null ? bowlerName : "Bowler") + (isCurrentBowler ? " *" : "") +
                "  " + getFormattedOvers() + "-" + maidens + "-" + runsConceded + "-" + wicketsTaken +
                " (Econ: " + String.format("%.2f", getEconomy()) + ")";
    }
}
