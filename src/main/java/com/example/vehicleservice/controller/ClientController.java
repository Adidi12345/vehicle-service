package com.example.vehicleservice.controller;

import com.example.vehicleservice.domain.model.Client;
import com.example.vehicleservice.dto.CreateClientRequest;
import com.example.vehicleservice.dto.UpdateClientRequest;
import com.example.vehicleservice.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping
    public Client create(@RequestBody CreateClientRequest req) {
        return service.create(req.fullName, req.phone);
    }

    @GetMapping("/{id}")
    public Client get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Client> list() {
        return service.list();
    }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody UpdateClientRequest req) {
        return service.update(id, req.fullName, req.phone);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
