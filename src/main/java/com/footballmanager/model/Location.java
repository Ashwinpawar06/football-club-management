package com.footballmanager.model;

/**
 * Cricket Ground / Venue Location Entity
 */
public class Location {

    private int locationId;
    private String venueName;
    private String address;
    private String city;
    private double latitude;
    private double longitude;
    private String groundType;
    private int capacity;

    public Location() {
        this.groundType = "Turf Pitch";
    }

    public Location(int locationId, String venueName, String address, String city, double latitude, double longitude, String groundType, int capacity) {
        this.locationId = locationId;
        this.venueName = venueName;
        this.address = address;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
        this.groundType = groundType;
        this.capacity = capacity;
    }

    public Location(String venueName, String address, String city, double latitude, double longitude) {
        this.venueName = venueName;
        this.address = address;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
        this.groundType = "Turf Pitch";
        this.capacity = 5000;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getGroundType() {
        return groundType;
    }

    public void setGroundType(String groundType) {
        this.groundType = groundType;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return venueName + (city != null && !city.isEmpty() ? ", " + city : "");
    }
}
