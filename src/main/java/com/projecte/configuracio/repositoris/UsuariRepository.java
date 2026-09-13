package com.projecte.configuracio.repositoris;

import com.projecte.classes.Usuari;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuariRepository extends JpaRepository<Usuari, Integer> {
    Optional<Usuari> findByNomUsuari(String nomUsuari);
    Optional<Usuari> findByCorreuElectronic(String correuElectronic);
    Optional<Usuari> findByTokenValidacio(String tokenValidacio);
    Optional<Usuari> findByTokenRecuperacio(String tokenRecuperacio);
    Optional<Usuari> findByTokenCanviCorreu(String token);

    boolean existsByNomUsuari(String nomUsuari);
    boolean existsByCorreuElectronic(String correuElectronic);
}
