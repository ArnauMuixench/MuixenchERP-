package com.projecte.gui.render;

import com.projecte.gui.tema.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class RendererRecordatoris extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable taula,
            Object valor,
            boolean seleccionat,
            boolean focus,
            int fila,
            int columna
    ) {
        Component c = super.getTableCellRendererComponent(taula, valor, seleccionat, focus, fila, columna);

        long dies = (Long) taula.getValueAt(fila, 3);

        if (!seleccionat) {

            if (dies < 0) {
                c.setBackground(ColorsUI.ENTREGA_ENDARRERIDA);
                c.setForeground(ColorsUI.TEXT_CLAR);
            } else if (dies == 0) {
                c.setBackground(ColorsUI.ENTREGA_AVUI);
                c.setForeground(ColorsUI.TEXT_CLAR);
            } else if (dies <= 3) {
                c.setBackground(ColorsUI.ENTREGA_MENYS_TRES_DIES);
                c.setForeground(ColorsUI.TEXT_FOSC);
            } else {
                c.setBackground(ColorsUI.ENTREGA_MES_TRES_DIES);
                c.setForeground(ColorsUI.TEXT_CLAR);
            }
        }

        setHorizontalAlignment(columna == 0 || columna == 3 ? SwingConstants.CENTER : SwingConstants.LEFT);

        setFont(getFont().deriveFont(dies <= 3 ? Font.BOLD : Font.PLAIN));

        return c;
    }
}
