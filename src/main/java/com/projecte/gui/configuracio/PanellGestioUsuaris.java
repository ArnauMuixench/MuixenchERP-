package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.gui.models.TaulaUsuaris;

import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.TemaUI;
import lombok.Getter;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

@Getter
public class PanellGestioUsuaris extends JPanel {
    private JLabel titol;
    private JTable taula;
    private TaulaUsuaris model;

    public PanellGestioUsuaris() {
        inicialitzarComponents();
        configurarTaula();
        configurarLayout();
    }

    private void inicialitzarComponents() {
        model = new TaulaUsuaris(new ArrayList<>());
        taula = new JTable(model);

        titol = TemaUI.crearEtiqueta("Usuaris registrats");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(FontsUI.TITOL);
    }

    private void configurarTaula() {
        taula.setAutoCreateRowSorter(true);
        taula.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        taula.setSelectionBackground(ColorsUI.PRIMARI);
        taula.setSelectionForeground(Color.WHITE);

        configurarColumnes();

        TemaUI.aplicarTaula(taula);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        TemaUI.aplicarPanell(this);
        TemaUI.aplicarEtiqueta(titol);

        JScrollPane scroll = new JScrollPane(taula);

        TemaUI.aplicarScroll(scroll);

        add(titol, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void configurarColumnes() {
        int[] amplades = {50, 180, 180, 120};

        for (int i = 0; i < amplades.length; i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(amplades[i]);
        }
    }

    public void carregarUsuaris(List<Usuari> usuaris) {
        model.actualitzar(usuaris);
    }

    public Usuari getUsuariSeleccionat() {
        int fila = taula.getSelectedRow();

        return fila == -1 ? null : model.getUsuariAt(taula.convertRowIndexToModel(fila));
    }

    public void netejarSeleccio() {
        taula.clearSelection();
    }

    public boolean hiHaSeleccio() {
        return taula.getSelectedRow() != -1;
    }
}
