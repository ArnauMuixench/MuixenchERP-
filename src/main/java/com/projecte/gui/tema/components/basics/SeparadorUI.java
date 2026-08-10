package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;

public final class SeparadorUI {
    private SeparadorUI() {}

    public static JSeparator horitzontal() {
        return crear(SwingConstants.HORIZONTAL);
    }

    public static JSeparator vertical() {
        return crear(SwingConstants.VERTICAL);
    }

    public static JSeparator crear(int orientacio) {
        JSeparator separador = new JSeparator(orientacio);
        configurar(separador);

        return separador;
    }

    public static void configurar(JSeparator separador) {
        separador.setForeground(ColorsUI.TEXT_FOSC);
        separador.setBackground(ColorsUI.FONS);
    }
}
