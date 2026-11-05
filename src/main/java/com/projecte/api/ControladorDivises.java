package com.projecte.api;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.configuracio.servei.ServeiCanviTaxa;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/divises")
public class ControladorDivises {
    private final ServeiCanviTaxa serveiCanviTaxa;

    public ControladorDivises(ServeiCanviTaxa serveiCanviTaxa) {
        this.serveiCanviTaxa = serveiCanviTaxa;
    }

    @GetMapping("/taxes")
    public ResponseEntity<Map<String, Object>> obtenirTaxesActuals() {
        Map<String, Object> resposta = new HashMap<>();
        Map<String, BigDecimal> taxes = new HashMap<>();

        for (Divisa divisa : Divisa.values()) {
            BigDecimal taxa = serveiCanviTaxa.obtenirTaxa(divisa);
            taxes.put(divisa.name(), taxa);
        }

        resposta.put("divisa_base", "EUR");
        resposta.put("taxes", taxes);
        resposta.put("missatge", "Taxes obtingudes correctament");

        return ResponseEntity.ok(resposta);
    }
}
