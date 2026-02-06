package com.example.vehicleservice.domain.pricing;

import java.math.BigDecimal;

public class DefaultPricingPolicy implements PricingPolicy {
    @Override
    public BigDecimal calculate(BigDecimal dailyPrice, int days) {
        return dailyPrice.multiply(BigDecimal.valueOf(days));
    }
}
