package com.projecte.gui.tema.render;

import javax.swing.*;
import java.awt.*;

public class ComboBoxRenderer extends DefaultListCellRenderer {
    private final String valorPerDefecte;

    public ComboBoxRenderer(String valorPerDefecte) {
        this.valorPerDefecte = valorPerDefecte;
    }

    @Override
    public Component getListCellRendererComponent(
            JList<?> list,
            Object value,
            int index,
            boolean isSelected,
            boolean cellHasFocus) {

        super.getListCellRendererComponent(
                list,
                value,
                index,
                isSelected,
                cellHasFocus);

        if (value == null) {

            setText(valorPerDefecte);

            setForeground(Color.GRAY);

        }

        return this;
    }
}
