package com.footballmanager.model;

import java.math.BigDecimal;

/** Club-owned reusable subscription plan. */
public class MembershipPlan {
    private String planId;
    private String clubId;
    private String clubName;
    private String name;
    private int durationMonths;
    private BigDecimal fee = BigDecimal.ZERO;
    private String description;
    private String status;

    public MembershipPlan() { }
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }
    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }
    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) { this.fee = fee == null ? BigDecimal.ZERO : fee; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
