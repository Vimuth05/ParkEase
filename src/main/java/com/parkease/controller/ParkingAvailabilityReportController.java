package com.parkease.controller;

import com.parkease.model.ParkingAvailabilityReport;
import com.parkease.service.ParkingAvailabilityReportService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking-reports")
public class ParkingAvailabilityReportController {

    private final ParkingAvailabilityReportService reportService;

    public ParkingAvailabilityReportController(
            ParkingAvailabilityReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/availability")
    @Operation(summary = "Generate parking availability reports for all car parks")
    public List<ParkingAvailabilityReport> getAvailabilityReports() {
        return reportService.generateReports();
    }
}
