package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.components.basics.EtiquetaUI;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class PanellUI extends JPanel {
    private JLabel etiquetaTitol;

    public PanellUI() {
        this(new BorderLayout(), null);
    }

    public PanellUI(LayoutManager layout) {
        this(layout, null);
    }

    public PanellUI(String titol) {
        this(new BorderLayout(), titol);
    }

    public PanellUI(LayoutManager layout, String titol) {
        super(layout);

        configurarEstil();

        if (titol != null && !titol.isBlank()) {
            afegirTitol(titol);
        }
    }

    private void configurarEstil() {
        setOpaque(true);

        setBackground(ColorsUI.FONS);

        setBorder(new CompoundBorder(
                new LineBorder(ColorsUI.BORDA_SUAU, 1),
                new EmptyBorder(15, 15, 15, 15)
        ));
    }

    private void afegirTitol(String titol) {
        etiquetaTitol = EtiquetaUI.crearTitol(titol);
        etiquetaTitol.setFont(FontsUI.TITOL);
        etiquetaTitol.setBorder(new EmptyBorder(0, 0, 15, 0));
        add(etiquetaTitol, BorderLayout.NORTH);
    }

    public void canviarTitol(String titol) {
        if (etiquetaTitol != null) {
            etiquetaTitol.setText(titol);
        }
    }
}
