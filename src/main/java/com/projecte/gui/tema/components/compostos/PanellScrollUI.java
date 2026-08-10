package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class PanellScrollUI {
    private PanellScrollUI() {}

    public static JScrollPane crear(Component component) {
        JScrollPane scroll = new JScrollPane(component);

        configurar(scroll);

        return scroll;
    }

    public static void configurar(JScrollPane scroll) {
        scroll.setBorder(new EmptyBorder(8, 8, 8, 8));
        scroll.getViewport().setBackground(ColorsUI.COLOR_PRIMARI_SCROLL);
        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scroll.getVerticalScrollBar().setUnitIncrement(16);
    }
}
