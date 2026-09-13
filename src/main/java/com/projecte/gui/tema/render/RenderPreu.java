package com.projecte.gui.tema.render;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class RenderPreu extends DefaultTableCellRenderer {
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

        if (!seleccionat) {
            setForeground(ColorsUI.TEXT_FOSC);
            setBackground(ColorsUI.FONS_FORMULARI);
        }

        return this;
    }
}
