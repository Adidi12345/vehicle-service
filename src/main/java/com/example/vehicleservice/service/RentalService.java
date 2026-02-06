package com.example.vehicleservice.service;

import com.example.vehicleservice.domain.model.Rental;
import com.example.vehicleservice.domain.model.Vehicle;
import com.example.vehicleservice.domain.pricing.DefaultPricingPolicy;
import com.example.vehicleservice.domain.pricing.PremiumPricingPolicy;
import com.example.vehicleservice.domain.pricing.PricingPolicy;
import com.example.vehicleservice.exception.ValidationException;
import com.example.vehicleservice.repository.ClientRepository;
import com.example.vehicleservice.repository.RentalRepository;
import com.example.vehicleservice.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final ClientRepository clientRepository;
    private final VehicleRepository vehicleRepository;

    public RentalService(RentalRepository rentalRepository,
                         ClientRepository clientRepository,
                         VehicleRepository vehicleRepository) {
        this.rentalRepository = rentalRepository;
        this.clientRepository = clientRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public Rental create(Long clientId, Long vehicleId, int days, String pricingName) {
        clientRepository.findOrThrow(clientId, "Client");
        Vehicle vehicle = vehicleRepository.findOrThrow(vehicleId, "Vehicle");

        if (!vehicle.isAvailable()) {
            throw new ValidationException("Vehicle is not available");
        }

        PricingPolicy policy = pickPolicy(pricingName);
        BigDecimal total = policy.calculate(vehicle.getDailyPrice(), days);

        Rental rental = new Rental.Builder()
                .clientId(clientId)
                .vehicleId(vehicleId)
                .days(days)
                .totalPrice(total)
                .status(Rental.Status.ACTIVE)
                .build();

        Rental saved = rentalRepository.save(rental);

        vehicle.setAvailable(false);
        vehicleRepository.update(vehicle);

        return saved;
    }

    public Rental get(Long id) {
        return rentalRepository.findOrThrow(id, "Rental");
    }

    public List<Rental> list() {
        return rentalRepository.findAll();
    }

    public List<Rental> listByClient(Long clientId) {
        clientRepository.findOrThrow(clientId, "Client");
        return rentalRepository.findByClientId(clientId);
    }

    public Rental updateDays(Long rentalId, int newDays, String pricingName) {
        Rental old = get(rentalId);

        if (old.getStatus() == Rental.Status.CLOSED) {
            throw new ValidationException("Rental already closed");
        }

        Vehicle vehicle = vehicleRepository.findOrThrow(old.getVehicleId(), "Vehicle");
        PricingPolicy policy = pickPolicy(pricingName);
        BigDecimal newTotal = policy.calculate(vehicle.getDailyPrice(), newDays);

        Rental updated = old.withDaysAndPrice(newDays, newTotal);
        return rentalRepository.update(updated);
    }

    public Rental close(Long rentalId) {
        Rental old = get(rentalId);

        if (old.getStatus() == Rental.Status.CLOSED) {
            return old;
        }

        Vehicle vehicle = vehicleRepository.findOrThrow(old.getVehicleId(), "Vehicle");
        vehicle.setAvailable(true);
        vehicleRepository.update(vehicle);

        Rental closed = old.close();
        return rentalRepository.update(closed);
    }

    private PricingPolicy pickPolicy(String name) {
        String n = (name == null) ? "DEFAULT" : name.trim().toUpperCase();
        return switch (n) {
            case "PREMIUM" -> new PremiumPricingPolicy();
            case "DEFAULT" -> new DefaultPricingPolicy();
            default -> throw new ValidationException("Unknown pricing: " + name);
        };
    }
}
