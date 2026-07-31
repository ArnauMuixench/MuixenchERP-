package com.projecte.gui.tema.apis;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class Icones {
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();
    private static String DIRECTORI = "/icones/";

    private Icones() {}

    /*
    * @param nomFitxer Nom del fitxer ()
    * */

    public static ImageIcon carregar(String nomFitxer, int mida) {
        String clau = nomFitxer + "_" + mida;

        return CACHE.computeIfAbsent(clau, k -> crearIcona(nomFitxer, mida));
    }

    private static ImageIcon crearIcona(String nomFitxer, int mida) {
        URL recurs = Icones.class.getResource(DIRECTORI + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        ImageIcon original = new ImageIcon(recurs);
        Image escalada = original.getImage().getScaledInstance(mida, mida, Image.SCALE_SMOOTH);

        return new ImageIcon(escalada);
    }
}
