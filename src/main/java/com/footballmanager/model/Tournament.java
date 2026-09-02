package com.footballmanager.model;

import java.time.LocalDate;
import java.util.Locale;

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
        this.startDate = parseDate(start);
        this.endDate = parseDate(end);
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
        this.startDate = parseDate(start);
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
        this.endDate = parseDate(end);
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

    public boolean isStatus(String expectedStatus) {
        String normalizedExpected = expectedStatus == null ? "" : expectedStatus.trim();
        return getNormalizedStatus().equalsIgnoreCase(normalizedExpected);
    }

    public String getNormalizedStatus() {
        ensureDateFields();

        String rawStatus = status == null ? "" : status.trim();
        LocalDate today = LocalDate.now();

        if (startDate != null && endDate != null) {
            if (today.isBefore(startDate)) return "UPCOMING";
            if (today.isAfter(endDate)) return "COMPLETED";
            return "ONGOING";
        }

        if (startDate != null && today.isBefore(startDate)) return "UPCOMING";
        if (endDate != null && today.isAfter(endDate)) return "COMPLETED";
        if (startDate != null) return "ONGOING";

        if (!rawStatus.isEmpty()) {
            String lower = rawStatus.toLowerCase(Locale.ROOT);
            if (lower.contains("cancel")) return "CANCELLED";
            if (lower.contains("complete") || lower.contains("finished") || lower.contains("ended") || lower.contains("done")) return "COMPLETED";
            if (lower.contains("upcoming") || lower.contains("scheduled") || lower.contains("not started") || lower.contains("will begin") || lower.contains("yet to start")) return "UPCOMING";
            if (lower.contains("ongoing") || lower.contains("active") || lower.contains("live") || lower.contains("running") || lower.contains("in progress") || lower.contains("started") || lower.contains("begin")) return "ONGOING";
        }

        return rawStatus.isEmpty() ? "UPCOMING" : rawStatus.toUpperCase(Locale.ROOT);
    }

    private void ensureDateFields() {
        if (startDate == null && start != null && !start.trim().isEmpty()) {
            startDate = parseDate(start);
        }
        if (endDate == null && end != null && !end.trim().isEmpty()) {
            endDate = parseDate(end);
        }
    }

    private LocalDate parseDate(String dateText) {
        if (dateText == null || dateText.trim().isEmpty()) {
            return null;
        }

        String clean = dateText.trim();
        try {
            return LocalDate.parse(clean);
        } catch (Exception ignored) {
            try {
                return LocalDate.parse(clean, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (Exception ignoredAgain) {
                try {
                    return LocalDate.parse(clean, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                } catch (Exception ignoredFinal) {
                    return null;
                }
            }
        }
    }

    public static boolean matchesStatus(Tournament tournament, String expectedStatus) {
        if (tournament == null || expectedStatus == null) return false;
        return tournament.getNormalizedStatus().equalsIgnoreCase(expectedStatus.trim());
    }

    @Override
    public String toString() {
        return tournament != null ? tournament : "Tournament #" + tournamentId;
    }
}