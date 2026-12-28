package com.parkease.strategy;

import com.parkease.model.ParkingSession;
import com.parkease.model.Space;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class VariantBStrategy implements ParkingChargeStrategy {

    @Override
    public BigDecimal calculateCharge(
            ParkingSession session,
            Space space,
            double hours,
            double hourlyRate
    ) {
        if (session.isPermitHolder()) {
            return BigDecimal.ZERO;
        }

        return BigDecimal.valueOf(
                space.calculateCost(hours, hourlyRate)
        ).setScale(2, RoundingMode.HALF_UP);
    }
}
