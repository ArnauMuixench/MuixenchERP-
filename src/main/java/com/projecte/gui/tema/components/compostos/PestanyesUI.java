package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class PestanyesUI extends JTabbedPane {
    public PestanyesUI() {
        super();

        configurar();
    }

    public PestanyesUI(int posicionament) {
        super(posicionament);

        configurar();
    }

    private void configurar() {
        setFont(FontsUI.SUBTITOL);
        setBackground(ColorsUI.FONS);
        setForeground(ColorsUI.TEXT_FOSC);
        setBorder(new EmptyBorder(5, 5, 5, 5));
        setOpaque(true);
    }

    public void afegirPestanya(String titol, Component component) {
        addTab(titol, component);
    }

    public void afegirPestanya(String titol, Icon icona, Component component) {
        addTab(titol, icona, component);
    }

    public void seleccionar(int index) {
        setSelectedIndex(index);
    }

    public void canviarTitol(int index, String titol) {
        setTitleAt(index, titol);
    }

    public Component pestanyaActual() {
        return getSelectedComponent();
    }
}
