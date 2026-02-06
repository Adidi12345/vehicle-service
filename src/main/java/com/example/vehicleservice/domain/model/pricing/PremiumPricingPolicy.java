package com.example.vehicleservice.domain.pricing;

import java.math.BigDecimal;

public class PremiumPricingPolicy implements PricingPolicy {
    @Override
    public BigDecimal calculate(BigDecimal dailyPrice, int days) {
        // +20% premium
        BigDecimal base = dailyPrice.multiply(BigDecimal.valueOf(days));
        return base.multiply(BigDecimal.valueOf(1.2));
    }
}
