package com.client.controller;

import java.util.List;

import com.client.service.ClientService;
import com.client.Helper.ClientHelper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.client.dto.ClientDTO;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/insertclients")
    public ResponseEntity<?> insertClientDetails(@Valid @RequestBody ClientDTO clientDTO) {
        try {
            ClientDTO saved = clientService.insertClientDetails(clientDTO);
            return ResponseEntity.ok(saved);
        }catch (IllegalArgumentException exception){
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }

    @GetMapping("/getclients")
    public List<ClientDTO> getAllClientDetails() {
        return clientService.getAllClientDetails();
    }

    @GetMapping("/getclients/{clientId}")
    public ClientDTO getClientDetailsById(@PathVariable Long clientId) {
        return clientService.getClientDetailsById(clientId);
    }

    @PutMapping("/updateclients/{clientId}")
    public ResponseEntity<?> updateClientDetailsById(@PathVariable Long clientId, @RequestBody ClientDTO clientDTO) {
        try{
            ClientDTO updated = clientService.updateClientDetailsById(clientId, clientDTO);
            return ResponseEntity.ok(updated);
        }catch (IllegalArgumentException exception){
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }

    @DeleteMapping("/deleteclients/{clientId}")
    public String deleteClientDetailsById(@PathVariable Long clientId) {
        return clientService.deleteClientDetailsById(clientId);
    }
}
