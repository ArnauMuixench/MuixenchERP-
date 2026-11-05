package com.projecte.api;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeisPerPlataforma;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/public")
public class ControladorEnums {
    @GetMapping("/paisos")
    public ResponseEntity<List<Map<String, String>>> obtenirPaisos() {
        List<Map<String, String>> paisos = Arrays.stream(Pais.values()).map(p -> Map.of("codi", p.name(), "nom", p.getNomPais())).collect(Collectors.toList());
        return ResponseEntity.ok(paisos);
    }

    @GetMapping("/divises")
    public ResponseEntity<List<Map<String, String>>> obtenirDivises() {
        List<Map<String, String>> divises = Arrays.stream(Divisa.values()).map(d -> Map.of("codi", d.name(), "nom", d.name())).collect(Collectors.toList());
        return ResponseEntity.ok(divises);
    }

    @GetMapping("/serveis")
    public ResponseEntity<Map<String, List<String>>> obtenirServeisPerPlataforma() {
        Map<String, List<String>> mapaServeis = new HashMap<>();

        for (PlataformaContacte plataforma : PlataformaContacte.values()) {
            List<String> serveis = ServeisPerPlataforma.obtenirServeis(plataforma);
            mapaServeis.put(plataforma.name(), serveis);
        }

        return ResponseEntity.ok(mapaServeis);
    }
}
