package com.projecte.classes.enums.cli;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum PlataformaContacte {
    WALLAPOP("Wallapop", false, BigDecimal.ZERO),
    FIVERR("Fiverr", false, BigDecimal.ZERO),
    UPWORK("Upwork", true, new BigDecimal("0.10"));

    private final String nomPlataforma;
    private final boolean treballPerHores;
    private final BigDecimal comissio;

    PlataformaContacte(String nomPlataforma, boolean treballPerHores, BigDecimal comissio) {
        this.nomPlataforma = nomPlataforma;
        this.treballPerHores = treballPerHores;
        this.comissio = comissio;
    }

    public boolean cobraPerHores() {
        return treballPerHores;
    }

    @Override
    public String toString() {
        return getNomPlataforma();
    }
}
