package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.render.ComboBoxRenderer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public final class ComboBoxUI {
    private static final int FILES_MAXIMES = 8;

    private ComboBoxUI() {}

    public static <T> JComboBox<T> crear() {
        JComboBox<T> combo = new JComboBox<>();
        configurar(combo);

        return combo;
    }

    public static <T> JComboBox<T> crear(T[] valors, String placeholder) {
        JComboBox combo = crear();

        combo.addItem(null);

        for (T valor : valors) {
            combo.addItem(valor);
        }

        combo.setRenderer(new ComboBoxRenderer(placeholder));
        combo.setSelectedIndex(0);
        combo.setMaximumRowCount(FILES_MAXIMES);

        return combo;
    }

    public static <T> JComboBox<T> crear(T[] valors) {
        JComboBox<T> combo = new JComboBox<>();

        combo.addItem(null);

        for (T valor : valors) {
            combo.addItem(valor);
        }

        return combo;
    }

    public static void afegirListener(Runnable accio, JComboBox<?>... combos) {
        for (JComboBox<?> combo : combos) {
            combo.addActionListener(e -> accio.run());
        }
    }

    public static <T> void configurarPlaceholder(JComboBox<T> combo, String placeholder) {
        combo.setRenderer(new ComboBoxRenderer(placeholder));
    }

    public static <T> void configurar(JComboBox<T> combo) {
        combo.setFont(FontsUI.NORMAL);
        combo.setBackground(ColorsUI.FONS);
        combo.setForeground(ColorsUI.TEXT_FOSC);
        combo.setBorder(new EmptyBorder(5, 8, 5, 8));
    }

    public static <T> void actualitzarItems(JComboBox<T> combo, Iterable<T> valors, boolean placeholder) {
        combo.removeAllItems();

        if (placeholder) {
            combo.addItem(null);
        }

        for (T valor : valors) {
            combo.addItem(valor);
        }

        combo.setSelectedIndex(0);
    }

    public static void validar(JComboBox<?> combo, RuntimeException excepcio) {
        if (combo.getSelectedItem() == null) {
            throw excepcio;
        }
    }

    public static <T> void establirValor(JComboBox<T> combo, T valor) {
        if (combo == null || valor == null) {
            return;
        }

        combo.setSelectedItem(valor);
    }

    public static void netejar(JComboBox<?>... combos) {
        for (JComboBox<?> combo : combos) {
            if (combo != null && combo.getItemCount() > 0) {
                combo.setSelectedIndex(0);
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T obtenir(JComboBox<T> combo) {
        return (T) combo.getSelectedItem();
    }
}
