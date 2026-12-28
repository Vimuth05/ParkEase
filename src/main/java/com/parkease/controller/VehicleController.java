package com.parkease.controller;

import com.parkease.model.Vehicle;
import com.parkease.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @Operation(summary = "Register a new vehicle")
    @PostMapping
    public Vehicle createVehicle(@Valid @RequestBody Vehicle vehicle) {
        return vehicleService.saveVehicle(vehicle);
    }

    @Operation(summary = "Get all registered vehicles")
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @Operation(summary = "Get a vehicle by ID")
    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable String id) {
        return vehicleService.getVehicleById(id);
    }

    @Operation(summary = "Update a vehicle")
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable String id,
            @Valid @RequestBody Vehicle vehicle) {
        vehicle.setVehicleId(id);
        return vehicleService.updateVehicle(vehicle);
    }

    @Operation(summary = "Delete a vehicle")
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable String id) {
        vehicleService.deleteVehicle(id);
    }

    @Operation(summary = "Search vehicles by registration number, type or owner name")
    @GetMapping("/search")
    public List<Vehicle> searchVehicles(@RequestParam String keyword) {
        return vehicleService.searchVehicles(keyword);
    }
}
