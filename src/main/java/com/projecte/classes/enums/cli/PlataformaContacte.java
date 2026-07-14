package com.projecte.classes.enums.cli;

import java.math.BigDecimal;

public enum PlataformaContacte {
    WALLAPOP(false, BigDecimal.ZERO),
    FIVERR(false, BigDecimal.ZERO),
    UPWORK(true, new BigDecimal("0.10"));

    private final boolean treballPerHores;
    private final BigDecimal comissio;

    PlataformaContacte(boolean treballPerHores, BigDecimal comissio) {
        this.treballPerHores = treballPerHores;
        this.comissio = comissio;
    }

    public boolean treballPerHores() {
        return treballPerHores;
    }

    public BigDecimal getComissio() {
        return comissio;
    }

    @Override
    public String toString() {
        return switch (this) {
            case WALLAPOP -> "Wallapop";
            case FIVERR -> "Fiverr";
            case UPWORK -> "UpWork";
        };
    }
}
