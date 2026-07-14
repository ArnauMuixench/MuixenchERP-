package com.projecte.classes.enums.cli;

import java.math.BigDecimal;

public enum Divisa {
    EURO("€", new BigDecimal("1.00")),
    USD("$", new BigDecimal("1.14")),
    MXN("$MX", new BigDecimal("20.04"));

    private final String simbol;
    private final BigDecimal taxaEuro;

    Divisa(String simbol, BigDecimal taxaEuro) {
        this.simbol = simbol;
        this.taxaEuro = taxaEuro;
    }

    public BigDecimal getTaxaEuro() {
        return taxaEuro;
    }

    public String simbol() {
        return simbol;
    }

    @Override
    public String toString() {
        return switch (this) {
            case EURO -> "Euro";
            case USD -> "Dòlar estatunidenc";
            case MXN -> "Pes mexicà";
        };
    }
}
