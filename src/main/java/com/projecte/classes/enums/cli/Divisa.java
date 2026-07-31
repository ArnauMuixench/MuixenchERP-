package com.projecte.classes.enums.cli;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Divisa {
    EURO("Euro","€", BigDecimal.ONE),
    USD("Dòlar estatunidenc","$", new BigDecimal("1.17")),
    MXN("Pes mexicà","$MX", new BigDecimal("21.85"));

    private final String nomMoneda;
    private final String simbol;
    private final BigDecimal taxaCanviEuro;

    Divisa(String nomMoneda, String simbol, BigDecimal taxaEuro) {
        this.nomMoneda = nomMoneda;
        this.simbol = simbol;
        this.taxaCanviEuro = taxaEuro;
    }

    @Override
    public String toString() {
        return getNomMoneda();
    }
}
