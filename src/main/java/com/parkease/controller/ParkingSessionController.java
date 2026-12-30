package com.parkease.controller;

import com.parkease.model.ParkingSession;
import com.parkease.service.ParkingSessionService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parking-sessions")
public class ParkingSessionController {

    private final ParkingSessionService parkingSessionService;

    public ParkingSessionController(ParkingSessionService parkingSessionService) {
        this.parkingSessionService = parkingSessionService;
    }

    @PostMapping("/start")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Start a new parking session")
    public ParkingSession startSession(
            @Valid @RequestBody StartSessionRequest request) {

        return parkingSessionService.startSession(
                request.vehicleId(),
                request.spaceId(),
                request.permitHolder()
        );
    }

    @GetMapping
    @Operation(summary = "Get all parking sessions")
    public List<ParkingSession> getAllSessions() {
        return parkingSessionService.getAllSessions();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a parking session by ID")
    public ParkingSession getSessionById(@PathVariable String id) {
        return parkingSessionService.getSessionById(id);
    }

    @PutMapping("/{id}/end")
    @Operation(summary = "End a parking session and calculate its charge")
    public ParkingSession endSession(
            @PathVariable String id,
            @Valid @RequestBody EndSessionRequest request) {

        return parkingSessionService.endSession(
                id,
                request.hourlyRate()
        );
    }

    @GetMapping("/summary")
    @Operation(summary = "Get parking management summary statistics")
    public Map<String, Long> getParkingSummary() {
        return parkingSessionService.getParkingSummary();
    }

    public record StartSessionRequest(
            @NotBlank(message = "Vehicle ID is required")
            String vehicleId,

            @NotBlank(message = "Space ID is required")
            String spaceId,

            boolean permitHolder
    ) {}

    public record EndSessionRequest(
            @Positive(message = "Hourly rate must be greater than zero")
            double hourlyRate
    ) {}
}
