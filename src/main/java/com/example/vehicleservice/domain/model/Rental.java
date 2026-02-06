package com.example.vehicleservice.domain.model;

import com.example.vehicleservice.exception.ValidationException;

import java.math.BigDecimal;
import java.util.Objects;

public class Rental {
    public enum Status { ACTIVE, CLOSED }

    private Long id;
    private Long clientId;
    private Long vehicleId;
    private int days;
    private BigDecimal totalPrice;
    private Status status;

    private Rental(Builder b) {
        this.id = b.id;
        this.clientId = b.clientId;
        this.vehicleId = b.vehicleId;
        this.days = b.days;
        this.totalPrice = b.totalPrice;
        this.status = b.status;
        validate();
    }

    private void validate() {
        if (id != null && id <= 0) throw new ValidationException("id is invalid");
        if (clientId == null || clientId <= 0) throw new ValidationException("clientId is invalid");
        if (vehicleId == null || vehicleId <= 0) throw new ValidationException("vehicleId is invalid");
        if (days <= 0) throw new ValidationException("days must be > 0");
        if (totalPrice == null || totalPrice.signum() < 0) throw new ValidationException("totalPrice is invalid");
        if (status == null) throw new ValidationException("status is required");
    }

    public Long getId() { return id; }
    public Long getClientId() { return clientId; }
    public Long getVehicleId() { return vehicleId; }
    public int getDays() { return days; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public Status getStatus() { return status; }

    public Rental withDaysAndPrice(int days, BigDecimal totalPrice) {
        return new Builder()
                .id(this.id)
                .clientId(this.clientId)
                .vehicleId(this.vehicleId)
                .days(days)
                .totalPrice(totalPrice)
                .status(this.status)
                .build();
    }

    public Rental close() {
        return new Builder()
                .id(this.id)
                .clientId(this.clientId)
                .vehicleId(this.vehicleId)
                .days(this.days)
                .totalPrice(this.totalPrice)
                .status(Status.CLOSED)
                .build();
    }

    @Override
    public String toString() {
        return "Rental{id=" + id + ", clientId=" + clientId + ", vehicleId=" + vehicleId +
                ", days=" + days + ", totalPrice=" + totalPrice + ", status=" + status + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Rental rental)) return false;
        return Objects.equals(id, rental.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    public static class Builder {
        private Long id;
        private Long clientId;
        private Long vehicleId;
        private int days;
        private BigDecimal totalPrice;
        private Status status;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder clientId(Long clientId) { this.clientId = clientId; return this; }
        public Builder vehicleId(Long vehicleId) { this.vehicleId = vehicleId; return this; }
        public Builder days(int days) { this.days = days; return this; }
        public Builder totalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; return this; }
        public Builder status(Status status) { this.status = status; return this; }

        public Rental build() { return new Rental(this); }
    }
}
