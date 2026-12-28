package com.parkease.repository;

import com.parkease.model.ParkingSession;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryParkingSessionRepository implements ParkingSessionRepository {

    private final Map<String, ParkingSession> sessions = new HashMap<>();

    @Override
    public ParkingSession save(ParkingSession session) {
        sessions.put(session.getSessionId(), session);
        return session;
    }

    @Override
    public List<ParkingSession> findAll() {
        return new ArrayList<>(sessions.values());
    }

    @Override
    public Optional<ParkingSession> findById(String sessionId) {
        return Optional.ofNullable(sessions.get(sessionId));
    }

    @Override
    public void deleteById(String sessionId) {
        sessions.remove(sessionId);
    }
}