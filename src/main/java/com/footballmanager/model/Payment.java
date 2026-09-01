package com.footballmanager.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Payment & Club Fee Management Entity (REGISTRATION, MONTHLY, TOURNAMENT, TRAINING, KIT).
 */
public class Payment {

    private int paymentId;
    private int playerId;
    private String playerName;
    private int clubId;
    private String clubName;
    private String feeType; // REGISTRATION, MONTHLY, TOURNAMENT, TRAINING, KIT
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String status; // PAID, PENDING, PARTIAL
    private String paymentMode; // CASH, UPI, CARD, NET_BANKING
    private String referenceNo;

    public Payment() {
        this.status = "PAID";
        this.paymentMode = "UPI";
        this.paymentDate = LocalDate.now();
    }

    public Payment(int paymentId, int playerId, String playerName, int clubId, String feeType, BigDecimal amount, LocalDate paymentDate, String status, String paymentMode, String referenceNo) {
        this.paymentId = paymentId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.clubId = clubId;
        this.feeType = feeType;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
        this.paymentMode = paymentMode;
        this.referenceNo = referenceNo;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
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

    public int getClubId() {
        return clubId;
    }

    public void setClubId(int clubId) {
        this.clubId = clubId;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    @Override
    public String toString() {
        return feeType + " - ₹" + amount + " (" + status + ")";
    }
}
