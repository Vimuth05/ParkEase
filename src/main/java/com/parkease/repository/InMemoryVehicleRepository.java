package com.parkease.repository;

import com.parkease.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryVehicleRepository implements VehicleRepository {

    private final Map<String, Vehicle> vehicles = new HashMap<>();

    @Override
    public Vehicle save(Vehicle vehicle) {
        vehicles.put(vehicle.getVehicleId(), vehicle);
        return vehicle;
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    @Override
    public Optional<Vehicle> findById(String vehicleId) {
        return Optional.ofNullable(vehicles.get(vehicleId));
    }

    @Override
    public void deleteById(String vehicleId) {
        vehicles.remove(vehicleId);
    }
}