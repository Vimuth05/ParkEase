package com.parkease.model;

public class ParkingAvailabilityReport {

    private String carParkId;
    private String carParkName;
    private String location;
    private int totalSpaces;
    private long availableSpaces;
    private long occupiedSpaces;
    private double availabilityPercentage;

    public ParkingAvailabilityReport() {
    }

    public ParkingAvailabilityReport(
            String carParkId,
            String carParkName,
            String location,
            int totalSpaces,
            long availableSpaces,
            long occupiedSpaces,
            double availabilityPercentage) {

        this.carParkId = carParkId;
        this.carParkName = carParkName;
        this.location = location;
        this.totalSpaces = totalSpaces;
        this.availableSpaces = availableSpaces;
        this.occupiedSpaces = occupiedSpaces;
        this.availabilityPercentage = availabilityPercentage;
    }

    public String getCarParkId() {
        return carParkId;
    }

    public void setCarParkId(String carParkId) {
        this.carParkId = carParkId;
    }

    public String getCarParkName() {
        return carParkName;
    }

    public void setCarParkName(String carParkName) {
        this.carParkName = carParkName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalSpaces() {
        return totalSpaces;
    }

    public void setTotalSpaces(int totalSpaces) {
        this.totalSpaces = totalSpaces;
    }

    public long getAvailableSpaces() {
        return availableSpaces;
    }

    public void setAvailableSpaces(long availableSpaces) {
        this.availableSpaces = availableSpaces;
    }

    public long getOccupiedSpaces() {
        return occupiedSpaces;
    }

    public void setOccupiedSpaces(long occupiedSpaces) {
        this.occupiedSpaces = occupiedSpaces;
    }

    public double getAvailabilityPercentage() {
        return availabilityPercentage;
    }

    public void setAvailabilityPercentage(double availabilityPercentage) {
        this.availabilityPercentage = availabilityPercentage;
    }
}
