package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;

public final class EtiquetaUI {
    private EtiquetaUI() {}

    public static JLabel crearTitol(String text) {
        JLabel titol = crear(text);
        titol.setFont(FontsUI.TITOL);

        return titol;
    }

    public static JLabel crear(String text) {
        JLabel etiqueta = new JLabel(text);
        configurar(etiqueta);

        return etiqueta;
    }

    public static void configurar(JLabel etiqueta) {
        etiqueta.setFont(FontsUI.NORMAL);
        etiqueta.setForeground(ColorsUI.TEXT_FOSC);
    }
}
