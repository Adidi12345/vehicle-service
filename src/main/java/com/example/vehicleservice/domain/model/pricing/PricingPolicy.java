package com.example.vehicleservice.domain.pricing;

import java.math.BigDecimal;

public interface PricingPolicy {
    BigDecimal calculate(BigDecimal dailyPrice, int days);
}
