package com.projecte.classes.enums.cli;

import lombok.Getter;

@Getter
public enum EstatComanda {
    PENDENT("Pendent"),
    ENTREGADA("Entregada"),
    CANCELADA("Cancel·lada");

    private final String descripcio;

    EstatComanda(String descripcio) {
        this.descripcio = descripcio;
    }

    public boolean estaFinalitzada() {
        return this == ENTREGADA || this == CANCELADA;
    }

    public boolean esEditable() {
        return this == PENDENT;
    }

    @Override
    public String toString() {
        return getDescripcio();
    }
}
