package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.render.RenderEstatComanda;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.render.RendererPrioritatComanda;
import com.projecte.gui.render.RenderPreu;
import lombok.Getter;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Getter
public class PanellTaulaClients extends JPanel {
    private final JTable taula;
    private final TaulaClients model;
    private final RendererPrioritatComanda prioritatComanda;

    private final RenderPreu renderPreu = new RenderPreu();
    private final RenderEstatComanda estatComanda = new RenderEstatComanda();

    private static final int[] AMPLADES = {50, 130, 110, 90, 80, 100, 120, 110, 85, 110, 110, 110, 110, 85};

    public PanellTaulaClients() {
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

        int filaModel = taula.convertRowIndexToModel(filaVista);

        return model.getClientAt(filaModel);
    }

    public void netejarSeleccio() {
        taula.clearSelection();
    }

    public boolean hiHaSeleccio() {
        return taula.getSelectedRow() != -1;
    }

    private void configurarColumnes() {
        for (int i = 0; i < AMPLADES.length; i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(AMPLADES[i]);
        }
    }

    private void configurarRenderers() {
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);

        aplicarRenderer(renderPreu, 5, 6, 7);
        aplicarRenderer(estatComanda, 0, 13);
        aplicarRenderer(centre, 9, 10, 11, 12);
        aplicarRenderer(prioritatComanda, 2);
    }

    private void aplicarRenderer(TableCellRenderer renderer, int... columnes) {
        for (int columna : columnes) {
            taula.getColumnModel().getColumn(columna).setCellRenderer(renderer);
        }
    }
}
