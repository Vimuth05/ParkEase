package com.parkease.strategy;

import com.parkease.model.ParkingSession;
import com.parkease.model.Space;

import java.math.BigDecimal;

public interface ParkingChargeStrategy {

    BigDecimal calculateCharge(
            ParkingSession session,
            Space space,
            double hours,
            double hourlyRate
    );
}
