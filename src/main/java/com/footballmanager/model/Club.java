package com.footballmanager.model;

/**
 * Cricket Club Model with SQL Persistence & Firestore backward compatibility.
 */
public class Club {

    private String documentId;
    private int clubId;
    private int associationId;
    private String associationName;
    private String clubName;
    private int adminId;
    private String admin;
    private String email;
    private String phone;
    private String foundedYear;
    private String description;
    private int locationId;
    private String location;
    private String status;
    private String action;
    private String affiliationStatus;
    private String renewalDate;
    private String groundName;
    private String groundAddress;
    private String city;
    private int groundCapacity;
    private String adminUserId;
    private String createdAt;

    public Club() {
        this.status = "APPROVED";
    }

    public Club(int clubId, int associationId, String clubName, int adminId, String email, String phone, String foundedYear, String description, int locationId, String status) {
        this.clubId = clubId;
        this.associationId = associationId;
        this.clubName = clubName;
        this.adminId = adminId;
        this.email = email;
        this.phone = phone;
        this.foundedYear = foundedYear;
        this.description = description;
        this.locationId = locationId;
        this.status = status;
    }

    public Club(
            String clubName,
            String location,
            String admin,
            String email,
            String phone,
            String foundedYear,
            String description,
            String status,
            String action) {

        this.clubName = clubName;
        this.location = location;
        this.admin = admin;
        this.email = email;
        this.phone = phone;
        this.foundedYear = foundedYear;
        this.description = description;
        this.status = status;
        this.action = action;
    }

    public int getClubId() {
        return clubId;
    }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public void setClubId(int clubId) {
        this.clubId = clubId;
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

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public String getAdmin() {
        return admin;
    }

    public void setAdmin(String admin) {
        this.admin = admin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(String foundedYear) {
        this.foundedYear = foundedYear;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAffiliationStatus() { return affiliationStatus; }
    public void setAffiliationStatus(String affiliationStatus) { this.affiliationStatus = affiliationStatus; }
    public String getRenewalDate() { return renewalDate; }
    public void setRenewalDate(String renewalDate) { this.renewalDate = renewalDate; }
    public String getGroundName() { return groundName; }
    public void setGroundName(String groundName) { this.groundName = groundName; }
    public String getGroundAddress() { return groundAddress; }
    public void setGroundAddress(String groundAddress) { this.groundAddress = groundAddress; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public int getGroundCapacity() { return groundCapacity; }
    public void setGroundCapacity(int groundCapacity) { this.groundCapacity = groundCapacity; }
    public String getAdminUserId() { return adminUserId; }
    public void setAdminUserId(String adminUserId) { this.adminUserId = adminUserId; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return clubName != null ? clubName : "Club #" + clubId;
    }
}
