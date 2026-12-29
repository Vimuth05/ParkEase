package com.parkease.service;

import com.parkease.exception.ParkingSessionNotFoundException;
import com.parkease.model.CarPark;
import com.parkease.model.ParkingSession;
import com.parkease.model.Space;
import com.parkease.model.StandardSpace;
import com.parkease.repository.ParkingSessionRepository;
import com.parkease.strategy.ParkingChargeStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ParkingSessionServiceTest {

    private ParkingSessionRepository parkingSessionRepository;
    private VehicleService vehicleService;
    private SpaceService spaceService;
    private CarParkService carParkService;
    private ParkingChargeStrategy parkingChargeStrategy;
    private ParkingSessionService parkingSessionService;

    @BeforeEach
    void setUp() {
        parkingSessionRepository = mock(ParkingSessionRepository.class);
        vehicleService = mock(VehicleService.class);
        spaceService = mock(SpaceService.class);
        carParkService = mock(CarParkService.class);
        parkingChargeStrategy = mock(ParkingChargeStrategy.class);

        parkingSessionService = new ParkingSessionService(
                parkingSessionRepository,
                vehicleService,
                spaceService,
                carParkService,
                parkingChargeStrategy
        );
    }

    @Test
    void shouldStartParkingSessionSuccessfully() {
        Space space = new StandardSpace(
                "S001", "A1", "CP001", true);

        when(spaceService.getSpaceById("S001")).thenReturn(space);
        when(parkingSessionRepository.findAll()).thenReturn(List.of());
        when(parkingSessionRepository.save(any(ParkingSession.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ParkingSession result = parkingSessionService.startSession(
                "V001", "S001", false);

        assertNotNull(result.getSessionId());
        assertEquals("V001", result.getVehicleId());
        assertEquals("S001", result.getSpaceId());
        assertTrue(result.isActive());
        assertNotNull(result.getStartTime());
        assertFalse(space.isAvailable());

        verify(vehicleService).getVehicleById("V001");
        verify(spaceService).updateSpace("S001", space);
        verify(parkingSessionRepository).save(any(ParkingSession.class));
    }

    @Test
    void shouldRejectStartingSessionWhenSpaceIsOccupied() {
        Space space = new StandardSpace(
                "S001", "A1", "CP001", false);

        when(spaceService.getSpaceById("S001")).thenReturn(space);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> parkingSessionService.startSession(
                        "V001", "S001", false)
        );

        assertEquals("Parking space is already in use",
                exception.getMessage());

        verify(parkingSessionRepository, never())
                .save(any(ParkingSession.class));
        verify(spaceService, never()).updateSpace(anyString(), any());
    }

    @Test
    void shouldRejectVehicleWithExistingActiveSession() {
        Space space = new StandardSpace(
                "S001", "A1", "CP001", true);

        ParkingSession existingSession = new ParkingSession();
        existingSession.setSessionId("PS001");
        existingSession.setVehicleId("V001");
        existingSession.setActive(true);

        when(spaceService.getSpaceById("S001")).thenReturn(space);
        when(parkingSessionRepository.findAll())
                .thenReturn(List.of(existingSession));

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> parkingSessionService.startSession(
                        "V001", "S001", false)
        );

        assertEquals(
                "Vehicle already has an active parking session",
                exception.getMessage()
        );

        verify(parkingSessionRepository, never())
                .save(any(ParkingSession.class));
        verify(spaceService, never()).updateSpace(anyString(), any());
    }

    @Test
    void shouldEndSessionAndCalculateParkingCharge() {
        ParkingSession session = new ParkingSession();
        session.setSessionId("PS001");
        session.setVehicleId("V001");
        session.setSpaceId("S001");
        session.setStartTime(LocalDateTime.now().minusHours(2));
        session.setActive(true);

        Space space = new StandardSpace(
                "S001", "A1", "CP001", false);

        when(parkingSessionRepository.findById("PS001"))
                .thenReturn(Optional.of(session));
        when(spaceService.getSpaceById("S001")).thenReturn(space);
        when(parkingChargeStrategy.calculateCharge(
                any(ParkingSession.class),
                eq(space),
                anyDouble(),
                eq(100.0)))
                .thenReturn(new BigDecimal("200.00"));
        when(parkingSessionRepository.save(any(ParkingSession.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ParkingSession result =
                parkingSessionService.endSession("PS001", 100.0);

        assertFalse(result.isActive());
        assertNotNull(result.getEndTime());
        assertEquals(new BigDecimal("200.00"), result.getTotalCharge());
        assertTrue(space.isAvailable());

        verify(spaceService).updateSpace("S001", space);
        verify(parkingSessionRepository).save(session);
    }

    @Test
    void shouldRejectEndingAnAlreadyEndedSession() {
        ParkingSession session = new ParkingSession();
        session.setSessionId("PS001");
        session.setActive(false);

        when(parkingSessionRepository.findById("PS001"))
                .thenReturn(Optional.of(session));

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> parkingSessionService.endSession("PS001", 100.0)
        );

        assertEquals("Parking session is already ended",
                exception.getMessage());

        verify(parkingChargeStrategy, never())
                .calculateCharge(any(), any(), anyDouble(), anyDouble());
        verify(parkingSessionRepository, never())
                .save(any(ParkingSession.class));
    }

    @Test
    void shouldThrowExceptionWhenParkingSessionDoesNotExist() {
        when(parkingSessionRepository.findById("INVALID"))
                .thenReturn(Optional.empty());

        ParkingSessionNotFoundException exception = assertThrows(
                ParkingSessionNotFoundException.class,
                () -> parkingSessionService.getSessionById("INVALID")
        );

        assertEquals(
                "Parking session not found with ID: INVALID",
                exception.getMessage()
        );

        verify(parkingSessionRepository).findById("INVALID");
    }

    @Test
    void shouldGenerateCorrectParkingSummary() {
        List<Space> spaces = List.of(
                new StandardSpace("S001", "A1", "CP001", true),
                new StandardSpace("S002", "A2", "CP001", true),
                new StandardSpace("S003", "A3", "CP001", false)
        );

        ParkingSession activeSession = new ParkingSession();
        activeSession.setActive(true);

        ParkingSession completedSession = new ParkingSession();
        completedSession.setActive(false);

        when(spaceService.getAllSpaces()).thenReturn(spaces);
        when(parkingSessionRepository.findAll())
                .thenReturn(List.of(activeSession, completedSession));
        when(carParkService.getAllCarParks())
                .thenReturn(List.of(
                        new CarPark("CP001", "Main Car Park", "Colombo", 3),
                        new CarPark("CP002", "City Car Park", "Kandy", 5)
                ));

        Map<String, Long> summary =
                parkingSessionService.getParkingSummary();

        assertEquals(2L, summary.get("totalCarParks"));
        assertEquals(3L, summary.get("totalSpaces"));
        assertEquals(2L, summary.get("availableSpaces"));
        assertEquals(1L, summary.get("occupiedSpaces"));
        assertEquals(1L, summary.get("activeSessions"));
        assertEquals(1L, summary.get("completedSessions"));
    }
}
