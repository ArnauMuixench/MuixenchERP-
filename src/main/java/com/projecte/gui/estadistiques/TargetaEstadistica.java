package com.projecte.gui.estadistiques;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TargetaEstadistica extends JPanel {
    private JLabel etiquetaTitol;
    private JLabel etiquetaValor;

    public  TargetaEstadistica(String titol, String valor) {
        etiquetaTitol = new JLabel(titol);
        etiquetaValor = new JLabel(valor);

        inicialitzar();
    }

    private void inicialitzar() {
        setLayout(new BorderLayout());
        setOpaque(true);
        setBackground(ColorsUI.FONS_FORMULARI);
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ColorsUI.BORDA, 1, true), new EmptyBorder(15, 15, 15, 15)));

        configurarEtiquetaTitol();
        configurarEtiquetaValor();

        add(etiquetaTitol, BorderLayout.NORTH);
        add(etiquetaValor, BorderLayout.CENTER);

        setPreferredSize(new Dimension(230, 130));
    }

    private void configurarEtiquetaTitol() {
        etiquetaTitol.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaTitol.setFont(new Font("SansSerif", Font.BOLD, 15));
        etiquetaTitol.setForeground(ColorsUI.TEXT_FOSC);
        etiquetaTitol.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
    }

    private void configurarEtiquetaValor() {
        etiquetaValor.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaValor.setFont(new Font("SansSerif", Font.BOLD, 32));
        etiquetaValor.setForeground(ColorsUI.PRIMARI);
        etiquetaValor.setVerticalAlignment(SwingConstants.CENTER);
    }

    public void setValor(String valor) {
        etiquetaValor.setText(valor);
    }

    public String getValor() {
        return etiquetaValor.getText();
    }

    public void setTitol(String titol) {
        etiquetaTitol.setText(titol);
        setToolTipText(titol);
    }

    public String getTitol() {
        return etiquetaTitol.getText();
    }
}
