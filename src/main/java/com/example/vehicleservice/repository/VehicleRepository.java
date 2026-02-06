package com.example.vehicleservice
.repository;

import com.example.vehicleservice
.domain.model.Vehicle;
import java.util.List;

public interface VehicleRepository extends CrudRepository<Vehicle, Long> {
    List<Vehicle> findAvailable();
}
