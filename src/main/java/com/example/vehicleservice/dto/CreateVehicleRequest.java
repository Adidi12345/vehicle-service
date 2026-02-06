package com.example.vehicleservice.dto;

import java.math.BigDecimal;

public class CreateVehicleRequest {
    public String type;       // CAR/TRUCK
    public String model;
    public BigDecimal dailyPrice;
}
