package com.footballmanager.model;

import java.math.BigDecimal;

/** Card-based Club Admin record used for grounds, memberships, and expenses. */
public class ClubOperation {
    private String id;
    private String clubId;
    private String clubName;
    private String title;
    private String category;
    private String status;
    private String details;
    private String date;
    private BigDecimal amount = BigDecimal.ZERO;

    public ClubOperation() { }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount == null ? BigDecimal.ZERO : amount; }
}
