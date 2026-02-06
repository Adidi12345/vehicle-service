package com.example.vehicleservice.repository;

import com.example.vehicleservice.exception.NotFoundException;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    T update(T entity);
    void deleteById(ID id);

    default T findOrThrow(ID id, String entityName) {
        return findById(id).orElseThrow(() -> new NotFoundException(entityName + " not found: " + id));
    }
}
