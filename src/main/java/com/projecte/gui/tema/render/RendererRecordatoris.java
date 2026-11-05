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

        Color colorFons;
        Color colorText;
        boolean negreta;

        if (dies < 0) {
            colorFons = ColorsUI.ENTREGA_ENDARRERIDA;
            colorText = ColorsUI.TEXT_CLAR;
            negreta = true;
        } else if (dies == 0) {
            colorFons = ColorsUI.ENTREGA_AVUI;
            colorText = ColorsUI.TEXT_CLAR;
            negreta = true;
        } else if (dies <= 3) {
            colorFons = ColorsUI.ENTREGA_MENYS_TRES_DIES;
            colorText = ColorsUI.TEXT_FOSC;
            negreta = true;
        } else {
            colorFons = ColorsUI.ENTREGA_MES_TRES_DIES;
            colorText = ColorsUI.TEXT_CLAR;
            negreta = false;
        }

        setBackground(colorFons);
        setForeground(colorText);
        setFont(getFont().deriveFont(negreta ? Font.BOLD : Font.PLAIN));

        setHorizontalAlignment(SwingConstants.CENTER);

        setFont(getFont().deriveFont(dies <= 3 ? Font.BOLD : Font.PLAIN));

        return this;
    }
}
