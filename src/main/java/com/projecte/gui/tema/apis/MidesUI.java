package com.projecte.gui.tema.apis;

import javax.swing.*;
import java.awt.*;

public class MidesUI {
    private MidesUI() {}

    public static final Dimension FINESTRA_MOLT_PETITA = new Dimension(520, 340);
    public static final Dimension FINESTRA_PETITA = new Dimension(1400, 800);
    public static final Dimension FINESTRA_MITJANA = new Dimension(1200, 650);
    public static final Dimension FINESTRA_GRAN = new Dimension(900, 500);

    public static final Dimension DIALOG_PETIT = new Dimension(450, 300);
    public static final Dimension DIALOG_MITJA = new Dimension(700, 500);
    public static final Dimension DIALOG_GRAN = new Dimension(1000, 700);

    public static final Dimension CAMP_PETIT = new Dimension(120, 30);
    public static final Dimension CAMP_MITJA = new Dimension(180, 30);
    public static final Dimension CAMP_GRAN = new Dimension(250, 30);

    public static final Dimension COMBO_PETIT = new Dimension(100, 30);
    public static final Dimension COMBO_MITJA = new Dimension(140, 30);
    public static final Dimension COMBO_GRAN = new Dimension(180, 30);

    public static final Dimension BOTO_NORMAL = new Dimension(140, 35);
    public static final Dimension BOTO_GRAN = new Dimension(180, 40);

    public static final Dimension ICONA_PETITA = new Dimension(16, 16);
    public static final Dimension ICONA_MITJANA = new Dimension(24, 24);
    public static final Dimension ICONA_GRAN = new Dimension(32, 32);

    public static void aplicar(JComponent component, Dimension dimensio) {
        component.setPreferredSize(dimensio);
    }

    public static  void aplicar(Dimension dimensio, JComponent... components) {
        for (JComponent component : components) {
            component.setPreferredSize(dimensio);
        }
    }
}
