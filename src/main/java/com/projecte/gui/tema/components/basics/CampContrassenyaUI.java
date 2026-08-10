package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public final class CampContrassenyaUI {
    private static final int MIDA_PLACEHOLDER = 10;

    private CampContrassenyaUI() {}

    public static JPasswordField crear() {
        JPasswordField camp = new JPasswordField();
        configurar(camp);

        return camp;
    }

    public static JPasswordField crear(int columnes) {
        JPasswordField camp = crear();
        camp.setColumns(columnes);

        return camp;
    }

    public static void configurar(JPasswordField camp) {
        camp.setFont(FontsUI.NORMAL);
        camp.setBorder(new EmptyBorder(6, 10, 6, 10));
        camp.setBackground(ColorsUI.FONS);
        camp.setForeground(ColorsUI.TEXT_FOSC);
        camp.setCaretColor(ColorsUI.PRIMARI);
    }

    public static JPasswordField crearContrassenya() {
        return crear(MIDA_PLACEHOLDER);
    }

    public static String obtenirText(JPasswordField camp) {
        return new String(camp.getPassword());
    }

    public static void netejar(JPasswordField camp) {
        camp.setText("");
    }

    public static void mostrarContrassenya(JPasswordField camp, boolean mostrar) {
        camp.setEchoChar(mostrar ? (char) 0 : '\u2022');
    }
}
