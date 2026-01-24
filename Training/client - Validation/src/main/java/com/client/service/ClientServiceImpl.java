package com.client.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.client.Helper.ClientHelper;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.client.dto.ClientDTO;
import com.client.entity.ClientEntity;
import com.client.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;

    private final ModelMapper modelMapper;

    public ClientServiceImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    //============================Single Method Call==============================================================
//    public ClientDTO insertClientDetails(@Valid ClientDTO clientDTO) {
//
//        List<String> errors = ClientHelper.validate(clientDTO/*, false*/);
//        if (!errors.isEmpty()) {
//            throw new IllegalArgumentException(String.valueOf(errors));
//        } else {
//
//
//            ClientEntity clientEntity = modelMapper.map(clientDTO, ClientEntity.class);
//
//            ClientEntity savedEntity = clientRepository.save(clientEntity);
//            return modelMapper.map(savedEntity, ClientDTO.class);
//        }
//    }

//================================Multiple methods for validating fields================================================

    public ClientDTO insertClientDetails(@Valid ClientDTO clientDTO) {

        ClientHelper.validateClientFirstName(clientDTO);
        ClientHelper.validateClientLastName(clientDTO);
        ClientHelper.validateClientEmail(clientDTO);
        ClientHelper.validateClientPhone(clientDTO);

            ClientEntity clientEntity = modelMapper.map(clientDTO, ClientEntity.class);

            ClientEntity savedEntity = clientRepository.save(clientEntity);
            return modelMapper.map(savedEntity, ClientDTO.class);
        }

    public List<ClientDTO> getAllClientDetails() {
        // TODO Auto-generated method stub
        List<ClientEntity> clientEntities = clientRepository.findAll();

        return clientEntities.stream()
                .map(clientEntity -> modelMapper.map(clientEntity, ClientDTO.class)
                )
                .collect(Collectors.toList());
    }

    public ClientDTO getClientDetailsById(Long clientId) {
        // TODO Auto-generated method stub
        ClientEntity entity = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client Details not found"));

        return modelMapper.map(entity, ClientDTO.class);
    }

    //=============================================Single Update method call================================================================================
//    public ClientDTO updateClientDetailsById(Long clientId, ClientDTO clientDTO) {
//        // TODO Auto-generated method stub
//
//        List<String> errors = ClientHelper.validate(clientDTO);
//        if (!errors.isEmpty()) {
//            throw new IllegalArgumentException(String.valueOf(errors));
//        } else {
//
//            ClientEntity existingEntity = clientRepository.findById(clientId)
//                    .orElseThrow(() -> new RuntimeException("Client details not found"));
//
//            modelMapper.map(clientDTO, existingEntity);
//
//            existingEntity.setUpdation(LocalDateTime.now());
//
//            ClientEntity updatedEntity = clientRepository.save(existingEntity);
//
//            return modelMapper.map(updatedEntity, ClientDTO.class);
//        }

//================================Multiple Update method call===============================================================================
    public ClientDTO updateClientDetailsById(Long clientId, ClientDTO clientDTO) {
        // TODO Auto-generated method stub

        ClientHelper.validateClientFirstName(clientDTO);
        ClientHelper.validateClientLastName(clientDTO);
        ClientHelper.validateClientEmail(clientDTO);
        ClientHelper.validateClientPhone(clientDTO);

        ClientEntity existingEntity = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client details not found"));

        modelMapper.map(clientDTO, existingEntity);

        existingEntity.setUpdation(LocalDateTime.now());

        ClientEntity updatedEntity = clientRepository.save(existingEntity);

        return modelMapper.map(updatedEntity, ClientDTO.class);
    }

        public String deleteClientDetailsById (Long clientId){
            // TODO Auto-generated method stub
            clientRepository.findById(clientId)
                    .orElseThrow(() -> new RuntimeException("Client Details not found"));
            clientRepository.deleteById(clientId);
            return "Client details deleted successfully";
        }
}

