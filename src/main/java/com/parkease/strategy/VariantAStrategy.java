package com.parkease.strategy;

import com.parkease.model.ParkingSession;
import com.parkease.model.Space;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class VariantAStrategy implements ParkingChargeStrategy {

    @Override
    public BigDecimal calculateCharge(
            ParkingSession session,
            Space space,
            double hours,
            double hourlyRate
    ) {
        double firstTier = Math.min(hours, 2);
        double secondTier = Math.min(Math.max(hours - 2, 0), 3);
        double thirdTier = Math.max(hours - 5, 0);

        BigDecimal charge = BigDecimal.valueOf(firstTier)
                .multiply(BigDecimal.valueOf(hourlyRate))
                .add(
                        BigDecimal.valueOf(secondTier)
                                .multiply(BigDecimal.valueOf(hourlyRate))
                                .multiply(BigDecimal.valueOf(1.5))
                )
                .add(
                        BigDecimal.valueOf(thirdTier)
                                .multiply(BigDecimal.valueOf(hourlyRate))
                                .multiply(BigDecimal.valueOf(2))
                );

        return charge.setScale(2, RoundingMode.HALF_UP);
    }
}
