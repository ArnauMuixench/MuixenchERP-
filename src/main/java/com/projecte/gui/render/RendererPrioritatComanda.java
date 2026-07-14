package com.projecte.gui.render;

import com.projecte.classes.Client;
import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.tema.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RendererPrioritatComanda extends DefaultTableCellRenderer {
    private final TaulaClients model;

    public RendererPrioritatComanda(TaulaClients taula) {
        this.model = taula;
        setOpaque(true);
    }


    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column
    ) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (isSelected) {
            return this;
        }

        int filaModel = table.convertRowIndexToModel(row);
        Client client = model.getClientAt(filaModel);

        Color color = obtenirColor(client);

        setBackground(color);
        setForeground(ColorsUI.TEXT_CLAR);

        return this;
    }

    private Color obtenirColor(Client client) {
        if (client.getDataEntregaPrevista() == null) {
            return ColorsUI.FONS;
        }

        if (client.getDataEntregaFinal() != null) {
            return client.getDataEntregaFinal().isAfter(client.getDataEntregaPrevista())
                    ? ColorsUI.ENTREGA_TARD
                    : ColorsUI.ENTREGA_A_TEMPS;
        }

        LocalDate avui = LocalDate.now();

        long dies = ChronoUnit.DAYS.between(avui, client.getDataEntregaPrevista());

        if (dies < 0) {
            return ColorsUI.ENTREGA_ENDARRERIDA;
        }

        if (dies == 0) {
            return ColorsUI.ENTREGA_AVUI;
        }

        if (dies <= 3) {
            return ColorsUI.ENTREGA_MENYS_TRES_DIES;
        }

        return ColorsUI.ENTREGA_MES_TRES_DIES;
    }
}
