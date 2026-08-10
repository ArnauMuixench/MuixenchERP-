package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;

public final class SpinnerUI {
    private SpinnerUI() {}

    public static JSpinner crear() {
        JSpinner spinner = new JSpinner();
        configurar(spinner);

        return spinner;
    }

    public static JSpinner crear(SpinnerModel model) {
        JSpinner spinner = crear();
        spinner.setModel(model);

        return spinner;
    }

    public static JSpinner crearNumeric(int valorInicial, int minim, int maxim, int pas) {
        return crear(new SpinnerNumberModel(valorInicial, minim, maxim, pas));
    }

    public static void configurar(JSpinner spinner) {
        spinner.setFont(FontsUI.NORMAL);

        JComponent editor = spinner.getEditor();

        if (editor instanceof JSpinner.DefaultEditor defaultEditor) {
            JTextField camp = defaultEditor.getTextField();

            camp.setFont(FontsUI.NORMAL);
            camp.setBackground(ColorsUI.FONS);
            camp.setForeground(ColorsUI.TEXT_FOSC);
            camp.setCaretColor(ColorsUI.PRIMARI);
        }
    }

    public static int obtenirValor(JSpinner spinner) {
        return (Integer) spinner.getValue();
    }

    public static void establirValor(JSpinner spinner, int valor) {
        spinner.setValue(valor);
    }

    public static void activar(JSpinner spinner) {
        spinner.setEnabled(true);
    }

    public static void desactivar(JSpinner spinner) {
        spinner.setEnabled(false);
    }
}
