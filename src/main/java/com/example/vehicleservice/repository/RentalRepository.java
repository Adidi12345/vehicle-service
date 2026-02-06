package com.example.vehicleservice
.repository;

import com.example.vehicleservice
.domain.model.Rental;
import java.util.List;

public interface RentalRepository extends CrudRepository<Rental, Long> {
    List<Rental> findByClientId(Long clientId);
}
