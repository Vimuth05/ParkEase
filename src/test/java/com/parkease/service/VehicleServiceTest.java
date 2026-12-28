package com.parkease.service;

import com.parkease.exception.VehicleNotFoundException;
import com.parkease.model.Vehicle;
import com.parkease.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private Vehicle vehicle;

    @BeforeEach
    void setUp() {
        vehicle = new Vehicle(
                "V001",
                "ABC-1234",
                "CAR",
                "John"
        );
    }

    @Test
    void shouldSaveVehicleSuccessfully() {
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);

        Vehicle result = vehicleService.saveVehicle(vehicle);

        assertNotNull(result);
        assertEquals("V001", result.getVehicleId());
        verify(vehicleRepository).save(vehicle);
    }

    @Test
    void shouldReturnAllVehicles() {
        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));

        List<Vehicle> result = vehicleService.getAllVehicles();

        assertEquals(1, result.size());
        assertEquals("ABC-1234", result.get(0).getRegistrationNumber());
        verify(vehicleRepository).findAll();
    }

    @Test
    void shouldReturnVehicleById() {
        when(vehicleRepository.findById("V001"))
                .thenReturn(Optional.of(vehicle));

        Vehicle result = vehicleService.getVehicleById("V001");

        assertEquals("V001", result.getVehicleId());
        assertEquals("John", result.getOwnerName());
    }

    @Test
    void shouldThrowExceptionWhenVehicleDoesNotExist() {
        when(vehicleRepository.findById("V999"))
                .thenReturn(Optional.empty());

        assertThrows(
                VehicleNotFoundException.class,
                () -> vehicleService.getVehicleById("V999")
        );
    }

    @Test
    void shouldSearchVehiclesByKeyword() {
        Vehicle secondVehicle = new Vehicle(
                "V002",
                "XYZ-5678",
                "VAN",
                "David"
        );

        when(vehicleRepository.findAll())
                .thenReturn(List.of(vehicle, secondVehicle));

        List<Vehicle> result = vehicleService.searchVehicles("car");

        assertEquals(1, result.size());
        assertEquals("V001", result.get(0).getVehicleId());
    }
}
