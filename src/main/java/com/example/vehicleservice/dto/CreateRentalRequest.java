package com.example.vehicleservice.dto;

public class CreateRentalRequest {
    public Long clientId;
    public Long vehicleId;
    public int days;
    public String pricing; // "DEFAULT" or "PREMIUM"
}
