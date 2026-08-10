package com.projecte.gui.tema.render;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class RenderPreu extends DefaultTableCellRenderer {
    private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.00");
    private static final int COL_EURO = 5;
    private static final int COL_USD = 6;
    private static final int COL_MXN = 7;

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
            setText(FORMAT.format(preu) + " " + obtenirSimbol(columna));
        }

        if (!seleccionat) {
            setForeground(ColorsUI.TEXT_FOSC);
            setBackground(ColorsUI.FONS_FORMULARI);
        }

        return this;
    }

    private String obtenirSimbol(int columna) {
        return switch (columna) {
            case COL_EURO -> "€";
            case COL_USD -> "US$";
            case COL_MXN -> "MX$";
            default -> "";
        };
    }
}
