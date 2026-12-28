package com.parkease.controller;

import com.parkease.model.CarPark;
import com.parkease.model.Space;
import com.parkease.service.CarParkService;
import com.parkease.service.SpaceService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/car-parks")
public class CarParkController {

    private final CarParkService carParkService;
    private final SpaceService spaceService;

    public CarParkController(
            CarParkService carParkService,
            SpaceService spaceService) {
        this.carParkService = carParkService;
        this.spaceService = spaceService;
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

    @GetMapping("/{id}/spaces")
    @Operation(summary = "Get all spaces belonging to a car park")
    public List<Space> getSpacesByCarParkId(@PathVariable String id) {
        carParkService.getCarParkById(id);
        return spaceService.getSpacesByCarParkId(id);
    }
}
