package com.projecte.gui.tema.apis;

import java.awt.*;

public class GridBagConstraintsUtil {
    private GridBagConstraintsUtil() {}

    public static GridBagConstraints crear() {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        return gbc;
    }

    public static GridBagConstraints crear(Insets insets) {
        GridBagConstraints gbc = crear();
        gbc.insets = insets;
        return gbc;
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
