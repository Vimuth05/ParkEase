package com.parkease.exception;

public class CarParkNotFoundException extends RuntimeException {

    public CarParkNotFoundException(String message) {
        super(message);
    }
}