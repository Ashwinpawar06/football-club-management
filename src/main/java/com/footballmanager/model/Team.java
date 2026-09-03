package com.footballmanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Cricket Team Squad Entity (e.g. U-14, U-19, Senior, Women's, Corporate)
 */
public class Team {

    private int teamId;
    private int clubId;
    private String clubName;
    private int coachId;
    private String coachName;
    private String teamName;
    private String category; // U_12, U_14, U_16, U_19, SENIOR, WOMENS, CORPORATE
    private int playerCount;
    private List<String> playerIds = new ArrayList<>();
    private List<String> playerNames = new ArrayList<>();

    public Team() {
        this.category = "SENIOR";
    }

    public Team(int teamId, int clubId, int coachId, String teamName, String category) {
        this.teamId = teamId;
        this.clubId = clubId;
        this.coachId = coachId;
        this.teamName = teamName;
        this.category = category;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public int getClubId() {
        return clubId;
    }

    public void setClubId(int clubId) {
        this.clubId = clubId;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public int getCoachId() {
        return coachId;
    }

    public void setCoachId(int coachId) {
        this.coachId = coachId;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public void setPlayerCount(int playerCount) {
        this.playerCount = playerCount;
    }

    public List<String> getPlayerIds() { return playerIds == null ? new ArrayList<>() : playerIds; }
    public void setPlayerIds(List<String> playerIds) { this.playerIds = playerIds == null ? new ArrayList<>() : new ArrayList<>(playerIds); }
    public List<String> getPlayerNames() { return playerNames == null ? new ArrayList<>() : playerNames; }
    public void setPlayerNames(List<String> playerNames) { this.playerNames = playerNames == null ? new ArrayList<>() : new ArrayList<>(playerNames); }

    @Override
    public String toString() {
        return teamName != null ? teamName : "Team #" + teamId;
    }
}
