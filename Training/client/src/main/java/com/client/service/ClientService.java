package com.client.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.client.dto.ClientDTO;
import com.client.entity.ClientEntity;
import com.client.repository.ClientRepository;

@Service
public class ClientService {
	
	@Autowired
	private ClientRepository clientRepository;

	public ClientDTO insertClientDetails(ClientDTO clientDTO) {
	    ClientEntity clientEntity = new ClientEntity();
	    
	    clientEntity.setClientFirstName(clientDTO.getClientFirstName());
	    clientEntity.setClientLastName(clientDTO.getClientLastName());
	    clientEntity.setCreation(LocalDateTime.now());
	    clientEntity.setUpdation(LocalDateTime.now());

	    ClientEntity savedEntity = clientRepository.save(clientEntity);

	    ClientDTO savedDTO = new ClientDTO();
	    savedDTO.setClientFirstName(savedEntity.getClientFirstName());
	    savedDTO.setClientLastName(savedEntity.getClientLastName());

	    return savedDTO;
	}

	public List<ClientDTO> getAllClientDetails() {
		// TODO Auto-generated method stub
		List<ClientEntity> clientEntities = clientRepository.findAll();
		
		return clientEntities.stream()
				.map(clientEntity -> {
					ClientDTO clientDTO = new ClientDTO();
					
					clientDTO.setClientFirstName(clientEntity.getClientFirstName());
					clientDTO.setClientLastName(clientEntity.getClientLastName());
					return clientDTO;
				})
				.collect(Collectors.toList());
	}

	public ClientDTO getClientDetailsById(Long clientId) {
		// TODO Auto-generated method stub
		ClientEntity entity = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client Details not found"));
		
		 ClientDTO clientDTO = new ClientDTO();
		 	clientDTO.setClientFirstName(entity.getClientFirstName());
		 	clientDTO.setClientLastName(entity.getClientLastName());
		return clientDTO;
	}

	public ClientDTO updateClientDetailsById(Long clientId, ClientDTO clientDTO) {
		// TODO Auto-generated method stub
		ClientEntity entity = clientRepository.findById(clientId)
				.orElseThrow(() -> new RuntimeException("Client details not found"));
		if(entity !=null) {
			if(clientDTO.getClientFirstName()!= null) {
				entity.setClientFirstName(clientDTO.getClientFirstName());
			}
			if(entity != null) {
				entity.setClientLastName(clientDTO.getClientLastName());
			}
		}
		
		ClientEntity updated = clientRepository.save(entity);
		
		ClientDTO updatedDTO = new ClientDTO();
		
        updatedDTO.setClientFirstName(updated.getClientFirstName());
        updatedDTO.setClientLastName(updated.getClientLastName());
        
		return updatedDTO;
	}

	public String deleteClientDetailsById(Long clientId) {
		// TODO Auto-generated method stub
		clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client Details not found"));
		clientRepository.deleteById(clientId);
		return "Client details deleted successfully";
	}
	
	

}
