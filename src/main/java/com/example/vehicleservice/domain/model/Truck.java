package com.example.vehicleservice.domain.model;

import java.math.BigDecimal;

public class Truck extends Vehicle {
    public Truck(Long id, String model, BigDecimal dailyPrice, boolean available) {
        super(id, model, dailyPrice, available);
    }

    @Override
    public String getType() {
        return "TRUCK";
    }
}
