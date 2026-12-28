package com.parkease.service;

import com.parkease.model.CarPark;
import com.parkease.model.ParkingAvailabilityReport;
import com.parkease.model.StandardSpace;
import com.parkease.model.Space;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ParkingAvailabilityReportServiceTest {

    private CarParkService carParkService;
    private SpaceService spaceService;
    private ParkingAvailabilityReportService reportService;

    @BeforeEach
    void setUp() {
        carParkService = mock(CarParkService.class);
        spaceService = mock(SpaceService.class);

        reportService = new ParkingAvailabilityReportService(
                carParkService, spaceService);
    }

    @Test
    void shouldGenerateReportWithCorrectAvailabilityCounts() {
        CarPark carPark = new CarPark(
                "CP001", "Main Car Park", "Colombo", 3);

        List<Space> spaces = List.of(
                new StandardSpace("S001", "A1", "CP001", true),
                new StandardSpace("S002", "A2", "CP001", true),
                new StandardSpace("S003", "A3", "CP001", false)
        );

        when(spaceService.getSpacesByCarParkId("CP001"))
                .thenReturn(spaces);

        ParkingAvailabilityReport report =
                reportService.generateReportForCarPark(carPark);

        assertEquals(3, report.getTotalSpaces());
        assertEquals(2, report.getAvailableSpaces());
        assertEquals(1, report.getOccupiedSpaces());
        assertEquals(66.67, report.getAvailabilityPercentage(), 0.01);

        verify(spaceService).getSpacesByCarParkId("CP001");
    }

    @Test
    void shouldReturnZeroAvailabilityForCarParkWithNoSpaces() {
        CarPark carPark = new CarPark(
                "CP002", "Empty Car Park", "Kandy", 5);

        when(spaceService.getSpacesByCarParkId("CP002"))
                .thenReturn(List.of());

        ParkingAvailabilityReport report =
                reportService.generateReportForCarPark(carPark);

        assertEquals(0, report.getTotalSpaces());
        assertEquals(0, report.getAvailableSpaces());
        assertEquals(0, report.getOccupiedSpaces());
        assertEquals(0.0, report.getAvailabilityPercentage(), 0.01);
    }

    @Test
    void shouldGenerateReportsForAllCarParks() {
        CarPark carPark1 = new CarPark(
                "CP001", "Main Car Park", "Colombo", 2);

        CarPark carPark2 = new CarPark(
                "CP002", "City Car Park", "Kandy", 3);

        when(carParkService.getAllCarParks())
                .thenReturn(List.of(carPark1, carPark2));

        when(spaceService.getSpacesByCarParkId("CP001"))
                .thenReturn(List.of(
                        new StandardSpace("S001", "A1", "CP001", true),
                        new StandardSpace("S002", "A2", "CP001", false)
                ));

        when(spaceService.getSpacesByCarParkId("CP002"))
                .thenReturn(List.of(
                        new StandardSpace("S003", "B1", "CP002", true)
                ));

        List<ParkingAvailabilityReport> reports =
                reportService.generateReports();

        assertEquals(2, reports.size());

        assertEquals("CP001", reports.get(0).getCarParkId());
        assertEquals(2, reports.get(0).getTotalSpaces());
        assertEquals(50.0, reports.get(0).getAvailabilityPercentage(), 0.01);

        assertEquals("CP002", reports.get(1).getCarParkId());
        assertEquals(1, reports.get(1).getTotalSpaces());
        assertEquals(100.0, reports.get(1).getAvailabilityPercentage(), 0.01);

        verify(carParkService).getAllCarParks();
    }
}
