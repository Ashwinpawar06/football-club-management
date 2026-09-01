package com.footballmanager.model;

import java.time.LocalDate;
import java.time.Period;

/**
 * Cricket Player Entity with Detailed Styles, Roles, and Statistics.
 */
public class Player {

    private int playerId;
    private int userId;
    private int clubId;
    private String clubName;
    private int teamId;
    private String teamName;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String gender;
    private String mobile;
    private String email;
    private String bloodGroup;
    private String battingStyle;  // RIGHT_HAND, LEFT_HAND
    private String bowlingStyle;  // RIGHT_ARM_FAST, LEFT_ARM_FAST, RIGHT_ARM_MEDIUM, LEFT_ARM_MEDIUM, RIGHT_ARM_SPIN, LEFT_ARM_SPIN, NONE
    private String playingRole;   // BATSMAN, BOWLER, ALL_ROUNDER, WICKET_KEEPER
    private int jerseyNumber;
    private boolean isCaptain;
    private boolean isViceCaptain;
    private String photoPath;
    private String status;        // ACTIVE, PENDING, INACTIVE
    private String requestStatus; // No Request, Pending, Approved, Rejected

    // Transient / Performance fields
    private int totalRuns;
    private int totalWickets;
    private double battingAverage;
    private double strikeRate;

    public Player() {
        this.status = "ACTIVE";
        this.requestStatus = "No Request";
        this.battingStyle = "RIGHT_HAND";
        this.bowlingStyle = "RIGHT_ARM_MEDIUM";
        this.playingRole = "ALL_ROUNDER";
        this.gender = "MALE";
    }

    public Player(int playerId, String firstName, String lastName, LocalDate dob, String email, String mobile, String playingRole, String battingStyle, String bowlingStyle, int jerseyNumber) {
        this();
        this.playerId = playerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.email = email;
        this.mobile = mobile;
        this.playingRole = playingRole;
        this.battingStyle = battingStyle;
        this.bowlingStyle = bowlingStyle;
        this.jerseyNumber = jerseyNumber;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        if (firstName == null && lastName == null) return "Unknown Player";
        if (lastName == null || lastName.isEmpty()) return firstName;
        return firstName + " " + lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public int getAge() {
        if (dob == null) return 22;
        return Period.between(dob, LocalDate.now()).getYears();
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        this.battingStyle = battingStyle;
    }

    public String getBowlingStyle() {
        return bowlingStyle;
    }

    public void setBowlingStyle(String bowlingStyle) {
        this.bowlingStyle = bowlingStyle;
    }

    public String getPlayingRole() {
        return playingRole;
    }

    public void setPlayingRole(String playingRole) {
        this.playingRole = playingRole;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public boolean isCaptain() {
        return isCaptain;
    }

    public void setCaptain(boolean captain) {
        isCaptain = captain;
    }

    public boolean isViceCaptain() {
        return isViceCaptain;
    }

    public void setViceCaptain(boolean viceCaptain) {
        isViceCaptain = viceCaptain;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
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

    // Compatibility getters
    public String getPlayer() {
        return getFullName();
    }

    public String getTeam() {
        return teamName != null ? teamName : "";
    }

    @Override
    public String toString() {
        return getFullName() + " (#" + jerseyNumber + " - " + playingRole + ")";
    }
}
