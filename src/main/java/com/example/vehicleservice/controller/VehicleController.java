package com.example.vehicleservice.controller;

import com.example.vehicleservice.domain.model.Vehicle;
import com.example.vehicleservice.dto.CreateVehicleRequest;
import com.example.vehicleservice.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public Vehicle create(@RequestBody CreateVehicleRequest req) {
        return service.create(req.type, req.model, req.dailyPrice);
    }

    @GetMapping("/{id}")
    public Vehicle get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Vehicle> list() {
        return service.list();
    }

    @GetMapping("/available")
    public List<Vehicle> available() {
        return service.available();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
