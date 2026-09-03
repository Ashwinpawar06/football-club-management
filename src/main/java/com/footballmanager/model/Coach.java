package com.footballmanager.model;

/**
 * Cricket Coach Model with SQL & Legacy Compatibility.
 */
public class Coach {

    private int coachId;
    private int userId;
    private int clubId;
    private String coach; // Full Name
    private String email;
    private String firebaseUid;
    private String phone;
    private int experienceYears;
    private String certification;
    private String specialization; // BATTING, BOWLING, FIELDING, ALL_ROUND, FITNESS
    private String team;
    private String clubName;
    private String status;
    private String requestStatus;

    public Coach() {
        this.status = "ACTIVE";
        this.requestStatus = "No Request";
        this.specialization = "ALL_ROUND";
    }

    public Coach(int coachId, int userId, int clubId, String coach, String phone, String email, int experienceYears, String certification, String specialization, String status) {
        this.coachId = coachId;
        this.userId = userId;
        this.clubId = clubId;
        this.coach = coach;
        this.phone = phone;
        this.email = email;
        this.experienceYears = experienceYears;
        this.certification = certification;
        this.specialization = specialization;
        this.status = status;
        this.requestStatus = "No Request";
    }

    public Coach(String coach,
                 String email,
                 String phone,
                 String specialization,
                 String team) {
        this(coach, email, phone, specialization, team, "ACTIVE");
    }

    public Coach(String coach,
                 String email,
                 String phone,
                 String specialization,
                 String team,
                 String status) {
        this.coach = coach;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
        this.team = team;
        this.clubName = "";
        this.status = status;
        this.requestStatus = "No Request";
    }

    public int getCoachId() {
        return coachId;
    }

    public void setCoachId(int coachId) {
        this.coachId = coachId;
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

    public String getCoach() {
        return coach;
    }

    public void setCoach(String coach) {
        this.coach = coach;
    }

    public String getFullName() {
        return coach;
    }

    public void setFullName(String fullName) {
        this.coach = fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getFirebaseUid() { return firebaseUid; }
    public void setFirebaseUid(String firebaseUid) { this.firebaseUid = firebaseUid; }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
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

    @Override
    public String toString() {
        return coach != null ? coach : "Coach #" + coachId;
    }
}