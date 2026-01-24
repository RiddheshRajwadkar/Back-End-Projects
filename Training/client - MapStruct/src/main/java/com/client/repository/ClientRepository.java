package com.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.client.entity.ClientEntity;

import java.util.List;
import java.util.Map;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, Long>{

    //Query for List
    @Query("SELECT a FROM ClientEntity a")
    List<ClientEntity> getAllDetails();


}
