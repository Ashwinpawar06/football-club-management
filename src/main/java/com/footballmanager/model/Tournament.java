package com.footballmanager.model;

import java.time.LocalDate;

/**
 * Cricket Tournament Entity with Format, Dates & Points Table Association.
 */
public class Tournament {

    private int tournamentId;
    private int associationId;
    private String associationName;
    private String tournament; // Tournament Name
    private String format;     // T10, T20, ODI, TEST, PRACTICE
    private String start;      // Start Date string
    private String end;        // End Date string
    private LocalDate startDate;
    private LocalDate endDate;
    private String venue;
    private String teams;
    private String status;     // UPCOMING, ONGOING, COMPLETED, CANCELLED

    public Tournament() {
        this.status = "UPCOMING";
        this.format = "T20";
    }

    public Tournament(int tournamentId, int associationId, String tournament, String format, LocalDate startDate, LocalDate endDate, String status) {
        this.tournamentId = tournamentId;
        this.associationId = associationId;
        this.tournament = tournament;
        this.format = format;
        this.startDate = startDate;
        this.endDate = endDate;
        this.start = startDate != null ? startDate.toString() : "";
        this.end = endDate != null ? endDate.toString() : "";
        this.status = status;
    }

    public Tournament(String tournament, String start, String end,
                      String venue, String teams, String status) {
        this.tournament = tournament;
        this.start = start;
        this.end = end;
        this.venue = venue;
        this.teams = teams;
        this.status = status;
        this.format = "T20";
    }

    public int getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(int tournamentId) {
        this.tournamentId = tournamentId;
    }

    public int getAssociationId() {
        return associationId;
    }

    public void setAssociationId(int associationId) {
        this.associationId = associationId;
    }

    public String getAssociationName() {
        return associationName;
    }

    public void setAssociationName(String associationName) {
        this.associationName = associationName;
    }

    public String getTournament() {
        return tournament;
    }

    public void setTournament(String tournament) {
        this.tournament = tournament;
    }

    public String getName() {
        return tournament;
    }

    public void setName(String name) {
        this.tournament = name;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
        if (startDate != null) this.start = startDate.toString();
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
        if (endDate != null) this.end = endDate.toString();
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getTeams() {
        return teams;
    }

    public void setTeams(String teams) {
        this.teams = teams;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return tournament != null ? tournament : "Tournament #" + tournamentId;
    }
}