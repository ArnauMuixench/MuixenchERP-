package com.projecte.gui.tema;

import javax.swing.*;
import java.awt.*;

public class TemaUI {

    private static final Font FONT_NORMAL = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_TITOL = new Font("SansSerif", Font.BOLD, 14);

    public static void aplicarFrame(JFrame frame) {
        frame.getContentPane().setBackground(ColorsUI.FONS);
        frame.setMinimumSize(new Dimension(1000, 700));
        frame.setLocationRelativeTo(null);
    }

    public static void aplicarPanell(JPanel panell) {
        panell.setBackground(ColorsUI.FONS);

        panell.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    public static void aplicarTaula(JTable taula) {
        taula.setRowHeight(28);
        taula.getTableHeader().setFont(FONT_TITOL);
        taula.getTableHeader().setBackground(ColorsUI.PRIMARI);
        taula.getTableHeader().setForeground(Color.WHITE);
        taula.setFillsViewportHeight(true);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setAutoCreateRowSorter(true);
        taula.getTableHeader().setReorderingAllowed(false);
        taula.setGridColor(ColorsUI.BORDA);
        taula.setSelectionBackground(ColorsUI.PRIMARI);
        taula.setSelectionForeground(Color.WHITE);
    }

    public static void aplicarScroll(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(ColorsUI.BORDA));

        scroll.getViewport().setBackground(Color.WHITE);
    }

    public static void aplicarCampText(JTextField campText) {
        campText.setColumns(20);
        campText.setBackground(Color.WHITE);
        campText.setForeground(ColorsUI.TEXT_FOSC);
        campText.setFont(FONT_NORMAL);

        campText.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    };

    public static void aplicarCombo(JComboBox combo) {
        combo.setBackground(Color.WHITE);
        combo.setForeground(ColorsUI.TEXT_FOSC);
        combo.setFont(FONT_NORMAL);
    }

    public static void aplicarSpinner(JSpinner filadora) {
        filadora.setBackground(Color.WHITE);
    }

    public static void aplicarEtiqueta(JLabel etiqueta) {
        etiqueta.setForeground(ColorsUI.TEXT_FOSC);
        etiqueta.setFont(FONT_NORMAL);
    }

    public static void aplicarBordaTitulada(JPanel panell, String titol) {
        panell.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), titol, 0, 0, FONT_TITOL, ColorsUI.TEXT_FOSC));
    }

    public static void aplicarDialog(JDialog dialog) {
        dialog.setBackground(Color.WHITE);
        dialog.setForeground(ColorsUI.TEXT_FOSC);
        dialog.getContentPane().setBackground(ColorsUI.FONS);
    }

    public static void aplicarBoto(JButton boto) {
        boto.setFont(FONT_NORMAL);
        boto.setFocusPainted(false);
        boto.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boto.setMargin(new Insets(6, 12, 6, 12));
    }
}
