package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class PanellDividitUI extends JSplitPane {
    public PanellDividitUI() {
        super();
        configurar();
    }

    public PanellDividitUI(int orientacio) {
        super(orientacio);
        configurar();
    }

    public PanellDividitUI(int orientacio, Component esquerra, Component dreta) {
        super(orientacio, esquerra, dreta);
        configurar();
    }

    public static PanellDividitUI horitzontal(Component esquerra, Component dreta) {
        return new PanellDividitUI(JSplitPane.HORIZONTAL_SPLIT, esquerra, dreta);
    }

    public static PanellDividitUI vertical(Component superior, Component inferior) {
        return new PanellDividitUI(JSplitPane.VERTICAL_SPLIT, superior, inferior);
    }

    private void configurar() {
        setContinuousLayout(true);
        setOneTouchExpandable(true);
        setDividerSize(8);
        setBorder(new EmptyBorder(0, 0, 0, 0));
        setBackground(ColorsUI.FONS);
        setResizeWeight(0.50);
    }

    public void establirPosicio(int posicio) {
        setDividerLocation(posicio);
    }

    public void establirProporcio(double proporcio) {
        setResizeWeight(proporcio);
    }
}
