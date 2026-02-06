package com.example.vehicleservice.service;

import com.example.vehicleservice.domain.model.Client;
import com.example.vehicleservice.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client create(String fullName, String phone) {
        return clientRepository.save(new Client(null, fullName, phone));
    }

    public Client get(Long id) {
        return clientRepository.findOrThrow(id, "Client");
    }

    public List<Client> list() {
        return clientRepository.findAll();
    }

    public Client update(Long id, String fullName, String phone) {
        Client old = get(id);
        Client updated = new Client(old.getId(), fullName, phone);
        return clientRepository.update(updated);
    }

    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}
