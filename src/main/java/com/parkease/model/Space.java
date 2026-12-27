
package com.parkease.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.NotBlank;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "spaceType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StandardSpace.class, name = "STANDARD"),
        @JsonSubTypes.Type(value = AccessibleSpace.class, name = "ACCESSIBLE"),
        @JsonSubTypes.Type(value = EvChargingSpace.class, name = "EV_CHARGING")
})
public abstract class Space {

    @NotBlank(message = "Space ID is required")
    private String spaceId;

    @NotBlank(message = "Space number is required")
    private String spaceNumber;

    @NotBlank(message = "Car park ID is required")
    private String carParkId;

    private boolean available;

    public Space() {
    }

    public Space(String spaceId, String spaceNumber,
                 String carParkId, boolean available) {
        this.spaceId = spaceId;
        this.spaceNumber = spaceNumber;
        this.carParkId = carParkId;
        this.available = available;
    }

    public String getSpaceId() {
        return spaceId;
    }

    public void setSpaceId(String spaceId) {
        this.spaceId = spaceId;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public void setSpaceNumber(String spaceNumber) {
        this.spaceNumber = spaceNumber;
    }

    public String getCarParkId() {
        return carParkId;
    }

    public void setCarParkId(String carParkId) {
        this.carParkId = carParkId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract double calculateCost(double hours, double hourlyRate);
}
