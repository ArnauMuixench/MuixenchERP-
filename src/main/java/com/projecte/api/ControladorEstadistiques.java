package com.projecte.api;

import com.projecte.configuracio.servei.ServeiEstadistiques;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadistiques")
public class ControladorEstadistiques {
    private final ServeiEstadistiques serveiEstadistiques;

    public ControladorEstadistiques(ServeiEstadistiques serveiEstadistiques) {
        this.serveiEstadistiques = serveiEstadistiques;
    }

    @GetMapping("/resum")
    public ResponseEntity<EstadistiquesDTO> obtenirResum() {
        return ResponseEntity.ok(serveiEstadistiques.obtenirResum());
    }
}
