package com.footballmanager.model;

import java.time.LocalDate;

/**
 * Attendance Record Entity (PRESENT, ABSENT, LATE, LEAVE).
 */
public class Attendance {

    private int attendanceId;
    private int playerId;
    private String playerName;
    private Integer sessionId;
    private Integer matchId;
    private LocalDate attendanceDate;
    private String status; // PRESENT, ABSENT, LATE, LEAVE
    private String remarks;

    public Attendance() {
        this.status = "PRESENT";
        this.attendanceDate = LocalDate.now();
    }

    public Attendance(int attendanceId, int playerId, String playerName, Integer sessionId, Integer matchId, LocalDate attendanceDate, String status, String remarks) {
        this.attendanceId = attendanceId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.sessionId = sessionId;
        this.matchId = matchId;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.remarks = remarks;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public Integer getSessionId() {
        return sessionId;
    }

    public void setSessionId(Integer sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getMatchId() {
        return matchId;
    }

    public void setMatchId(Integer matchId) {
        this.matchId = matchId;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return (playerName != null ? playerName : "Player #" + playerId) + ": " + status + " (" + attendanceDate + ")";
    }
}
