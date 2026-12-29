package com.parkease.service;

import com.parkease.exception.ParkingSessionNotFoundException;
import com.parkease.model.ParkingSession;
import com.parkease.model.Space;
import com.parkease.repository.ParkingSessionRepository;
import com.parkease.strategy.ParkingChargeStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class ParkingSessionService {

    private final ParkingSessionRepository parkingSessionRepository;
    private final VehicleService vehicleService;
    private final SpaceService spaceService;
    private final CarParkService carParkService;
    private final ParkingChargeStrategy parkingChargeStrategy;

    public ParkingSessionService(
            ParkingSessionRepository parkingSessionRepository,
            VehicleService vehicleService,
            SpaceService spaceService,
            CarParkService carParkService,
            ParkingChargeStrategy parkingChargeStrategy) {

        this.parkingSessionRepository = parkingSessionRepository;
        this.vehicleService = vehicleService;
        this.spaceService = spaceService;
        this.carParkService = carParkService;
        this.parkingChargeStrategy = parkingChargeStrategy;
    }

    public ParkingSession startSession(
            String vehicleId,
            String spaceId,
            boolean permitHolder) {

        vehicleService.getVehicleById(vehicleId);

        Space space = spaceService.getSpaceById(spaceId);

        if (!space.isAvailable()) {
            throw new IllegalStateException("Parking space is already in use");
        }

        boolean hasActiveSession = parkingSessionRepository.findAll()
                .stream()
                .anyMatch(session ->
                        session.getVehicleId().equals(vehicleId)
                                && session.isActive());

        if (hasActiveSession) {
            throw new IllegalStateException(
                    "Vehicle already has an active parking session");
        }

        space.setAvailable(false);
        spaceService.updateSpace(spaceId, space);

        ParkingSession session = new ParkingSession();

        session.setSessionId(UUID.randomUUID().toString());
        session.setVehicleId(vehicleId);
        session.setSpaceId(spaceId);
        session.setStartTime(LocalDateTime.now());
        session.setActive(true);
        session.setPermitHolder(permitHolder);

        return parkingSessionRepository.save(session);
    }

    public List<ParkingSession> getAllSessions() {
        return parkingSessionRepository.findAll();
    }

    public ParkingSession getSessionById(String sessionId) {
        return parkingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new ParkingSessionNotFoundException(
                        "Parking session not found with ID: " + sessionId
                ));
    }

    public ParkingSession endSession(String sessionId, double hourlyRate) {

        ParkingSession session = getSessionById(sessionId);

        if (!session.isActive()) {
            throw new IllegalStateException(
                    "Parking session is already ended");
        }

        LocalDateTime endTime = LocalDateTime.now();

        session.setEndTime(endTime);
        session.setActive(false);

        long minutes = Duration.between(
                session.getStartTime(), endTime).toMinutes();

        double hours = Math.max(1, Math.ceil(minutes / 60.0));

        Space space = spaceService.getSpaceById(session.getSpaceId());

        BigDecimal totalCharge = parkingChargeStrategy.calculateCharge(
                session, space, hours, hourlyRate);

        session.setTotalCharge(totalCharge);

        space.setAvailable(true);
        spaceService.updateSpace(session.getSpaceId(), space);

        return parkingSessionRepository.save(session);
    }

    // Generate parking management summary using Java Streams
    public Map<String, Long> getParkingSummary() {

        List<Space> spaces = spaceService.getAllSpaces();
        List<ParkingSession> sessions = parkingSessionRepository.findAll();

        long totalSpaces = spaces.size();

        long availableSpaces = spaces.stream()
                .filter(Space::isAvailable)
                .count();

        long occupiedSpaces = spaces.stream()
                .filter(space -> !space.isAvailable())
                .count();

        long activeSessions = sessions.stream()
                .filter(ParkingSession::isActive)
                .count();

        long completedSessions = sessions.stream()
                .filter(session -> !session.isActive())
                .count();

        long totalCarParks = carParkService.getAllCarParks().size();

        return Map.of(
                "totalCarParks", totalCarParks,
                "totalSpaces", totalSpaces,
                "availableSpaces", availableSpaces,
                "occupiedSpaces", occupiedSpaces,
                "activeSessions", activeSessions,
                "completedSessions", completedSessions
        );
    }
}
