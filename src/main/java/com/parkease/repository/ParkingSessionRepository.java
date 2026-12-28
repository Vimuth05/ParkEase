package com.parkease.repository;

import com.parkease.model.ParkingSession;

import java.util.List;
import java.util.Optional;

public interface ParkingSessionRepository {

    ParkingSession save(ParkingSession session);

    List<ParkingSession> findAll();

    Optional<ParkingSession> findById(String sessionId);

    void deleteById(String sessionId);
}