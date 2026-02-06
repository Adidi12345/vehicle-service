package com.example.vehicleservice.repository.memory;

import com.example.vehicleservice.domain.model.Vehicle;
import com.example.vehicleservice.repository.VehicleRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Primary
@Repository
public class InMemoryVehicleRepository implements VehicleRepository {

    private final Map<Long, Vehicle> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    @Override
    public Vehicle save(Vehicle entity) {
        long id = seq.getAndIncrement();
        entity.setId(id);
        data.put(id, entity);
        return entity;
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Vehicle update(Vehicle entity) {
        if (entity.getId() == null || !data.containsKey(entity.getId())) {
            throw new IllegalArgumentException("Vehicle not found: " + entity.getId());
        }
        data.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        data.remove(id);
    }

    @Override
    public List<Vehicle> findAvailable() {
        List<Vehicle> res = new ArrayList<>();
        for (Vehicle v : data.values()) {
            if (v.isAvailable()) res.add(v);
        }
        return res;
    }
}
