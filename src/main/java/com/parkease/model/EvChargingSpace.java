package com.parkease.model;

public class EvChargingSpace extends Space {

    public EvChargingSpace() {
        super();
    }

    public EvChargingSpace(String spaceId, String spaceNumber,
                           String carParkId, boolean available) {
        super(spaceId, spaceNumber, carParkId, available);
    }

    @Override
    public double calculateCost(double hours, double hourlyRate) {
        double chargingFee = 200.0;
        return (hours * hourlyRate) + chargingFee;
    }
}