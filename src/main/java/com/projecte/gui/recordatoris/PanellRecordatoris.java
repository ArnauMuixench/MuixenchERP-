package com.projecte.gui.recordatoris;

import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.gui.models.TaulaRecordatoris;
import com.projecte.gui.tema.render.RendererRecordatoris;
import com.projecte.gui.tema.apis.*;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PanellRecordatoris extends JPanel {
    private final ServeiRecordatoris serveiRecordatoris;

    private JLabel etiquetaInfo;
    private JTable taula;
    private TaulaRecordatoris model;

    public PanellRecordatoris(ServeiRecordatoris serveiRecordatoris) {
        this.serveiRecordatoris = serveiRecordatoris;

        inicialitzarComponents();
        configurarLayout();
        carregarRecordatoris();

        TemaUI.aplicarPanell(this);
    }

    private void inicialitzarComponents() {
        etiquetaInfo = new JLabel();
        etiquetaInfo.setHorizontalAlignment(SwingConstants.CENTER);
        model = new TaulaRecordatoris(new ArrayList<>());
        taula = new JTable(model);

        configurarTaula();
        configurarColumnes();
        configurarCapçalera();
    }

    private void configurarTaula() {
        taula.setDefaultRenderer(Object.class, new RendererRecordatoris());

        taula.setRowHeight(32);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setFillsViewportHeight(true);

        taula.setShowGrid(false);
        taula.setIntercellSpacing(new Dimension(0, 0));
        taula.setAutoCreateRowSorter(true);

        taula.getTableHeader().setReorderingAllowed(false);
        taula.getTableHeader().setResizingAllowed(false);
    }

    private void configurarColumnes() {
        for (int i = 0; i < model.getColumnCount(); i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(model.ampladaColumna(i));
        }
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));

        JLabel titol = TemaUI.crearTitol("Recordatoris d'entrega", "recordatori.svg", 24);

        JPanel panellNord = Panells.capsalera(etiquetaInfo);
        panellNord.add(titol, BorderLayout.NORTH);
        panellNord.add(etiquetaInfo, BorderLayout.SOUTH);

        JScrollPane scroll = Taules.scroll(taula);

        TemaUI.aplicarMarge(this, 10);

        add(panellNord, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void configurarCapçalera() {
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.LEFT);

        taula.getTableHeader().setDefaultRenderer(renderer);
    }

    private void carregarRecordatoris() {
        List<Recordatori> recordatoris = serveiRecordatoris.obtenirRecordatoris();

        model.actualitzar(recordatoris);

        actualitzarNumeroRecordatoris(recordatoris.size());
    }

    private void actualitzarNumeroRecordatoris(int total) {
        etiquetaInfo.setText("Hi ha " + total + " entregues que necessiten atenció");
    }

    public void refrescar() {
        carregarRecordatoris();

        revalidate();
        repaint();
    }
}
