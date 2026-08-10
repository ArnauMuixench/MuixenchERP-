package com.projecte.gui.tema.render;

import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.gui.tema.apis.ColorsUI;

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
            aplicarEstat(estat);
        }
        return this;
    }

    private void aplicarEstat(EstatComanda estat) {
        setForeground(ColorsUI.TEXT_CLAR);

        switch (estat) {
            case PENDENT -> {
                setBackground(ColorsUI.PENDENT);
                setText("Pendent");
            }
            case ENTREGADA -> {
                setBackground(ColorsUI.ENTREGADA);
                setText("Entregada");
            }
            case CANCELADA -> {
                setBackground(ColorsUI.CANCELADA);
                setText("Cancel·lada");
            }
        }
    }
}
