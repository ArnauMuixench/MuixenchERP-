package com.projecte.gui.tema.apis;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class Panells {
    private static final int DISTANCIA_BOTONS = 10;
    private static final int MARGE_BOTONS = 0;

    private static final int DISTANCIA_FILA = 15;
    private static final int MARGE_FILA = 5;

    private Panells() {}



    //-------------------------------------------------------------------------------------------
    //CAPÇALERA
    //-------------------------------------------------------------------------------------------
    public static JPanel capsalera() {
        return capsalera(new Component[0]);
    }

    public static JPanel capsalera(Component... components) {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.Y_AXIS));

        TemaUI.aplicarPanell(panell);

        panell.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        for (Component component : components) {
            if (component instanceof JComponent jComponent) {
                jComponent.setAlignmentX(Component.CENTER_ALIGNMENT);
            }

            panell.add(component);
        }

        return panell;
    }



    //-------------------------------------------------------------------------------------------
    //PANELLS BÀSICS
    //-------------------------------------------------------------------------------------------
    public static JPanel principal() {
        return principal(new BorderLayout());
    }

    public static JPanel principal(LayoutManager layout) {
        JPanel panell = new JPanel(layout);
        TemaUI.aplicarPanell(panell);
        return panell;
    }

    public static JPanel crearFormulari() {
        JPanel panell = new JPanel(new GridBagLayout());
        configurarPanell(panell);

        return panell;
    }

    public static JPanel crearFormulari(String titol) {
        JPanel panell = crearFormulari();
        panell.setBorder(BorderFactory.createTitledBorder(titol));

        return panell;
    }

    public static void configurarFormulari(JPanel panell, String titol) {
        configurarPanell(panell);
        panell.setBorder(BorderFactory.createTitledBorder(titol));
    }

    private static void configurarPanell(JPanel panell) {
        panell.setLayout(new GridBagLayout());
        panell.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        TemaUI.aplicarPanell(panell);
    }

    public static JPanel panellTransparent() {
        JPanel panell = vertical();

        panell.setOpaque(false);
        return panell;
    }

    public static JScrollPane scroll(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        TemaUI.aplicarScroll(scroll);

        return scroll;
    }

    public static JPanel vertical() {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.Y_AXIS));
        TemaUI.aplicarPanell(panell);

        return panell;
    }

    public static JPanel horitzontal() {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.X_AXIS));

        TemaUI.aplicarPanell(panell);

        return panell;
    }

    public static JPanel ambBorderLayout(Component component) {
        JPanel panell = new JPanel(new BorderLayout());
        panell.add(component);

        return panell;
    }

    public static JPanel borda(Component component) {
        JPanel panell = principal(new BorderLayout());
        panell.add(component, BorderLayout.CENTER);

        return panell;
    }

    public static JPanel crearFila(Component... components) {
        JPanel fila = panellFila();

        afegirComponents(fila, components);

        fila.setBorder(new EmptyBorder(0, 0, 8, 0));

        return fila;
    }

    public static JPanel ambPadding(JPanel panell, int dalt, int esquerra, int baix, int dreta) {
        panell.setBorder(BorderFactory.createEmptyBorder(dalt, esquerra, baix, dreta));

        return panell;
    }

    public static JPanel ambPadding(JPanel panell) {
        return ambPadding(panell, 20, 20, 20, 20);
    }

    public static JPanel ambBorda(JPanel panell) {
        return ambBorda(panell, ColorsUI.BORDA);
    }

    public static JPanel ambBorda(JPanel panell, Color color) {
        panell.setBorder(BorderFactory.createLineBorder(color));

        return panell;
    }

    public static JPanel flow() {
        return principal(new FlowLayout());
    }

    public static JPanel flow(int alineacio) {
        return principal(new FlowLayout(alineacio));
    }

    public static JSplitPane dividitHoritzontal(Component esquerra, Component dreta) {
        JSplitPane dividit = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                esquerra,
                dreta
        );

        dividit.setResizeWeight(0.5);
        dividit.setContinuousLayout(true);
        dividit.setDividerLocation(0.5);

        return dividit;
    }

    public static JSplitPane dividitVertical(Component dalt, Component baix) {
        JSplitPane dividit = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                dalt,
                baix
        );

        dividit.setResizeWeight(0.5);
        dividit.setContinuousLayout(true);
        dividit.setDividerLocation(0.5);

        return dividit;
    }

    public static JPanel crearContenidorCentrat(JPanel formulari) {
        JPanel contenidor = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;

        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        contenidor.add(formulari, gbc);

        return contenidor;
    }



    //-------------------------------------------------------------------------------------------
    //PANELLS DE BOTONS
    //-------------------------------------------------------------------------------------------
    public static JPanel botonsFlow() {
        JPanel panell = principal(new FlowLayout(FlowLayout.CENTER, DISTANCIA_BOTONS, MARGE_BOTONS));

        return panell;
    }

    public static JPanel botonsFlow(JButton... botons) {
        JPanel panell = botonsFlow();

        afegirComponents(panell, botons);

        return panell;
    }

    public static JPanel botonsFlow(int alineacio) {
        JPanel panell = principal(new FlowLayout(alineacio, DISTANCIA_BOTONS, MARGE_BOTONS));

        return panell;
    }

    public static JPanel botonsFlow(int alineacio, JButton... botons) {
        JPanel panell = botonsFlow(alineacio);

        afegirComponents(panell, botons);

        return panell;
    }

    public static JPanel botonsGrid() {
        return principal(new GridBagLayout());
    }



    //-------------------------------------------------------------------------------------------
    //MÈTODES AUXILIARS
    //-------------------------------------------------------------------------------------------
    public static void afegirComponents(JPanel panell, Component... components) {
        for (Component component : components) {
            panell.add(component);
        }
    }

    public static JPanel panellFila() {
        JPanel panell = new JPanel(new FlowLayout(FlowLayout.LEFT, DISTANCIA_FILA, MARGE_FILA));
        panell.setOpaque(false);

        return panell;
    }
}
