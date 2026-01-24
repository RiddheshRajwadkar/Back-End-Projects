package com.client.service;

import com.client.dto.ClientDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface ClientService {

    public ClientDTO insertClientDetails(@Valid ClientDTO clientDTO);
    public List<ClientDTO> getAllClientDetails();
    public ClientDTO getClientDetailsById(Long clientId);
    public ClientDTO updateClientDetailsById(Long clientId, ClientDTO clientDTO);
    public String deleteClientDetailsById(Long clientId);
}
