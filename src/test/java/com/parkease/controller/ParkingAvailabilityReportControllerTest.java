package com.parkease.controller;

import com.parkease.model.ParkingAvailabilityReport;
import com.parkease.service.ParkingAvailabilityReportService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ParkingAvailabilityReportController.class)
class ParkingAvailabilityReportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ParkingAvailabilityReportService reportService;

    @Test
    void shouldReturnParkingAvailabilityReports() throws Exception {

        ParkingAvailabilityReport report =
                new ParkingAvailabilityReport(
                        "CP001",
                        "Main Car Park",
                        "Colombo",
                        5,
                        4,
                        1,
                        80.0
                );

        when(reportService.generateReports())
                .thenReturn(List.of(report));

        mockMvc.perform(get("/api/parking-reports/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].carParkId").value("CP001"))
                .andExpect(jsonPath("$[0].totalSpaces").value(5))
                .andExpect(jsonPath("$[0].availableSpaces").value(4))
                .andExpect(jsonPath("$[0].occupiedSpaces").value(1))
                .andExpect(jsonPath("$[0].availabilityPercentage").value(80.0));
    }
}
