package com.example.vehicleservice.domain.model;

import com.example.vehicleservice.exception.ValidationException;
import com.example.vehicleservice.util.Validators;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Vehicle {
    private Long id;
    private String model;
    private BigDecimal dailyPrice;
    private boolean available;

    protected Vehicle(Long id, String model, BigDecimal dailyPrice, boolean available) {
        setId(id);
        setModel(model);
        setDailyPrice(dailyPrice);
        this.available = available;
    }

    public abstract String getType();

    public Long getId() { return id; }
    public void setId(Long id) {
        if (id != null && id <= 0) throw new ValidationException("Vehicle id must be positive");
        this.id = id;
    }

    public String getModel() { return model; }
    public void setModel(String model) {
        if (Validators.isBlank(model)) throw new ValidationException("model is required");
        this.model = model.trim();
    }

    public BigDecimal getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(BigDecimal dailyPrice) {
        if (dailyPrice == null || dailyPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("dailyPrice must be > 0");
        }
        this.dailyPrice = dailyPrice;
    }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return getType() + "{id=" + id + ", model='" + model + "', dailyPrice=" + dailyPrice + ", available=" + available + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle vehicle)) return false;
        return Objects.equals(id, vehicle.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
