package com.projecte.gui.render;

import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.gui.tema.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class RenderEstatComanda extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(
            JTable taula,
            Object valor,
            boolean seleccionat,
            boolean focus,
            int fila,
            int columna) {

        super.getTableCellRendererComponent(
                taula, valor, seleccionat, focus, fila, columna);

        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(getFont().deriveFont(Font.BOLD));

        if (seleccionat) {
            return this;
        }

        setForeground(ColorsUI.TEXT_FOSC);
        setBackground(Color.WHITE);

        if (valor instanceof EstatComanda estat) {

            switch (estat) {

                case PENDENT -> {
                    setBackground(ColorsUI.SECUNDARI);
                    setForeground(ColorsUI.TEXT_CLAR);
                    setText("Pendent");
                }

                case ENTREGADA -> {
                    setBackground(ColorsUI.EXIT);
                    setForeground(ColorsUI.TEXT_CLAR);
                    setText("Entregada");
                }

                case CANCELADA -> {
                    setBackground(ColorsUI.PERILLOS);
                    setForeground(ColorsUI.TEXT_CLAR);
                    setText("Cancel·lada");
                }

                default -> {
                    setBackground(Color.WHITE);
                    setForeground(ColorsUI.TEXT_FOSC);
                }
            }
        }

        return this;
    }
}
