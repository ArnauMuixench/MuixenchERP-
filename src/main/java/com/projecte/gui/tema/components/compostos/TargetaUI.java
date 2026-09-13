package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.Icones;
import com.projecte.gui.tema.components.basics.EtiquetaUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;

public class TargetaUI extends PanellUI {
    protected JLabel etiquetaIcona;
    protected JLabel etiquetaTitol;
    protected JLabel etiquetaValor;

    protected JPanel barraColor;

    public TargetaUI() {
        super(new BorderLayout());

        inicialitzarComponents();
        configurarLayout();
        configurarEstil();
    }

    public TargetaUI(String icona, String titol, Color color, Color text) {
        this();

        setTitol(titol);
        setIcona(icona, 32, color);
        setColorAccent(color);
        setForeground(text);
    }

    private void inicialitzarComponents() {
        etiquetaIcona = new JLabel();
        etiquetaTitol = EtiquetaUI.crearTitol("");
        etiquetaValor = EtiquetaUI.crear("");

        barraColor = new JPanel();
    }

    private void configurarLayout() {
        JPanel contingut = new JPanel();

        contingut.setOpaque(false);

        contingut.setLayout(new BoxLayout(contingut, BoxLayout.Y_AXIS));

        etiquetaIcona.setAlignmentX(Component.CENTER_ALIGNMENT);
        etiquetaTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        etiquetaValor.setAlignmentX(Component.CENTER_ALIGNMENT);

        contingut.add(etiquetaIcona);
        contingut.add(Box.createVerticalStrut(10));

        contingut.add(etiquetaTitol);
        contingut.add(Box.createVerticalGlue());

        contingut.add(etiquetaValor);

        add(barraColor, BorderLayout.NORTH);
        add(contingut, BorderLayout.CENTER);
    }

    private void configurarEstil() {
        barraColor.setPreferredSize(new Dimension(0, 6));
        barraColor.setBackground(ColorsUI.PRIMARI);
        etiquetaTitol.setFont(FontsUI.SUBTITOL);
        etiquetaValor.setFont(FontsUI.TEXT_GRAN);
        etiquetaValor.setBorder(new EmptyBorder(15, 0, 0, 0));
        setPreferredSize(new Dimension(220, 150));
    }

    public void setTitol(String titol) {
        etiquetaTitol.setText(titol);
    }

    public void setValor(String valor) {
        etiquetaValor.setText(valor);
    }

    public void setValor(int valor) {
        setValor(String.valueOf(valor));
    }

    public void setValor(long valor) {
        setValor(String.valueOf(valor));
    }

    public void setValor(BigDecimal valor) {
        if (valor == null) {
            etiquetaValor.setText("0");
            return;
        }

        etiquetaValor.setText(valor.toPlainString());
    }

    public void setIcona(String nomIcona, int mida, Color color) {
        etiquetaIcona.setIcon(Icones.carregar(nomIcona, mida, color));
    }

    public void setColorAccent(Color color) {
        barraColor.setBackground(color);
    }
}
