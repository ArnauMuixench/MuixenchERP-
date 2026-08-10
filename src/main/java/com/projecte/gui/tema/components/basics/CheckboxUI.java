package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;

public final class CheckboxUI {
    private CheckboxUI() {}

    public static JCheckBox crear() {
        JCheckBox check = new JCheckBox();
        configurar(check);

        return check;
    }

    public static JCheckBox crear(String text) {
        JCheckBox check = crear();
        check.setText(text);

        return check;
    }

    public static void configurar(JCheckBox check) {
        check.setFont(FontsUI.NORMAL);
        check.setBackground(ColorsUI.FONS);
        check.setForeground(ColorsUI.TEXT_FOSC);
        check.setFocusPainted(false);
    }

    public static boolean seleccionat(JCheckBox check) {
        return check.isSelected();
    }

    public static void desseleccionar(JCheckBox check) {
        check.setSelected(false);
    }

    public static void canviarEstat(JCheckBox check, boolean seleccionat) {
        check.setSelected(seleccionat);
    }
}
