package com.parkease.repository;

import com.parkease.model.ParkingSlot;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryParkingSlotRepository implements ParkingSlotRepository {

    private final Map<String, ParkingSlot> slots = new HashMap<>();

    @Override
    public ParkingSlot save(ParkingSlot slot) {
        slots.put(slot.getSlotId(), slot);
        return slot;
    }

    @Override
    public List<ParkingSlot> findAll() {
        return new ArrayList<>(slots.values());
    }

    @Override
    public Optional<ParkingSlot> findById(String id) {
        return Optional.ofNullable(slots.get(id));
    }

    @Override
    public void deleteById(String slotId) {
        slots.remove(slotId);
    }
}