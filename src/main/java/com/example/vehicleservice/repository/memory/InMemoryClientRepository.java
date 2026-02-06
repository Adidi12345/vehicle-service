package com.example.vehicleservice.repository.memory;

import com.example.vehicleservice.domain.model.Client;
import com.example.vehicleservice.repository.ClientRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Primary
@Repository
public class InMemoryClientRepository implements ClientRepository {

    private final Map<Long, Client> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    @Override
    public Client save(Client entity) {
        long id = seq.getAndIncrement();
        Client saved = new Client(id, entity.getFullName(), entity.getPhone());
        data.put(id, saved);
        return saved;
    }

    @Override
    public Optional<Client> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Client update(Client entity) {
        if (entity.getId() == null || !data.containsKey(entity.getId())) {
            throw new IllegalArgumentException("Client not found: " + entity.getId());
        }
        data.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        data.remove(id);
    }
}
