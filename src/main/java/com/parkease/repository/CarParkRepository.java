package com.parkease.repository;

import com.parkease.model.CarPark;

import java.util.List;
import java.util.Optional;

public interface CarParkRepository {

    CarPark save(CarPark carPark);

    List<CarPark> findAll();

    Optional<CarPark> findById(String carParkId);

    void deleteById(String carParkId);
}