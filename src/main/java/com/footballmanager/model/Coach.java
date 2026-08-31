package com.footballmanager.model;

public class Coach {

    private String coach;
    private String email;
    private String phone;
    private String specialization;
    private String team;
    private String clubName;
    private String status;
    private String requestStatus;

        public Coach() {

    }

    // Constructor
    public Coach(String coach,
                 String email,
                 String phone,
                 String specialization,
                 String team) {

        this(coach, email, phone, specialization, team, "Active");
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

    // Coach getter
    public String getCoach() {
        return coach;
    }

    // Coach setter
    public void setCoach(String coach) {
        this.coach = coach;
    }

    // Email getter
    public String getEmail() {
        return email;
    }

    // Email setter
    public void setEmail(String email) {
        this.email = email;
    }

    // Phone getter
    public String getPhone() {
        return phone;
    }

    // Phone setter
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Specialization getter
    public String getSpecialization() {
        return specialization;
    }

    // Specialization setter
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    // Team getter
    public String getTeam() {
        return team;
    }

    // Team setter
    public void setTeam(String team) {
        this.team = team;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    // Status getter
    public String getStatus() {
        return status;
    }

    // Status setter
    public void setStatus(String status) {
        this.status = status;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }
}