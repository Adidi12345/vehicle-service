package com.example.vehicleservice.domain.model;

import com.example.vehicleservice.exception.ValidationException;
import com.example.vehicleservice.util.Validators;

import java.util.Objects;

public class Client {
    private Long id;
    private String fullName;
    private String phone;

    public Client(Long id, String fullName, String phone) {
        setId(id);
        setFullName(fullName);
        setPhone(phone);
    }

    public Long getId() { return id; }
    public void setId(Long id) {
        if (id != null && id <= 0) throw new ValidationException("Client id must be positive");
        this.id = id;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (Validators.isBlank(fullName)) throw new ValidationException("fullName is required");
        this.fullName = fullName.trim();
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        if (Validators.isBlank(phone)) throw new ValidationException("phone is required");
        this.phone = phone.trim();
    }

    @Override
    public String toString() {
        return "Client{id=" + id + ", fullName='" + fullName + "', phone='" + phone + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client client)) return false;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
