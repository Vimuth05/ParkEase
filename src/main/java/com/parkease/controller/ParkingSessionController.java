package com.parkease.controller;

import com.parkease.model.ParkingSession;
import com.parkease.service.ParkingSessionService;
import io.swagger.v3.oas.annotations.Operation;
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
            @RequestBody StartSessionRequest request) {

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
            @RequestBody EndSessionRequest request) {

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
            String vehicleId,
            String spaceId,
            boolean permitHolder
    ) {}

    public record EndSessionRequest(
            double hourlyRate
    ) {}
}
