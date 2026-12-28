
package com.parkease.config;

import com.parkease.strategy.ParkingChargeStrategy;
import com.parkease.strategy.VariantAStrategy;
import com.parkease.strategy.VariantBStrategy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class PricingStrategyConfig {

    @Bean
    public ParkingChargeStrategy parkingChargeStrategy(
            Environment environment) {

        String selectedVariant = environment.getProperty(
                "parking.pricing.variant", "B"
        );

        if ("A".equalsIgnoreCase(selectedVariant)) {
            return new VariantAStrategy();
        }

        if ("B".equalsIgnoreCase(selectedVariant)) {
            return new VariantBStrategy();
        }

        throw new IllegalArgumentException(
                "Invalid parking pricing variant: " + selectedVariant
        );
    }
}
