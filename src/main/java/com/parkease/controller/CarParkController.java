package com.parkease.controller;

import com.parkease.model.CarPark;
import com.parkease.service.CarParkService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/car-parks")
public class CarParkController {

    private final CarParkService carParkService;

    public CarParkController(CarParkService carParkService) {
        this.carParkService = carParkService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new car park")
    public CarPark createCarPark(@Valid @RequestBody CarPark carPark) {
        return carParkService.saveCarPark(carPark);
    }

    @GetMapping
    @Operation(summary = "Get all car parks")
    public List<CarPark> getAllCarParks() {
        return carParkService.getAllCarParks();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a car park by ID")
    public CarPark getCarParkById(@PathVariable String id) {
        return carParkService.getCarParkById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a car park")
    public CarPark updateCarPark(
            @PathVariable String id,
            @Valid @RequestBody CarPark carPark) {
        carPark.setCarParkId(id);
        return carParkService.updateCarPark(carPark);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a car park")
    public void deleteCarPark(@PathVariable String id) {
        carParkService.deleteCarPark(id);
    }
}