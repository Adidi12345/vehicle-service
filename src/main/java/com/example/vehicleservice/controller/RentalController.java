package com.example.vehicleservice
.controller;


import com.example.vehicleservice.domain.model.Rental;
import com.example.vehicleservice.dto.CreateRentalRequest;
import com.example.vehicleservice.dto.UpdateRentalDaysRequest;
import com.example.vehicleservice.service.RentalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    @PostMapping
    public Rental create(@RequestBody CreateRentalRequest req) {
        return service.create(req.clientId, req.vehicleId, req.days, req.pricing);
    }

    @GetMapping("/{id}")
    public Rental get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Rental> list() {
        return service.list();
    }

    @GetMapping("/by-client/{clientId}")
    public List<Rental> byClient(@PathVariable Long clientId) {
        return service.listByClient(clientId);
    }

    @PutMapping("/{id}/days")
    public Rental updateDays(@PathVariable Long id,
                             @RequestBody UpdateRentalDaysRequest req,
                             @RequestParam(defaultValue = "DEFAULT") String pricing) {
        return service.updateDays(id, req.days, pricing);
    }

    @PostMapping("/{id}/close")
    public Rental close(@PathVariable Long id) {
        return service.close(id);
    }
}
