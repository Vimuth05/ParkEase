package com.parkease.model;

public class StandardSpace extends Space {

    public StandardSpace() {
        super();
    }

    public StandardSpace(String spaceId, String spaceNumber,
                         String carParkId, boolean available) {
        super(spaceId, spaceNumber, carParkId, available);
    }

    @Override
    public double calculateCost(double hours, double hourlyRate) {
        return hours * hourlyRate;
    }
}