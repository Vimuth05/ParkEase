package com.parkease.controller;

import com.parkease.model.ParkingSlot;
import com.parkease.service.ParkingSlotService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking-slots")
public class ParkingSlotController {

    private final ParkingSlotService parkingSlotService;

    public ParkingSlotController(ParkingSlotService parkingSlotService) {
        this.parkingSlotService = parkingSlotService;
    }

    @PostMapping
    @Operation(summary = "Create a new parking slot")
    public ParkingSlot createParkingSlot(@Valid @RequestBody ParkingSlot slot) {
        return parkingSlotService.saveParkingSlot(slot);
    }

    @GetMapping
    @Operation(summary = "Get all parking slots")
    public List<ParkingSlot> getAllParkingSlots() {
        return parkingSlotService.getAllParkingSlots();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a parking slot by ID")
    public ParkingSlot getParkingSlotById(@PathVariable String id) {
        return parkingSlotService.getParkingSlotById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a parking slot")
    public void deleteParkingSlot(@PathVariable String id) {
        parkingSlotService.deleteParkingSlot(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a parking slot")
    public ParkingSlot updateParkingSlot(
            @PathVariable String id,
            @Valid @RequestBody ParkingSlot slot) {

        slot.setSlotId(id);
        return parkingSlotService.updateParkingSlot(slot);
    }
}
