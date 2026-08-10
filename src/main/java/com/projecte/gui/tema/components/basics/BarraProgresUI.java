package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;

public final class BarraProgresUI {
    private BarraProgresUI() {}

    public static JProgressBar crear(int minim, int maxim) {
        JProgressBar barra = new JProgressBar(minim, maxim);

        barra.setStringPainted(true);
        barra.setValue(minim);

        return barra;
    }

    public static void configurar(JProgressBar barra) {
        barra.setFont(FontsUI.NORMAL);
        barra.setForeground(ColorsUI.PRIMARI);
        barra.setBackground(ColorsUI.FONS);
    }

    public static void actualitzar(JProgressBar barra, int valor) {
        barra.setValue(valor);
    }

    public static void text(JProgressBar barra, String text) {
        barra.setString(text);
    }
}
