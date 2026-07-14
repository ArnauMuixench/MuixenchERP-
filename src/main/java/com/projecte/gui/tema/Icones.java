package com.projecte.gui.tema;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Icones {
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private Icones() {}

    /*
    * @param nomFitxer Nom del fitxer ()
    * */

    public static ImageIcon carregar(String nomFitxer, int mida) {
        String clau = nomFitxer + "_" + mida;

        if (CACHE.containsKey(clau)) {
            return CACHE.get(clau);
        }

        URL recurs = Icones.class.getResource("/icones/" + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        ImageIcon original = new ImageIcon(recurs);

        Image escalada = original.getImage().getScaledInstance(mida, mida, Image.SCALE_SMOOTH);

        ImageIcon resultat = new ImageIcon(escalada);

        CACHE.put(clau, resultat);

        return resultat;
    }
}
