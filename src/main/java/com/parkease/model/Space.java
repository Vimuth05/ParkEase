package com.parkease.model;

import jakarta.validation.constraints.NotBlank;

public abstract class Space {

    @NotBlank(message = "Space ID is required")
    private String spaceId;

    @NotBlank(message = "Space number is required")
    private String spaceNumber;

    @NotBlank(message = "Car park ID is required")
    private String carParkId;

    private boolean available;

    public Space() {
    }

    public Space(String spaceId, String spaceNumber,
                 String carParkId, boolean available) {
        this.spaceId = spaceId;
        this.spaceNumber = spaceNumber;
        this.carParkId = carParkId;
        this.available = available;
    }

    public String getSpaceId() {
        return spaceId;
    }

    public void setSpaceId(String spaceId) {
        this.spaceId = spaceId;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public void setSpaceNumber(String spaceNumber) {
        this.spaceNumber = spaceNumber;
    }

    public String getCarParkId() {
        return carParkId;
    }

    public void setCarParkId(String carParkId) {
        this.carParkId = carParkId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract double calculateCost(double hours, double hourlyRate);
}