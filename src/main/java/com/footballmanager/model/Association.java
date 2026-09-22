package com.footballmanager.model;

/**
 * State / Regional Cricket Association Entity
 */
public class Association {

    private int associationId;
    private String associationName;
    private String code;
    private String presidentName;
    private String email;
    private String phone;
    private int locationId;
    private String locationName;
    private String status;

    public Association() {
        this.status = "ACTIVE";
    }

    public Association(int associationId, String associationName, String code, String presidentName, String email, String phone, int locationId, String status) {
        this.associationId = associationId;
        this.associationName = associationName;
        this.code = code;
        this.presidentName = presidentName;
        this.email = email;
        this.phone = phone;
        this.locationId = locationId;
        this.status = status;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPresidentName() {
        return presidentName;
    }

    public void setPresidentName(String presidentName) {
        this.presidentName = presidentName;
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

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return associationName + (code != null ? " (" + code + ")" : "");
    }
}
