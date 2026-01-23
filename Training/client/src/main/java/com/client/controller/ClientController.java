package com.client.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.client.dto.ClientDTO;
import com.client.service.ClientService;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/insertclients")
    public ClientDTO insertClientDetails(@RequestBody ClientDTO clientDTO) {
        return clientService.insertClientDetails(clientDTO);
    }

    @GetMapping("/getclients")
    public List<ClientDTO> getAllClientDetails() {
        return clientService.getAllClientDetails();
    }

    @GetMapping("/clients/{clientId}")
    public ClientDTO getClientDetailsById(@PathVariable Long clientId) {
        return clientService.getClientDetailsById(clientId);
    }

    @PutMapping("/clients/{clientId}")
    public ClientDTO updateClientDetailsById(@PathVariable Long clientId, @RequestBody ClientDTO clientDTO) {
        return clientService.updateClientDetailsById(clientId, clientDTO);
    }

    @DeleteMapping("/clients/{clientId}")
    public String deleteClientDetailsById(@PathVariable Long clientId) {
        return clientService.deleteClientDetailsById(clientId);
    }
}
