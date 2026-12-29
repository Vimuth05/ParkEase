package com.parkease.exception;

public class ParkingSessionNotFoundException extends RuntimeException {

    public ParkingSessionNotFoundException(String message) {
        super(message);
    }
}
