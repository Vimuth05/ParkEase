
package com.parkease.controller;

import com.parkease.model.ParkingSlot;
import com.parkease.service.ParkingSlotService;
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
    public ParkingSlot createParkingSlot(@Valid @RequestBody ParkingSlot slot) {
        return parkingSlotService.saveParkingSlot(slot);
    }


    @GetMapping
    public List<ParkingSlot> getAllParkingSlots() {
        return parkingSlotService.getAllParkingSlots();
    }

    @GetMapping("/{id}")
    public ParkingSlot getParkingSlotById(@PathVariable String id) {
        return parkingSlotService.getParkingSlotById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteParkingSlot(@PathVariable String id) {
        parkingSlotService.deleteParkingSlot(id);
    }


    @PutMapping("/{id}")
    public ParkingSlot updateParkingSlot(
            @PathVariable String id,
            @Valid @RequestBody ParkingSlot slot) {

        slot.setSlotId(id);
        return parkingSlotService.updateParkingSlot(slot);
    }

}
