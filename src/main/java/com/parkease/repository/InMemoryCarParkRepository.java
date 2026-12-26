package com.parkease.repository;

import com.parkease.model.CarPark;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCarParkRepository implements CarParkRepository {

    private final Map<String, CarPark> carParks = new HashMap<>();

    @Override
    public CarPark save(CarPark carPark) {
        carParks.put(carPark.getCarParkId(), carPark);
        return carPark;
    }

    @Override
    public List<CarPark> findAll() {
        return new ArrayList<>(carParks.values());
    }

    @Override
    public Optional<CarPark> findById(String carParkId) {
        return Optional.ofNullable(carParks.get(carParkId));
    }

    @Override
    public void deleteById(String carParkId) {
        carParks.remove(carParkId);
    }
}