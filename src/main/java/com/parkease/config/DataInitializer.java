
package com.parkease.config;

import com.parkease.model.*;
import com.parkease.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VehicleRepository vehicleRepository;
    private final CarParkRepository carParkRepository;
    private final SpaceRepository spaceRepository;
    private final ParkingSessionRepository parkingSessionRepository;

    public DataInitializer(
            VehicleRepository vehicleRepository,
            CarParkRepository carParkRepository,
            SpaceRepository spaceRepository,
            ParkingSessionRepository parkingSessionRepository) {

        this.vehicleRepository = vehicleRepository;
        this.carParkRepository = carParkRepository;
        this.spaceRepository = spaceRepository;
        this.parkingSessionRepository = parkingSessionRepository;
    }

    @Override
    public void run(String... args) {

        // Avoid inserting duplicate sample data
        if (!vehicleRepository.findAll().isEmpty()
                || !carParkRepository.findAll().isEmpty()
                || !spaceRepository.findAll().isEmpty()
                || !parkingSessionRepository.findAll().isEmpty()) {
            return;
        }

        // 1. Sample Car Parks
        carParkRepository.save(
                new CarPark("CP001", "Main Car Park", "Colombo", 50));
        carParkRepository.save(
                new CarPark("CP002", "City Centre Parking", "Kandy", 40));
        carParkRepository.save(
                new CarPark("CP003", "Beachside Parking", "Negombo", 30));
        carParkRepository.save(
                new CarPark("CP004", "Airport Parking", "Katunayake", 60));
        carParkRepository.save(
                new CarPark("CP005", "Shopping Mall Parking", "Galle", 45));

        // 2. Sample Vehicles
        vehicleRepository.save(
                new Vehicle("V001", "CAB-1234", "CAR", "Kamal Perera"));
        vehicleRepository.save(
                new Vehicle("V002", "ABC-5678", "CAR", "Nimal Silva"));
        vehicleRepository.save(
                new Vehicle("V003", "WP-BD-1234", "MOTORCYCLE", "Amal Fernando"));
        vehicleRepository.save(
                new Vehicle("V004", "CAA-9876", "VAN", "Sunil Jayasuriya"));
        vehicleRepository.save(
                new Vehicle("V005", "WP-CB-4567", "CAR", "Kasun Fernando"));

        // 3. Sample Parking Spaces
        spaceRepository.save(
                new StandardSpace("S001", "A01", "CP001", true));
        spaceRepository.save(
                new StandardSpace("S002", "A02", "CP002", true));
        spaceRepository.save(
                new AccessibleSpace("S003", "B01", "CP003", true));
        spaceRepository.save(
                new AccessibleSpace("S004", "B02", "CP004", true));
        spaceRepository.save(
                new EvChargingSpace("S005", "C01", "CP005", true));

        // 4. Sample Completed Parking Sessions
        LocalDateTime now = LocalDateTime.now();

        parkingSessionRepository.save(
                new ParkingSession(
                        "PS001", "V001", "S001",
                        now.minusDays(5), now.minusDays(5).plusHours(2),
                        false, true, BigDecimal.ZERO));

        parkingSessionRepository.save(
                new ParkingSession(
                        "PS002", "V002", "S002",
                        now.minusDays(4), now.minusDays(4).plusHours(3),
                        false, false, new BigDecimal("300.00")));

        parkingSessionRepository.save(
                new ParkingSession(
                        "PS003", "V003", "S003",
                        now.minusDays(3), now.minusDays(3).plusHours(1),
                        false, false, new BigDecimal("100.00")));

        parkingSessionRepository.save(
                new ParkingSession(
                        "PS004", "V004", "S004",
                        now.minusDays(2), now.minusDays(2).plusHours(2),
                        false, true, BigDecimal.ZERO));

        parkingSessionRepository.save(
                new ParkingSession(
                        "PS005", "V005", "S005",
                        now.minusDays(1), now.minusDays(1).plusHours(2),
                        false, false, new BigDecimal("400.00")));

        System.out.println("ParkEase sample data initialized successfully!");
    }
}
