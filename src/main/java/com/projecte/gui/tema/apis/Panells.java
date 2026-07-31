package com.projecte.gui.tema.apis;

import javax.swing.*;
import java.awt.*;

public final class Panells {
    private Panells() {}



    //-------------------------------------------------------------------------------------------
    //CAPÇALERA
    //-------------------------------------------------------------------------------------------
    public static JPanel capsalera() {
        JPanel panell = new JPanel();
        panell.setLayout(new BoxLayout(panell, BoxLayout.Y_AXIS));
        panell.setBorder(BorderFactory.createEmptyBorder(25, 20, 15, 20));
        TemaUI.aplicarPanell(panell);

        return panell;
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
        return principal(new GridBagLayout());
    }

    public static JPanel principal(LayoutManager layout) {
        JPanel panell = new JPanel(layout);
        TemaUI.aplicarPanell(panell);
        return panell;
    }

    public static JPanel formulari() {
        return formulari(new GridBagLayout());
    }

    public static JPanel formulari(LayoutManager layout) {
        JPanel panell = new JPanel(layout);
        panell.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        TemaUI.aplicarPanell(panell);

        return panell;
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

    public static JPanel borda(Component component) {
        JPanel panell = principal(new BorderLayout());
        panell.add(component, BorderLayout.CENTER);
        TemaUI.aplicarPanell(panell);

        return panell;
    }



    //-------------------------------------------------------------------------------------------
    //PANELLS DE BOTONS
    //-------------------------------------------------------------------------------------------
    public static JPanel botonsFlow() {
        JPanel panell = principal(new FlowLayout(FlowLayout.CENTER, 10, 0));

        return panell;
    }

    public static JPanel botonsFlow(JButton... botons) {
        JPanel panell = botonsFlow();

        afegirBotons(panell, botons);

        return panell;
    }

    public static JPanel botonsFlow(int alineacio) {
        JPanel panell = principal(new FlowLayout(alineacio, 10, 0));

        return panell;
    }

    public static JPanel botonsFlow(int alineacio, JButton... botons) {
        JPanel panell = botonsFlow(alineacio);

        afegirBotons(panell, botons);

        return panell;
    }

    public static JPanel botonsGrid() {
        return principal(new GridBagLayout());
    }



    //-------------------------------------------------------------------------------------------
    //MÈTODES AUXILIARS
    //-------------------------------------------------------------------------------------------
    public static void afegirBotons(JPanel panell, JButton... botons) {
        for (JButton boto : botons) {
            panell.add(boto);
        }
    }

    public static void afegirComponents(JPanel panell, Component... components) {
        for (Component component : components) {
            panell.add(component);
        }
    }

    public static void afegirFilaFormulari(JPanel panell, GridBagConstraints gbc, int fila, String etiqueta, JComponent camp) {
        panell.add(TemaUI.crearEtiqueta(etiqueta), GridBagConstraintsUtil.posicio(gbc, 0, fila));

        panell.add(camp, GridBagConstraintsUtil.posicio(gbc, 1, fila));
    }
}
