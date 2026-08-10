package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.GridBagConstraintsUtil;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;

import javax.swing.*;
import java.awt.*;

public final class FormulariUI {
    private static final int MARGE = 5;

    private FormulariUI() {}

    public static JPanel crear() {
        return Panells.crearFormulari();
    }

    public static GridBagConstraints crearConstraints() {
        GridBagConstraints gbc = GridBagConstraintsUtil.crear(MARGE, MARGE, MARGE, MARGE);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        return gbc;
    }

    public static void afegirFila(JPanel panell, GridBagConstraints gbc, int fila, String etiqueta, JComponent component) {
        JLabel label = TemaUI.crearEtiqueta(etiqueta);

        GridBagConstraints gbcLabel = (GridBagConstraints) gbc.clone();
        gbcLabel.gridx = 0;
        gbcLabel.gridy = fila;
        gbcLabel.weightx = 0;
        gbcLabel.fill = GridBagConstraints.NONE;
        gbcLabel.anchor = GridBagConstraints.EAST;

        GridBagConstraints gbcComponent = (GridBagConstraints) gbc.clone();
        gbcComponent.gridx = 1;
        gbcComponent.gridy = fila;
        gbcComponent.weightx = 0;
        gbcComponent.fill = GridBagConstraints.NONE;
        gbcComponent.anchor = GridBagConstraints.WEST;

        panell.add(label, gbcLabel);
        panell.add(component, gbcComponent);
    }

    public static void afegirComponents(JPanel fila, String etiqueta, JComponent component) {
        fila.add(TemaUI.crearEtiqueta(etiqueta));
        fila.add(component);
    }
}
