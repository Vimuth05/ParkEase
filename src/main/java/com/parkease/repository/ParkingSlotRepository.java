package com.parkease.repository;

import com.parkease.model.ParkingSlot;
import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository {

    ParkingSlot save(ParkingSlot slot);

    List<ParkingSlot> findAll();

    Optional<ParkingSlot> findById(String id);

    void deleteById(String slotId);
}