package com.parkease.repository;

import com.parkease.model.ParkingSlot;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ParkingSlotRepository {

    private final Map<String, ParkingSlot> slots = new HashMap<>();

    public ParkingSlot save(ParkingSlot slot) {
        slots.put(slot.getSlotId(), slot);
        return slot;
    }

    public List<ParkingSlot> findAll() {
        return new ArrayList<>(slots.values());
    }

    public Optional<ParkingSlot> findById(String id) {
        return Optional.ofNullable(slots.get(id));
    }

    public void deleteById(String slotId) {
        slots.remove(slotId);
    }

}
