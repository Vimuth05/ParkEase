package com.parkease.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public class CarPark {

    @NotBlank(message = "Car park ID is required")
    private String carParkId;

    @NotBlank(message = "Car park name is required")
    private String name;

    @NotBlank(message = "Car park location is required")
    private String location;

    @NotNull(message = "Total spaces is required")
    @Min(value = 1, message = "A car park must have at least one space")
    private Integer totalSpaces;

    public CarPark() {
    }

    public CarPark(String carParkId, String name,
                   String location, Integer totalSpaces) {
        this.carParkId = carParkId;
        this.name = name;
        this.location = location;
        this.totalSpaces = totalSpaces;
    }

    public String getCarParkId() {
        return carParkId;
    }

    public void setCarParkId(String carParkId) {
        this.carParkId = carParkId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getTotalSpaces() {
        return totalSpaces;
    }

    public void setTotalSpaces(Integer totalSpaces) {
        this.totalSpaces = totalSpaces;
    }
}