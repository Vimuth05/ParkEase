
package com.parkease.service;

import com.parkease.exception.ParkingSlotNotFoundException;
import com.parkease.model.ParkingSlot;
import com.parkease.repository.ParkingSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParkingSlotService {

    private final ParkingSlotRepository parkingSlotRepository;

    public ParkingSlotService(ParkingSlotRepository parkingSlotRepository) {
        this.parkingSlotRepository = parkingSlotRepository;
    }

    public ParkingSlot saveParkingSlot(ParkingSlot slot) {
        return parkingSlotRepository.save(slot);
    }

    public List<ParkingSlot> getAllParkingSlots() {
        return parkingSlotRepository.findAll();
    }

    public ParkingSlot getParkingSlotById(String id) {
        return parkingSlotRepository.findById(id)
                .orElseThrow(() -> new ParkingSlotNotFoundException(
                        "Parking slot not found with ID: " + id
                ));
    }

    public void deleteParkingSlot(String id) {
        parkingSlotRepository.deleteById(id);
    }

    public ParkingSlot updateParkingSlot(ParkingSlot slot) {
        return parkingSlotRepository.save(slot);
    }

}
