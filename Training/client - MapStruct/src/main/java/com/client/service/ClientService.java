package com.client.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.client.dto.ClientDTO;
import com.client.entity.ClientEntity;
import com.client.repository.ClientRepository;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    private final ModelMapper modelMapper;

    public ClientService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public ClientDTO insertClientDetails(ClientDTO clientDTO) {
        ClientEntity clientEntity = modelMapper.map(clientDTO, ClientEntity.class);

        ClientEntity savedEntity = clientRepository.save(clientEntity);

        return modelMapper.map(savedEntity, ClientDTO.class);

    }

    public List<ClientDTO> getAllClientDetails() {
        // TODO Auto-generated method stub

        return clientRepository.getAllDetails().stream()
                .map(s -> modelMapper.map(s, ClientDTO.class))
                .collect(Collectors.toList());
    }

    public ClientDTO getClientDetailsById(Long clientId) {
        // TODO Auto-generated method stub
        ClientEntity entity = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client Details not found"));

        return modelMapper.map(entity, ClientDTO.class);
    }

    public ClientDTO updateClientDetailsById(Long clientId, ClientDTO clientDTO) {
        // TODO Auto-generated method stub
        ClientEntity existingEntity = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client details not found"));

        modelMapper.map(clientDTO, existingEntity);

        existingEntity.setUpdation(LocalDateTime.now());

        ClientEntity updatedEntity = clientRepository.save(existingEntity);

        return modelMapper.map(updatedEntity, ClientDTO.class);
    }

    public String deleteClientDetailsById(Long clientId) {
        // TODO Auto-generated method stub
        clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client Details not found"));
        clientRepository.deleteById(clientId);
        return "Client details deleted successfully";
    }


}
