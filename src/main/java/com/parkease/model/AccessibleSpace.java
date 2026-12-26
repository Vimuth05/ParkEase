package com.parkease.model;

public class AccessibleSpace extends Space {

    public AccessibleSpace() {
        super();
    }

    public AccessibleSpace(String spaceId, String spaceNumber,
                           String carParkId, boolean available) {
        super(spaceId, spaceNumber, carParkId, available);
    }

    @Override
    public double calculateCost(double hours, double hourlyRate) {
        return hours * hourlyRate;
    }
}