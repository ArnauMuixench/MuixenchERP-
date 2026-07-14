package com.projecte.gui.recordatoris;

import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.daos.servei.ServeiRecordatoris;
import com.projecte.gui.models.TaulaRecordatoris;
import com.projecte.gui.render.RendererRecordatoris;
import com.projecte.gui.tema.TemaUI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PanellRecordatoris extends JPanel {
    private final ServeiRecordatoris serveiRecordatoris;

    private JLabel etiquetaInfo;
    private JTable taula;
    private TaulaRecordatoris model;

    public PanellRecordatoris() {
        serveiRecordatoris = new ServeiRecordatoris();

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
        taula.setDefaultRenderer(Object.class, new RendererRecordatoris());
        taula.setRowHeight(32);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setFillsViewportHeight(true);

        for (int i = 0; i < model.getColumnCount(); i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(model.ampladaColumna(i));
        }

        taula.setShowGrid(false);
        taula.setIntercellSpacing(new Dimension(0, 0));
        taula.setAutoCreateRowSorter(true);

        taula.getTableHeader().setReorderingAllowed(false);
        taula.getTableHeader().setResizingAllowed(false);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));

        JPanel panellNord = new JPanel(new BorderLayout());
        TemaUI.aplicarPanell(panellNord);
        panellNord.add(etiquetaInfo, BorderLayout.CENTER);

        JScrollPane scroll = new JScrollPane(taula);
        TemaUI.aplicarScroll(scroll);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(panellNord, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void carregarRecordatoris() {
        List<Recordatori> recordatoris = serveiRecordatoris.obtenirRecordatoris();

        model.actualitzar(recordatoris);

        etiquetaInfo.setText("Hi ha " + recordatoris.size() + " entregues que necessiten atenció");
    }

    public void refrescar() {
        carregarRecordatoris();

        revalidate();
        repaint();
    }
}
