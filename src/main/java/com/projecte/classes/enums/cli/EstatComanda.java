package com.projecte.classes.enums.cli;

import com.projecte.gui.tema.apis.ColorsUI;
import lombok.Getter;

import java.awt.*;

@Getter
public enum EstatComanda {
    PENDENT("Pendent", ColorsUI.PENDENT, ColorsUI.TEXT_FOSC),
    ENTREGADA("Entregada", ColorsUI.ENTREGADA, ColorsUI.TEXT_CLAR),
    CANCELADA("Cancel·lada", ColorsUI.CANCELADA, ColorsUI.TEXT_CLAR);

    private final String descripcio;
    private final Color colorFons;
    private final Color colorLletra;

    EstatComanda(String descripcio, Color colorFons, Color colorLletra) {
        this.descripcio = descripcio;
        this.colorFons = colorFons;
        this.colorLletra = colorLletra;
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
