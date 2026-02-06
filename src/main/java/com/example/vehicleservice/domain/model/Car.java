package com.example.vehicleservice.domain.model;

import java.math.BigDecimal;

public class Car extends Vehicle {
    public Car(Long id, String model, BigDecimal dailyPrice, boolean available) {
        super(id, model, dailyPrice, available);
    }

    @Override
    public String getType() {
        return "CAR";
    }
}
