package com.projecte.classes.enums.cli;

import java.math.BigDecimal;

public enum Pais {
    ESPANYA(new BigDecimal("0.21")),
    EUA(BigDecimal.ZERO),
    MEXIC(new BigDecimal("0.16"));

    private final BigDecimal iva;

    Pais(BigDecimal iva) {
        this.iva = iva;
    }

    public BigDecimal getIva() {
        return iva;
    }

    @Override
    public String toString() {
        return switch (this) {
            case ESPANYA -> "Espanya";
            case EUA -> "Estats Units";
            case MEXIC -> "Mèxic";
        };
    }
}
