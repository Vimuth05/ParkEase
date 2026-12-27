
package com.parkease.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ParkingSession {

    @NotBlank(message = "Session ID is required")
    private String sessionId;

    @NotBlank(message = "Vehicle ID is required")
    private String vehicleId;

    @NotBlank(message = "Space ID is required")
    private String spaceId;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private boolean active;

    private boolean permitHolder;

    private BigDecimal totalCharge;

    public ParkingSession() {
    }

    public ParkingSession(String sessionId, String vehicleId,
                          String spaceId, LocalDateTime startTime,
                          LocalDateTime endTime, boolean active,
                          boolean permitHolder, BigDecimal totalCharge) {
        this.sessionId = sessionId;
        this.vehicleId = vehicleId;
        this.spaceId = spaceId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.active = active;
        this.permitHolder = permitHolder;
        this.totalCharge = totalCharge;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getSpaceId() {
        return spaceId;
    }

    public void setSpaceId(String spaceId) {
        this.spaceId = spaceId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isPermitHolder() {
        return permitHolder;
    }

    public void setPermitHolder(boolean permitHolder) {
        this.permitHolder = permitHolder;
    }

    public BigDecimal getTotalCharge() {
        return totalCharge;
    }

    public void setTotalCharge(BigDecimal totalCharge) {
        this.totalCharge = totalCharge;
    }
}
