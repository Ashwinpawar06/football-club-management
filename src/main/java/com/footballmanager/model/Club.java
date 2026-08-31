package com.footballmanager.model;

public class Club {

    private String clubName;
    private String location;
    private String admin;
    private String email;
    private String phone;
    private String foundedYear;
    private String description;
    private String status;
    private String action;

    // =========================================================
    // REQUIRED BY FIRESTORE
    // =========================================================

    public Club() {
        // Empty constructor required for Firestore
    }

    // =========================================================
    // PARAMETERIZED CONSTRUCTOR
    // =========================================================

    public Club(
            String clubName,
            String location,
            String admin,
            String email,
            String phone,
            String foundedYear,
            String description,
            String status,
            String action) {

        this.clubName = clubName;
        this.location = location;
        this.admin = admin;
        this.email = email;
        this.phone = phone;
        this.foundedYear = foundedYear;
        this.description = description;
        this.status = status;
        this.action = action;
    }

    // =========================================================
    // GETTERS
    // =========================================================

    public String getClubName() {
        return clubName;
    }

    public String getLocation() {
        return location;
    }

    public String getAdmin() {
        return admin;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getFoundedYear() {
        return foundedYear;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getAction() {
        return action;
    }

    // =========================================================
    // SETTERS
    // =========================================================

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setAdmin(String admin) {
        this.admin = admin;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setFoundedYear(String foundedYear) {
        this.foundedYear = foundedYear;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAction(String action) {
        this.action = action;
    }

    // =========================================================
    // TO STRING
    // =========================================================

    @Override
    public String toString() {

        return "Club{" +
                "clubName='" + clubName + '\'' +
                ", location='" + location + '\'' +
                ", admin='" + admin + '\'' +
                ", status='" + status + '\'' +
                ", action='" + action + '\'' +
                '}';
    }
}