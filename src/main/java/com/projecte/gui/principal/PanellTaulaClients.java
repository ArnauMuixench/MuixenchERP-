package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.render.RenderEstatComanda;
import com.projecte.gui.tema.ColorsUI;
import com.projecte.gui.render.RendererPrioritatComanda;
import com.projecte.gui.tema.RenderPreu;
import lombok.Getter;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Getter
public class PanellTaulaClients extends JPanel {
    private JTable taula;
    private TaulaClients model;
    private RendererPrioritatComanda prioritatComanda;

    private final RenderPreu renderPreu = new RenderPreu();
    private final RenderEstatComanda estatComanda = new RenderEstatComanda();

    public PanellTaulaClients() {
        setLayout(new BorderLayout());
        model = new TaulaClients(new ArrayList<>());
        taula = new JTable(model);

        prioritatComanda = new RendererPrioritatComanda(model);

        configurarLayout();
        configurarColumnes();
        configurarRenderers();
        configurarTaula();
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JScrollPane scroll = new JScrollPane(taula);

        add(scroll, BorderLayout.CENTER);
    }

    private void configurarTaula() {
        taula.setAutoCreateRowSorter(true);

        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        taula.setRowHeight(30);

        taula.setShowHorizontalLines(true);
        taula.setShowVerticalLines(false);

        taula.getTableHeader().setReorderingAllowed(false);

        taula.setSelectionBackground(ColorsUI.PRIMARI);
        taula.setSelectionForeground(ColorsUI.TEXT_CLAR);
    }

    public void carregarClients(List<Client> clients) {
        model.actualitzar(clients);
    }

    public Client getClientSeleccionat() {
        int filaVista = taula.getSelectedRow();

        if (filaVista == -1) {
            return null;
        }

        int filaModel = taula.convertColumnIndexToModel(filaVista);

        return model.getClientAt(filaModel);
    }

    public void netejarSeleccio() {
        taula.clearSelection();
    }

    public boolean hiHaSeleccio() {
        return taula.getSelectedRow() != -1;
    }

    private void configurarColumnes() {
        taula.getColumnModel().getColumn(0).setPreferredWidth(50);
        taula.getColumnModel().getColumn(1).setPreferredWidth(130);
        taula.getColumnModel().getColumn(2).setPreferredWidth(110);
        taula.getColumnModel().getColumn(3).setPreferredWidth(90);
        taula.getColumnModel().getColumn(4).setPreferredWidth(80);
        taula.getColumnModel().getColumn(5).setPreferredWidth(100);
        taula.getColumnModel().getColumn(6).setPreferredWidth(120);
        taula.getColumnModel().getColumn(7).setPreferredWidth(105);
        taula.getColumnModel().getColumn(8).setPreferredWidth(85);
        taula.getColumnModel().getColumn(9).setPreferredWidth(110);
        taula.getColumnModel().getColumn(10).setPreferredWidth(110);
        taula.getColumnModel().getColumn(11).setPreferredWidth(110);
        taula.getColumnModel().getColumn(12).setPreferredWidth(110);
        taula.getColumnModel().getColumn(13).setPreferredWidth(85);
    }

    private void configurarRenderers() {
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);

        taula.getColumnModel().getColumn(0).setCellRenderer(estatComanda);
        taula.getColumnModel().getColumn(2).setCellRenderer(prioritatComanda);
        taula.getColumnModel().getColumn(5).setCellRenderer(renderPreu);
        taula.getColumnModel().getColumn(6).setCellRenderer(renderPreu);
        taula.getColumnModel().getColumn(7).setCellRenderer(renderPreu);
        taula.getColumnModel().getColumn(9).setCellRenderer(centre);
        taula.getColumnModel().getColumn(10).setCellRenderer(centre);
        taula.getColumnModel().getColumn(11).setCellRenderer(centre);
        taula.getColumnModel().getColumn(12).setCellRenderer(centre);
        taula.getColumnModel().getColumn(13).setCellRenderer(estatComanda);
    }
}
