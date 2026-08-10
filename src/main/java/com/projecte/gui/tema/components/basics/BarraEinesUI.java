package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class BarraEinesUI extends JToolBar {
    private static final int ESPAI = 15;

    public BarraEinesUI() {
        super();

        configurar();
    }

    private void configurar() {
        setFloatable(false);
        setRollover(true);
        setOpaque(true);
        setBackground(ColorsUI.FONS);
        setBorder(new EmptyBorder(8, 8, 8, 8));
    }

    //Afegir
    public void afegir(Component component) {
        add(component);
    }

    public void afegirAccio(Action accio) {
        add(accio);
    }

    //Separadors
    public void afegirSeparador() {
        addSeparator(new Dimension(ESPAI, 0));
    }

    public void afegirSeparador(int mida) {
        addSeparator(new Dimension(mida, 0));
    }

    //Espais
    public void afegirEspai(int mida) {
        add(Box.createHorizontalStrut(mida));
    }

    public void afegirEspaiFlexible() {
        add(Box.createHorizontalGlue());
    }

    //Utilitats
    public void habilitarTot() {
        for (Component component : getComponents()) {
            component.setEnabled(true);
        }
    }

    public void deshabilitarTot() {
        for (Component component : getComponents()) {
            component.setEnabled(false);
        }
    }

    public void netejar() {
        removeAll();
        revalidate();
        repaint();
    }
}
