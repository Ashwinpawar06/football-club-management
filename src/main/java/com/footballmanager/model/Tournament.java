// model class of Tournaments in club admin
package com.footballmanager.model;

public class Tournament {

    private String tournament;
    private String start;
    private String end;
    private String venue;
    private String teams;
    private String status;

    public Tournament() {
    }

    public Tournament(String tournament, String start, String end,
                      String venue, String teams, String status) {

        this.tournament = tournament;
        this.start = start;
        this.end = end;
        this.venue = venue;
        this.teams = teams;
        this.status = status;
    }

    public String getTournament() {
        return tournament;
    }

    public void setTournament(String tournament) {
        this.tournament = tournament;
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
}