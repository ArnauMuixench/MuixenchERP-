package com.projecte.gui.tema.apis;

import java.awt.*;

public class GridBagConstraintsUtil {
    private GridBagConstraintsUtil() {}

    //----------------------------------------------------------------------------------------------
    // CREACIÓ DELS GRID BAG CONSTRAINTS
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints crear(int dalt, int esquerra, int baix, int dreta) {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(dalt, esquerra, baix, dreta);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        return gbc;
    }

    public static GridBagConstraints crear(Insets insets) {
        GridBagConstraints gbc = crear();
        gbc.insets = insets;
        return gbc;
    }

    public static GridBagConstraints crear() {
        return crear(6, 6, 6, 6);
    }

    public static GridBagConstraints crearWest(int dalt, int esquerra, int baix, int dreta) {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(dalt, esquerra, baix, dreta);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        return gbc;
    }

    public static GridBagConstraints crearWest() {
        return crearWest(6, 6, 6, 6);
    }



    //----------------------------------------------------------------------------------------------
    // POSICIÓ BÀSICA
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints posicio(GridBagConstraints gbc, int x, int y, int amplada) {
        GridBagConstraints resultat = copiar(gbc);

        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = amplada;

        return gbc;
    }

    public static GridBagConstraints posicio(GridBagConstraints gbc, int x, int y) {
        return posicio(gbc, x, y, 1);
    }

    public static GridBagConstraints posicio(GridBagConstraints gbc, int y) {
        return posicio(gbc, 0, y, 2);
    }



    //----------------------------------------------------------------------------------------------
    // POSICIONS I ALINEACIONS
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints posicioCentrada(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.CENTER;

        return resultat;
    }

    public static GridBagConstraints posicioEsquerra(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.WEST;

        return resultat;
    }

    public static GridBagConstraints posicioDreta(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.EAST;

        return resultat;
    }

    public static GridBagConstraints posicioSuperior(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.NORTH;

        return resultat;
    }

    public static GridBagConstraints posicioInferior(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.SOUTH;

        return resultat;
    }



    //----------------------------------------------------------------------------------------------
    // POSICIONS DE LES CANTONADES
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints posicioSuperiorEsquerra(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.NORTHWEST;

        return resultat;
    }

    public static GridBagConstraints posicioSuperiorDreta(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.NORTHEAST;

        return resultat;
    }

    public static GridBagConstraints posicioInferiorEsquerra(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.SOUTHWEST;

        return resultat;
    }

    public static GridBagConstraints posicioInferiorDreta(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.NONE;
        resultat.anchor = GridBagConstraints.SOUTHEAST;

        return resultat;
    }



    //----------------------------------------------------------------------------------------------
    // EXPANSIÓ DEL COMPONENT
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints posicioHoritzontal(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.HORIZONTAL;
        resultat.anchor = GridBagConstraints.CENTER;

        return resultat;
    }

    public static GridBagConstraints posicioVertical(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.VERTICAL;
        resultat.anchor = GridBagConstraints.CENTER;

        return resultat;
    }

    public static GridBagConstraints posicioExpandida(GridBagConstraints gbc, int x, int y) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = GridBagConstraints.BOTH;
        resultat.anchor = GridBagConstraints.CENTER;

        return resultat;
    }



    //----------------------------------------------------------------------------------------------
    // POSICIÓ PERSONALITZADA
    //----------------------------------------------------------------------------------------------

    public static GridBagConstraints posicio(GridBagConstraints gbc, int x, int y, int fill, int anchor) {
        GridBagConstraints resultat = posicio(gbc, x, y);

        resultat.fill = fill;
        resultat.anchor = anchor;

        return resultat;
    }



    //----------------------------------------------------------------------------------------------
    // UTILITATS PRIVADES
    //----------------------------------------------------------------------------------------------

    private static GridBagConstraints copiar(GridBagConstraints gbc) {
        return (GridBagConstraints) gbc.clone();
    }
}
