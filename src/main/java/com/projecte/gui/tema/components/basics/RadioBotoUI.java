package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;

public final class RadioBotoUI {
    private RadioBotoUI() {}

    public static JRadioButton crear() {
        JRadioButton radio = new JRadioButton();
        configurar(radio);

        return radio;
    }

    public static JRadioButton crear(String text) {
        JRadioButton radio = crear();
        radio.setText(text);

        return radio;
    }

    public static void configurar(JRadioButton radio) {
        radio.setFont(FontsUI.NORMAL);
        radio.setBackground(ColorsUI.FONS);
        radio.setForeground(ColorsUI.TEXT_FOSC);
        radio.setFocusPainted(false);
    }

    public static ButtonGroup crearGrup(JRadioButton... botons) {
        ButtonGroup grup = new ButtonGroup();

        for (JRadioButton boto : botons) {
            grup.add(boto);
        }

        return grup;
    }

    public static boolean seleccionat(JRadioButton radio) {
        return radio.isSelected();
    }

    public static void seleccionar(JRadioButton radio) {
        radio.setSelected(true);
    }

    public static void desSeleccionar(JRadioButton radio) {
        radio.setSelected(false);
    }

    public static void canviarEstat(JRadioButton radio, boolean seleccionat) {
        radio.setSelected(seleccionat);
    }
}
