package com.footballmanager.model;

/**
 * Career / Season Cricket Performance Analytics Model.
 */
public class Performance {

    private int performanceId;
    private int playerId;
    private String playerName;
    private String teamName;
    private String playingRole;

    // Batting
    private int matchesPlayed;
    private int inningsBatted;
    private int totalRuns;
    private int highestScore;
    private double battingAverage;
    private double strikeRate;
    private int fifties;
    private int hundreds;
    private int fours;
    private int sixes;

    // Bowling
    private double oversBowled;
    private int runsConceded;
    private int wicketsTaken;
    private double bowlingAverage;
    private double bowlingEconomy;
    private String bestBowling;

    // Fielding
    private int catches;
    private int stumpings;
    private int runOuts;

    public Performance() {
        this.bestBowling = "0/0";
    }

    public Performance(int performanceId, int playerId, String playerName, int matchesPlayed, int totalRuns, int highestScore, double battingAverage, double strikeRate, int wicketsTaken, double bowlingEconomy) {
        this();
        this.performanceId = performanceId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.matchesPlayed = matchesPlayed;
        this.totalRuns = totalRuns;
        this.highestScore = highestScore;
        this.battingAverage = battingAverage;
        this.strikeRate = strikeRate;
        this.wicketsTaken = wicketsTaken;
        this.bowlingEconomy = bowlingEconomy;
    }

    public int getPerformanceId() {
        return performanceId;
    }

    public void setPerformanceId(int performanceId) {
        this.performanceId = performanceId;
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

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getPlayingRole() {
        return playingRole;
    }

    public void setPlayingRole(String playingRole) {
        this.playingRole = playingRole;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public void setMatchesPlayed(int matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
    }

    public int getInningsBatted() {
        return inningsBatted;
    }

    public void setInningsBatted(int inningsBatted) {
        this.inningsBatted = inningsBatted;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }

    public int getHighestScore() {
        return highestScore;
    }

    public void setHighestScore(int highestScore) {
        this.highestScore = highestScore;
    }

    public double getBattingAverage() {
        return battingAverage;
    }

    public void setBattingAverage(double battingAverage) {
        this.battingAverage = battingAverage;
    }

    public double getStrikeRate() {
        return strikeRate;
    }

    public void setStrikeRate(double strikeRate) {
        this.strikeRate = strikeRate;
    }

    public int getFifties() {
        return fifties;
    }

    public void setFifties(int fifties) {
        this.fifties = fifties;
    }

    public int getHundreds() {
        return hundreds;
    }

    public void setHundreds(int hundreds) {
        this.hundreds = hundreds;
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

    public double getOversBowled() {
        return oversBowled;
    }

    public void setOversBowled(double oversBowled) {
        this.oversBowled = oversBowled;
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

    public double getBowlingAverage() {
        return bowlingAverage;
    }

    public void setBowlingAverage(double bowlingAverage) {
        this.bowlingAverage = bowlingAverage;
    }

    public double getBowlingEconomy() {
        return bowlingEconomy;
    }

    public void setBowlingEconomy(double bowlingEconomy) {
        this.bowlingEconomy = bowlingEconomy;
    }

    public String getBestBowling() {
        return bestBowling;
    }

    public void setBestBowling(String bestBowling) {
        this.bestBowling = bestBowling;
    }

    public int getCatches() {
        return catches;
    }

    public void setCatches(int catches) {
        this.catches = catches;
    }

    public int getStumpings() {
        return stumpings;
    }

    public void setStumpings(int stumpings) {
        this.stumpings = stumpings;
    }

    public int getRunOuts() {
        return runOuts;
    }

    public void setRunOuts(int runOuts) {
        this.runOuts = runOuts;
    }
}
