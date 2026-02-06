package com.example.vehicleservice.factory;

import com.example.vehicleservice.domain.model.Car;
import com.example.vehicleservice.domain.model.Truck;
import com.example.vehicleservice.domain.model.Vehicle;
import com.example.vehicleservice.exception.ValidationException;

import java.math.BigDecimal;

public class VehicleFactory {
    public static Vehicle create(String type, Long id, String model, BigDecimal dailyPrice, boolean available) {
        if (type == null) throw new ValidationException("type is required");

        String t = type.trim().toUpperCase();
        return switch (t) {
            case "CAR" -> new Car(id, model, dailyPrice, available);
            case "TRUCK" -> new Truck(id, model, dailyPrice, available);
            default -> throw new ValidationException("Unknown vehicle type: " + type);
        };
    }
}
