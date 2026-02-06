package com.example.vehicleservice.service;

import com.example.vehicleservice.domain.model.Vehicle;
import com.example.vehicleservice.factory.VehicleFactory;
import com.example.vehicleservice.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    private final DataPool<Vehicle> pool = new InMemoryDataPool<>();

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle create(String type, String model, BigDecimal dailyPrice) {
        Vehicle v = VehicleFactory.create(type, null, model, dailyPrice, true);
        Vehicle saved = vehicleRepository.save(v);
        refreshPool();
        return saved;
    }

    public Vehicle get(Long id) {
        return vehicleRepository.findOrThrow(id, "Vehicle");
    }

    public List<Vehicle> list() {
        return vehicleRepository.findAll();
    }

    public List<Vehicle> available() {
        return vehicleRepository.findAvailable();
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
        refreshPool();
    }

    public Vehicle setAvailability(Long id, boolean available) {
        Vehicle v = get(id);
        v.setAvailable(available);
        Vehicle updated = vehicleRepository.update(v);
        refreshPool();
        return updated;
    }

    public List<Vehicle> searchAvailableByModel(String contains) {
        refreshPool();
        String q = (contains == null) ? "" : contains.trim().toLowerCase();

        return pool.filter(v -> v.isAvailable() && v.getModel().toLowerCase().contains(q))
                .stream()
                .sorted(Comparator.comparing(Vehicle::getDailyPrice))
                .toList();
    }

    private void refreshPool() {
        pool.clear();
        vehicleRepository.findAll().forEach(pool::put);
    }
}
