package com.projecte.gui.tema.render;

import com.projecte.gui.tema.apis.ColorsUI;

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
        super.getTableCellRendererComponent(taula, valor, seleccionat, focus, fila, columna);

        Object valorDies = taula.getValueAt(fila, 3);

        if (!(valorDies instanceof Long dies)) {
            return this;
        }

        if (seleccionat) {
            return this;
        }

        if (dies < 0) {
            setBackground(ColorsUI.ENTREGA_ENDARRERIDA);
            setForeground(ColorsUI.TEXT_CLAR);
        } else if (dies == 0) {
            setBackground(ColorsUI.ENTREGA_AVUI);
            setForeground(ColorsUI.TEXT_CLAR);
        } else if (dies <= 3) {
            setBackground(ColorsUI.ENTREGA_MENYS_TRES_DIES);
            setForeground(ColorsUI.TEXT_FOSC);
        } else {
            setBackground(ColorsUI.ENTREGA_MES_TRES_DIES);
            setForeground(ColorsUI.TEXT_CLAR);
        }

        setHorizontalAlignment(columna == 0 || columna == 3 ? SwingConstants.CENTER : SwingConstants.LEFT);

        setFont(getFont().deriveFont(dies <= 3 ? Font.BOLD : Font.PLAIN));

        return this;
    }
}
