package com.projecte.gui.tema.apis;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class Panells {
    private static final int DISTANCIA_BOTONS = 10;
    private static final int MARGE_BOTONS = 0;
    private static final int DISTANCIA_FILA = 15;
    private static final int MARGE_FILA = 5;
    private static final int MARGE_ESTANDARD = 15;

    private Panells() {}

    public static JPanel crear() {
        JPanel panell = new JPanel();
        TemaUI.aplicarPanell(panell);

        return panell;
    }

    public static JPanel crear(LayoutManager layout, Component... components) {
        JPanel panell = new JPanel(layout);
        TemaUI.aplicarPanell(panell);

        if (components != null) {
            for (Component component : components) {
                if (component != null) {
                    panell.add(component);
                }
            }
        }
        return panell;
    }

    public static JPanel vertical(Component... components) {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.Y_AXIS));
        TemaUI.aplicarPanell(panell);

        if (components != null) {
            for (Component component : components) {
                if (component != null) {
                    panell.add(component);
                }
            }
        }
        return panell;
    }

    public static JPanel horitzontal(Component... components) {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.X_AXIS));
        TemaUI.aplicarPanell(panell);

        if (components != null) {
            for (Component component : components) {
                if (component != null) {
                    panell.add(component);
                }
            }
        }
        return panell;
    }

    public static JPanel flow(int alineacio, Component... components) {
        return crear(new FlowLayout(alineacio, DISTANCIA_FILA, MARGE_FILA), components);
    }

    public static JPanel flowCenter(Component... components) {
        return flow(FlowLayout.CENTER, components);
    }

    public static JPanel grid(int files, int columnes, int hgap, int vgap, Component... components) {
        return crear(new GridLayout(files, columnes, hgap, vgap), components);
    }

    public static JPanel grid(int files, int columnes, Component... components) {
        return grid(files, columnes, 10, 10, components);
    }

    public static JPanel gridBag() {
        return crear(new GridBagLayout());
    }

    public static JPanel cardLayout() {
        return crear(new CardLayout());
    }

    public static JPanel principal() {
        return crear(new BorderLayout());
    }

    public static JPanel border(Component center, Component north, Component south, Component east, Component west) {
        JPanel panell = principal();
        if (center != null) panell.add(center, BorderLayout.CENTER);
        if (north != null) panell.add(north, BorderLayout.NORTH);
        if (south != null) panell.add(south, BorderLayout.SOUTH);
        if (east != null) panell.add(east, BorderLayout.EAST);
        if (west != null) panell.add(west, BorderLayout.WEST);
        return panell;
    }

    public static JPanel capsalera(Component... components) {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.Y_AXIS));
        TemaUI.aplicarPanell(panell);
        panell.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        if (components != null) {
            for (Component component : components) {
                if (component instanceof  JComponent jComponent) {
                    jComponent.setAlignmentX(Component.CENTER_ALIGNMENT);
                }
                if (component != null) {
                    panell.add(component);
                }
            }
        }
        return panell;
    }

    public static JPanel capsaleraGrid(int files, int columnes, Component... components) {
        return grid(files, columnes, 15, 15, components); // Corregit: abans retornava String
    }

    public static JPanel formulari() {
        JPanel panell = gridBag();
        panell.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        return panell;
    }

    public static JPanel formulariAmbTitol(String titol) {
        JPanel panell = formulari();
        panell.setBorder(BorderFactory.createTitledBorder(titol));
        return panell;
    }

    public static JPanel seccio(String titol, Component contingut) {
        JPanel panell = vertical(contingut);
        panell.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorsUI.BORDA, 1, true),
                titol, 0, 0, FontsUI.TITOL, ColorsUI.TEXT_FOSC));
        return panell;
    }

    public static JPanel contenidorCentrat(JComponent component) {
        JPanel contenidor = gridBag();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        contenidor.add(component, gbc);
        return contenidor;
    }

    public static JPanel panellTransparent(Component... components) {
        JPanel panell = vertical(components);
        panell.setOpaque(false);
        return panell;
    }

    public static JPanel ambBorderLayout(Component component) {
        JPanel panell = principal();
        if (component != null) {
            panell.add(component, BorderLayout.CENTER);
        }

        return panell;
    }

    public static JPanel ambPadding(JPanel panell, int dalt, int esquerra, int baix, int dreta) {
        panell.setBorder(BorderFactory.createEmptyBorder(dalt, esquerra, baix, dreta));
        return panell;
    }

    public static JPanel ambPaddingEstandard(JPanel panell) {
        return ambPadding(panell, MARGE_ESTANDARD, MARGE_ESTANDARD, MARGE_ESTANDARD, MARGE_ESTANDARD);
    }

    public static JPanel ambBorda(JPanel panell) {
        return ambBorda(panell, ColorsUI.BORDA);
    }

    public static JPanel ambBorda(JPanel panell, Color color) {
        panell.setBorder(BorderFactory.createLineBorder(color, 1, true));
        return panell;
    }

    public static JPanel ambBordaITitol(JPanel panell, String titol) {
        panell.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorsUI.BORDA), titol,
                0, 0, FontsUI.TITOL, ColorsUI.TEXT_FOSC));
        return panell;
    }

    public static JScrollPane scroll(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        TemaUI.aplicarScroll(scroll);
        return scroll;
    }

    public static JScrollPane scrollAmbMida(Component component, int amplada, int alsada) {
        JScrollPane scroll = scroll(component);
        scroll.setPreferredSize(new Dimension(amplada, alsada));
        return scroll;
    }

    public static JSplitPane dividitHoritzontal(Component esquerra, Component dreta, double pes) {
        return dividit(JSplitPane.HORIZONTAL_SPLIT, pes, esquerra, dreta);
    }

    public static JSplitPane dividitVertical(Component dalt, Component baix, double pes) {
        return dividit(JSplitPane.VERTICAL_SPLIT, pes, dalt, baix);
    }

    private static JSplitPane dividit(int orientacio, double pes, Component c1, Component c2) {
        JSplitPane dividit = new JSplitPane(orientacio, c1, c2);
        dividit.setResizeWeight(pes);
        dividit.setContinuousLayout(true);
        dividit.setDividerSize(8);
        return dividit;
    }

    public static JPanel crearFila(Component... components) {
        JPanel fila = flow(FlowLayout.LEFT, components);
        fila.setOpaque(false);
        fila.setBorder(new EmptyBorder(0, 0, 8, 0));
        return fila;
    }

    public static JSeparator separadorHoritzontal() {
        JSeparator sep = new JSeparator(SwingConstants.HORIZONTAL);
        sep.setForeground(ColorsUI.BORDA);
        return sep;
    }

    public static Component espaiVertical(int pixels) {
        return Box.createVerticalStrut(pixels);
    }

    public static Component espaiHoritzontal(int pixels) {
        return Box.createHorizontalStrut(pixels);
    }

    public static Component glueVertical() {
        return Box.createVerticalGlue();
    }

    public static JPanel botonsFlow(JButton... botons) {
        return botonsFlow(FlowLayout.CENTER, botons);
    }

    public static JPanel botonsFlow(int alineacio, JButton... botons) {
        JPanel panell = crear(new FlowLayout(alineacio, DISTANCIA_BOTONS, MARGE_BOTONS));
        for (JButton boto : botons) {
            if (boto != null) panell.add(boto);
        }
        return panell;
    }

    public static JPanel botonsGrid(JButton... botons) {
        return grid(1, botons.length, DISTANCIA_BOTONS, 0, (Component[]) botons);
    }

    private static void centrarComponentsHoritzontalment(JPanel panell) {
        for (Component component : panell.getComponents()) {
            if (component instanceof JComponent jComponent) {
                jComponent.setAlignmentX(Component.CENTER_ALIGNMENT);
            }
        }
    }

    private static void afegirComponents(JPanel panell, Component... components) {
        if (components != null) {
            for (Component component : components) {
                if (component != null) {
                    panell.add(component);
                }
            }
        }
    }
}
