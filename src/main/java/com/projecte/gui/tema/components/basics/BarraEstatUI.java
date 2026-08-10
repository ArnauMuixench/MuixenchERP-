package com.projecte.gui.tema.components.basics;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.components.compostos.PanellUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class BarraEstatUI extends JPanel {
    private JPanel panellEsquerra;
    private JPanel panellCentral;
    private JPanel panellDreta;

    public BarraEstatUI() {
        inicialitzarComponents();
        configurarLayout();
        configurarEstil();
    }

    public void mostrarUsuari(String usuari) {
        netejarEsquerra();
        afegirEsquerra(EtiquetaUI.crear("Usuari: " + usuari));
    }

    public void mostrarComandes(int quantitat) {
        netejarCentral();
        afegirCentral(EtiquetaUI.crear("Comandes: " + quantitat));
    }

    public void mostrarRecordatoris(int quantitat) {
        netejarDreta();
        afegirDreta(EtiquetaUI.crear("Recordatoris: " + quantitat));
    }

    private void inicialitzarComponents() {
        panellEsquerra = new PanellUI(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panellCentral = new PanellUI(new FlowLayout(FlowLayout.CENTER, 8, 0));
        panellDreta = new PanellUI(new FlowLayout(FlowLayout.RIGHT, 8, 0));

        panellEsquerra.setOpaque(false);
        panellCentral.setOpaque(false);
        panellDreta.setOpaque(false);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        add(panellEsquerra, BorderLayout.WEST);
        add(panellCentral, BorderLayout.CENTER);
        add(panellDreta, BorderLayout.EAST);
    }

    private void configurarEstil() {
        setBorder(new EmptyBorder(6, 12, 6, 12));
        setBackground(ColorsUI.FONS);
        setForeground(ColorsUI.TEXT_FOSC);
        panellEsquerra.setFont(FontsUI.PETITA);
        panellCentral.setFont(FontsUI.PETITA);
        panellDreta.setFont(FontsUI.PETITA);
    }

    public void setEsquerra(String text) {
        panellEsquerra.removeAll();
        panellEsquerra.add(EtiquetaUI.crear(text));
        actualitzar();
    }

    public void setCentral(String text) {
        panellCentral.removeAll();
        panellCentral.add(EtiquetaUI.crear(text));
        actualitzar();
    }

    public void setDreta(String text) {
        panellDreta.removeAll();
        panellDreta.add(EtiquetaUI.crear(text));
        actualitzar();
    }

    public void afegirEsquerra(Component component) {
        panellEsquerra.add(component);
        actualitzar();
    }

    public void afegirCentral(Component component) {
        panellCentral.add(component);
        actualitzar();
    }
    public void afegirDreta(Component component) {
        panellDreta.add(component);
        actualitzar();
    }

    public void netejarEsquerra() {
        panellEsquerra.removeAll();
        actualitzar();
    }

    public void netejarCentral() {
        panellCentral.removeAll();
        actualitzar();
    }

    public void netejarDreta() {
        panellDreta.removeAll();
        actualitzar();
    }

    private void actualitzar() {
        revalidate();
        repaint();
    }
}
