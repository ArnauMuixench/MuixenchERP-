package com.projecte.configuracio.repositoris;

import com.projecte.classes.Client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
    //Consultes específiques dels clients
    Optional<Client> findByNomClient(String nomClient);
}
