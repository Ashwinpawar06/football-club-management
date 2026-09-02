package com.footballmanager.model;

import java.util.Locale;

public class PerformanceModel {

    private String playerName;
    private String position;
    private int goals;
    private int assists;
    private double rating;
    private String attendance;
    private String remarks;

    public PerformanceModel() {
    }

    public PerformanceModel(
            String playerName,
            String position,
            int goals,
            int assists,
            double rating,
            String attendance
    ) {
        this.playerName = playerName;
        this.position = position;
        this.goals = goals;
        this.assists = assists;
        this.rating = rating;
        this.attendance = attendance;
        this.remarks = "";
    }

    public PerformanceModel(
            String playerName,
            String position,
            int goals,
            int assists,
            double rating,
            String attendance,
            String remarks
    ) {
        this.playerName = playerName;
        this.position = position;
        this.goals = goals;
        this.assists = assists;
        this.rating = rating;
        this.attendance = attendance;
        this.remarks = remarks;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public int getAssists() {
        return assists;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }

    public double getRating() {
        return rating;
    }

    public String getFormattedRating() {
        return String.format(Locale.US, "%.2f", rating);
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getAttendance() {
        return attendance;
    }

    public void setAttendance(String attendance) {
        this.attendance = attendance;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}