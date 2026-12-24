package com.parkease.repository;

import com.parkease.model.Vehicle;
import java.util.List;
import java.util.Optional;

public interface VehicleRepository {

    Vehicle save(Vehicle vehicle);

    List<Vehicle> findAll();

    Optional<Vehicle> findById(String vehicleId);

    void deleteById(String vehicleId);
}