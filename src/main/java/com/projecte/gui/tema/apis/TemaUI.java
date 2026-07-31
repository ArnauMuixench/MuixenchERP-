package com.projecte.gui.tema.apis;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class TemaUI {

    private static final Font FONT_NORMAL = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_TITOL = FONT_NORMAL.deriveFont(Font.BOLD, 14f);
    private static final Font FONT_TITOL_GRAN = FONT_NORMAL.deriveFont(Font.BOLD, 24f);
    private static final Font FONT_SUBTITOL = FONT_NORMAL.deriveFont(Font.BOLD, 18f);
    private static final Color BLANC = Color.WHITE;
    private static final Border BORDA_TEXT = BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), BorderFactory.createEmptyBorder(8, 8, 8, 8));

    private TemaUI() {}

    //-------------------------------------------------------------------------------------
    //TEXT
    //-------------------------------------------------------------------------------------

    public static void aplicarTitol(JLabel titol) {
        titol.setForeground(ColorsUI.TEXT_FOSC);
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(FONT_TITOL_GRAN);
        titol.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
    }

    public static JLabel crearTitol(String text) {
        JLabel titol = new JLabel(text);
        aplicarTitol(titol);

        return titol;
    }

    public static JLabel crearTitol(String text, String icona, int mida) {
        JLabel titol = crearTitol(text);

        titol.setIcon(Icones.carregar(icona, mida));
        titol.setHorizontalTextPosition(SwingConstants.RIGHT);
        titol.setIconTextGap(10);

        return titol;
    }

    public static void aplicarSubtitol(JLabel subtitol) {
        subtitol.setForeground(Color.GRAY);
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        subtitol.setFont(FONT_SUBTITOL);
        subtitol.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
    }

    public static JLabel crearSubtitol(String text) {
        JLabel subtitol = new JLabel(text);
        aplicarSubtitol(subtitol);

        return subtitol;
    }

    public static void aplicarCampText(JTextField campText) {
        campText.setColumns(20);
        campText.setBackground(BLANC);
        campText.setForeground(ColorsUI.TEXT_FOSC);
        campText.setFont(FONT_NORMAL);

        campText.setBorder(BORDA_TEXT);
    }

    public static void aplicarEtiqueta(JLabel etiqueta) {
        etiqueta.setForeground(ColorsUI.TEXT_FOSC);
        etiqueta.setFont(FONT_NORMAL);
    }

    public static JLabel crearEtiqueta(String text) {
        JLabel etiqueta = new JLabel(text);
        aplicarEtiqueta(etiqueta);

        return etiqueta;
    }

    public static void aplicarCombo(JComboBox<?> combo) {
        combo.setBackground(BLANC);
        combo.setForeground(ColorsUI.TEXT_FOSC);
        combo.setFont(FONT_NORMAL);
    }



    //-------------------------------------------------------------------------------------
    //TIPUS DE FINESTRA (+ FRAME)
    //-------------------------------------------------------------------------------------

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
        taula.getTableHeader().setForeground(BLANC);
        taula.setFillsViewportHeight(true);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setAutoCreateRowSorter(true);
        taula.getTableHeader().setReorderingAllowed(false);
        taula.setGridColor(ColorsUI.BORDA);
        taula.setSelectionBackground(ColorsUI.PRIMARI);
        taula.setSelectionForeground(BLANC);
    }

    public static void aplicarScroll(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(ColorsUI.BORDA));

        scroll.getViewport().setBackground(BLANC);
    }

    public static void aplicarDialog(JDialog dialog) {
        dialog.setBackground(BLANC);
        dialog.setForeground(ColorsUI.TEXT_FOSC);
        dialog.getContentPane().setBackground(ColorsUI.FONS);
    }



    //-------------------------------------------------------------------------------------
    //TIPUS DE FUNCIONALITATS
    //-------------------------------------------------------------------------------------

    public static void aplicarSpinner(JSpinner filadora) {
        filadora.setFont(FONT_NORMAL);
        filadora.setBackground(BLANC);
    }

    public static void aplicarBordaTitulada(JPanel panell, String titol) {
        panell.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), titol, 0, 0, FONT_TITOL, ColorsUI.TEXT_FOSC));
    }

    public static void aplicarBoto(JButton boto) {
        boto.setFont(FONT_NORMAL);
        boto.setFocusPainted(false);
        boto.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boto.setMargin(new Insets(6, 12, 6, 12));
    }

    public static void aplicarMarge(Container contenidor, int marge) {
        if (contenidor instanceof JComponent component) {
            component.setBorder(BorderFactory.createEmptyBorder(marge, marge, marge, marge));
        }
    }
}
