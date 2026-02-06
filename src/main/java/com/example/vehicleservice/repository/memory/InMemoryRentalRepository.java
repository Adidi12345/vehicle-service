package com.example.vehicleservice.repository.memory;

import com.example.vehicleservice.domain.model.Rental;
import com.example.vehicleservice.repository.RentalRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Primary
@Repository
public class InMemoryRentalRepository implements RentalRepository {

    private final Map<Long, Rental> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    @Override
    public Rental save(Rental entity) {
        long id = seq.getAndIncrement();
        Rental saved = copyWithId(entity, id);
        data.put(id, saved);
        return saved;
    }

    @Override
    public Optional<Rental> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Rental> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Rental update(Rental entity) {
        Long id = entity.getId();
        if (id == null || !data.containsKey(id)) {
            throw new IllegalArgumentException("Rental not found: " + id);
        }
        data.put(id, entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        data.remove(id);
    }

    @Override
    public List<Rental> findByClientId(Long clientId) {
        List<Rental> res = new ArrayList<>();
        for (Rental r : data.values()) {
            if (Objects.equals(r.getClientId(), clientId)) res.add(r);
        }
        return res;
    }

    private static Rental copyWithId(Rental src, long id) {
        return new Rental.Builder()
                .id(id)
                .clientId(src.getClientId())
                .vehicleId(src.getVehicleId())
                .days(src.getDays())
                .totalPrice(src.getTotalPrice())
                .status(src.getStatus())
                .build();
    }
}
