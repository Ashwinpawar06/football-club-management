package com.footballmanager.model;

import java.math.BigDecimal;

/** A player's club-scoped subscription membership. */
public class Membership {
    private String membershipId;
    private String clubId;
    private String clubName;
    private String playerId;
    private String playerName;
    private String planId;
    private String planType;
    private int durationMonths;
    private String startDate;
    private String endDate;
    private BigDecimal fee = BigDecimal.ZERO;
    private String status;

    public Membership() { }
    public String getMembershipId() { return membershipId; }
    public void setMembershipId(String membershipId) { this.membershipId = membershipId; }
    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getPlayerId() { return playerId; }
    public void setPlayerId(String playerId) { this.playerId = playerId; }
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }
    public String getPlanType() { return planType; }
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }
    public void setPlanType(String planType) { this.planType = planType; }
    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) { this.fee = fee == null ? BigDecimal.ZERO : fee; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
