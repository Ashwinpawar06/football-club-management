package com.footballmanager.model;

import java.time.LocalDateTime;

/**
 * Coach Training & Practice Session Entity (Batting, Bowling, Fielding, Fitness, Tactical).
 */
public class TrainingSession {

    private int sessionId;
    private int teamId;
    private String teamName;
    private int coachId;
    private String coachName;
    private LocalDateTime sessionDate;
    private String trainingType; // BATTING, BOWLING, FIELDING, FITNESS, MATCH_PRACTICE, TACTICAL
    private int locationId;
    private String venueName;
    private String description;

    public TrainingSession() {
        this.trainingType = "BATTING";
    }

    public TrainingSession(int sessionId, int teamId, int coachId, LocalDateTime sessionDate, String trainingType, int locationId, String description) {
        this.sessionId = sessionId;
        this.teamId = teamId;
        this.coachId = coachId;
        this.sessionDate = sessionDate;
        this.trainingType = trainingType;
        this.locationId = locationId;
        this.description = description;
    }

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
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

    public LocalDateTime getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDateTime sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getTrainingType() {
        return trainingType;
    }

    public void setTrainingType(String trainingType) {
        this.trainingType = trainingType;
    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return trainingType + " Session (" + (teamName != null ? teamName : "Team") + ")";
    }
}
