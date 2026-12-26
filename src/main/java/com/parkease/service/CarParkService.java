package com.parkease.service;

import com.parkease.exception.CarParkNotFoundException;
import com.parkease.model.CarPark;
import com.parkease.repository.CarParkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarParkService {

    private final CarParkRepository carParkRepository;

    // Constructor injection
    public CarParkService(CarParkRepository carParkRepository) {
        this.carParkRepository = carParkRepository;
    }

    // Create a car park
    public CarPark saveCarPark(CarPark carPark) {
        return carParkRepository.save(carPark);
    }

    // Get all car parks
    public List<CarPark> getAllCarParks() {
        return carParkRepository.findAll();
    }

    // Get a car park by ID
    public CarPark getCarParkById(String carParkId) {
        return carParkRepository.findById(carParkId)
                .orElseThrow(() -> new CarParkNotFoundException(
                        "Car park not found with ID: " + carParkId));
    }

    // Update a car park
    public CarPark updateCarPark(CarPark carPark) {
        return carParkRepository.save(carPark);
    }

    // Delete a car park
    public void deleteCarPark(String carParkId) {
        getCarParkById(carParkId);
        carParkRepository.deleteById(carParkId);
    }
}