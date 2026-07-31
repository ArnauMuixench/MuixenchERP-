package com.projecte.classes.enums.cli;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Pais {
    ESPANYA("Espanya",new BigDecimal("0.21")),
    EUA("Estats Units",BigDecimal.ZERO),
    MEXIC("Mèxic",new BigDecimal("0.16"));

    private final String nomPais;
    private final BigDecimal iva;

    Pais(String nom, BigDecimal iva) {
        this.nomPais = nom;
        this.iva = iva;
    }

    @Override
    public String toString() {
        return getNomPais();
    }
}
