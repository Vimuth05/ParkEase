package com.parkease.service;

import com.parkease.exception.VehicleNotFoundException;
import com.parkease.model.Vehicle;
import com.parkease.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleById(String vehicleId) {
        return vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new VehicleNotFoundException(
                        "Vehicle not found with ID: " + vehicleId));
    }

    public Vehicle updateVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(String vehicleId) {
        vehicleRepository.deleteById(vehicleId);
    }

    public List<Vehicle> searchVehicles(String keyword) {
        String searchKeyword = keyword.toLowerCase().trim();

        return vehicleRepository.findAll().stream()
                .filter(vehicle ->
                        vehicle.getRegistrationNumber().toLowerCase().contains(searchKeyword)
                                || vehicle.getVehicleType().toLowerCase().contains(searchKeyword)
                                || vehicle.getOwnerName().toLowerCase().contains(searchKeyword))
                .toList();
    }
}
