package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.gui.models.TaulaUsuaris;

import com.projecte.gui.tema.ColorsUI;
import com.projecte.gui.tema.TemaUI;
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
    private List<Usuari> dades;

    public PanellGestioUsuaris() {
        inicialitzarComponents();
        configurarTaula();
        configurarLayout();
    }

    private void inicialitzarComponents() {
        dades = new ArrayList<>();
        model = new TaulaUsuaris(dades);
        taula = new JTable(model);

        titol = new JLabel("Usuaris registrats");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 20));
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
        taula.getColumnModel().getColumn(0).setPreferredWidth(50);
        taula.getColumnModel().getColumn(1).setPreferredWidth(180);
        taula.getColumnModel().getColumn(2).setPreferredWidth(180);
        taula.getColumnModel().getColumn(3).setPreferredWidth(120);
    }

    public void carregarUsuaris(List<Usuari> usuaris) {
        model.actualitzar(usuaris);
    }

    public Usuari getUsuariSeleccionat() {
        int fila = taula.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        int filaModel = taula.convertRowIndexToModel(fila);

        return model.getAt(filaModel);
    }

    public void netejarSeleccio() {
        taula.clearSelection();
    }

    public boolean hiHaSeleccio() {
        return taula.getSelectedRow() != -1;
    }
}
