package com.parkease.service;

import com.parkease.model.CarPark;
import com.parkease.model.ParkingAvailabilityReport;
import com.parkease.model.Space;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingAvailabilityReportService {

    private final CarParkService carParkService;
    private final SpaceService spaceService;

    public ParkingAvailabilityReportService(
            CarParkService carParkService,
            SpaceService spaceService) {
        this.carParkService = carParkService;
        this.spaceService = spaceService;
    }

    public List<ParkingAvailabilityReport> generateReports() {

        return carParkService.getAllCarParks()
                .stream()
                .map(this::generateReportForCarPark)
                .toList();
    }

    public ParkingAvailabilityReport generateReportForCarPark(
            CarPark carPark) {

        List<Space> spaces = spaceService.getSpacesByCarParkId(
                carPark.getCarParkId());

        int totalSpaces = spaces.size();

        long availableSpaces = spaces.stream()
                .filter(Space::isAvailable)
                .count();

        long occupiedSpaces = spaces.stream()
                .filter(space -> !space.isAvailable())
                .count();

        double availabilityPercentage = totalSpaces == 0
                ? 0.0
                : (availableSpaces * 100.0) / totalSpaces;

        return new ParkingAvailabilityReport(
                carPark.getCarParkId(),
                carPark.getName(),
                carPark.getLocation(),
                totalSpaces,
                availableSpaces,
                occupiedSpaces,
                Math.round(availabilityPercentage * 100.0) / 100.0
        );
    }
}
