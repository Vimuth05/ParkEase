package com.parkease.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ParkingSlotNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleParkingSlotNotFound(
            ParkingSlotNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(VehicleNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleVehicleNotFound(
            VehicleNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(CarParkNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleCarParkNotFound(
            CarParkNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(SpaceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleSpaceNotFound(
            SpaceNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }

    // Handle invalid parking session operations
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleIllegalState(
            IllegalStateException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(ParkingSessionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleParkingSessionNotFound(
            ParkingSessionNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }
}
