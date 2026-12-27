package com.parkease.exception;

public class SpaceNotFoundException extends RuntimeException {

    public SpaceNotFoundException(String message) {
        super(message);
    }
}