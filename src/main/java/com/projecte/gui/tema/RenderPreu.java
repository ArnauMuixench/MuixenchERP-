package com.projecte.gui.tema;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class RenderPreu extends DefaultTableCellRenderer {
    private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.00");

    @Override
    public Component getTableCellRendererComponent(
            JTable taula,
            Object valor,
            boolean seleccionat,
            boolean focus,
            int fila,
            int columna
            ) {
        super.getTableCellRendererComponent(taula, valor, seleccionat, focus, fila, columna);

        setHorizontalAlignment(SwingConstants.RIGHT);

        if (valor instanceof BigDecimal preu) {
            String simbol;

            switch (columna) {
                case 5 -> simbol = "€";
                case 6 -> simbol = "US$";
                case 7 -> simbol = "MX$";
                default -> simbol = "";
            }

            setText(FORMAT.format(preu) + " " + simbol);
        }

        if (!seleccionat) {
            setForeground(ColorsUI.TEXT_FOSC);
            setBackground(Color.WHITE);
        }

        return this;
    }
}
