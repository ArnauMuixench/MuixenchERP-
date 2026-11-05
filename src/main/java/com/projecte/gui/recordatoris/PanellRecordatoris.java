package com.projecte.gui.recordatoris;

import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.gui.models.TaulaRecordatoris;
import com.projecte.gui.tema.components.basics.EtiquetaUI;
import com.projecte.gui.tema.render.RendererRecordatoris;
import com.projecte.gui.tema.apis.*;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;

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

        etiquetaInfo.setOpaque(false);
        etiquetaInfo.setBackground(null);

        model = new TaulaRecordatoris(new ArrayList<>());
        taula = new JTable(model);

        configurarTaula();
        configurarColumnes();
        configurarCapçalera();
    }

    private void configurarTaula() {
        taula.setDefaultRenderer(Object.class, new RendererRecordatoris());
        taula.setDefaultRenderer(String.class, new RendererRecordatoris());
        taula.setDefaultRenderer(Long.class, new RendererRecordatoris());

        taula.setRowHeight(35);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setFillsViewportHeight(true);

        taula.setShowGrid(false);
        taula.setIntercellSpacing(new Dimension(0, 0));
        taula.setAutoCreateRowSorter(true);

        taula.getTableHeader().setReorderingAllowed(false);
        taula.getTableHeader().setResizingAllowed(false);
    }

    private void configurarColumnes() {
        int[] amplades = {185, 215, 165, 140, 540};
        for (int i = 0; i < model.getColumnCount(); i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(amplades[i]);
            taula.getColumnModel().getColumn(i).setMinWidth(amplades[i]);
            taula.getColumnModel().getColumn(i).setMaxWidth(amplades[i] + 50);
        }
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panellSuperior = new JPanel(new GridBagLayout());
        panellSuperior.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel titol = TemaUI.crearTitol("Recordatoris d'entrega", "recordatori.svg", 22);
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        panellSuperior.add(titol, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        panellSuperior.add(etiquetaInfo, gbc);

        JScrollPane scroll = new JScrollPane(taula);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        taula.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(panellSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!SwingUtilities.isDescendingFrom(e.getComponent(), taula)) {
                    taula.clearSelection();
                }
            }
        });
    }

    private void configurarCapçalera() {
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        taula.getTableHeader().setDefaultRenderer(renderer);
        taula.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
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

    public void desSeleccionarTot() {
        if (taula != null) taula.clearSelection();
    }
}
