
package com.parkease.model;

import jakarta.validation.constraints.NotBlank;

public class ParkingSlot {

    @NotBlank(message = "Slot ID is required")
    private String slotId;

    @NotBlank(message = "Slot number is required")
    private String slotNumber;

    @NotBlank(message = "Vehicle type is required")
    private String vehicleType;

    private boolean available;

    public ParkingSlot() {
    }

    public ParkingSlot(String slotId, String slotNumber, String vehicleType, boolean available) {
        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.vehicleType = vehicleType;
        this.available = available;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
