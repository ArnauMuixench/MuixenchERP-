package com.projecte.gui.tema.apis;

import com.projecte.gui.tema.components.basics.EtiquetaUI;

import javax.swing.*;
import java.awt.*;

public class GridBagConstraintsUtil {
    private GridBagConstraintsUtil() {}

    public static GridBagConstraints crear(int dalt, int esquerra, int baix, int dreta) {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(dalt, esquerra, baix, dreta);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        return gbc;
    }

    public static GridBagConstraints crearWest(int dalt, int esquerra, int baix, int dreta) {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(dalt, esquerra, baix, dreta);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        return gbc;
    }

    public static GridBagConstraints crearWest() {
        return crearWest(6, 6, 6, 6);
    }

    public static GridBagConstraints crear(Insets insets) {
        GridBagConstraints gbc = crear();
        gbc.insets = insets;
        return gbc;
    }

    public static GridBagConstraints crear() {
        return crear(6, 6, 6, 6);
    }

    public static GridBagConstraints posicio(GridBagConstraints gbc, int x, int y, int amplada) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = amplada;

        return gbc;
    }

    public static GridBagConstraints posicio(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;

        return gbc;
    }

    public static GridBagConstraints posicio(GridBagConstraints gbc, int y) {
        return posicio(gbc, 0, y, 2);
    }
}
