package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.compostos.PanellUI;
import com.projecte.gui.tema.components.compostos.TaulaUI;
import com.projecte.gui.tema.render.RenderEstatComanda;
import com.projecte.gui.tema.render.RendererPrioritatComanda;
import com.projecte.gui.tema.render.RenderPreu;
import lombok.Getter;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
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
        TaulaUI.configurarTaula(taula);
        TaulaUI.configurarAmplades(taula, AMPLADES);
        configurarRenderers();
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        add(Panells.scroll(taula), BorderLayout.CENTER);
    }

    public void actualitzar(List<Client> clients) {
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

    private void configurarRenderers() {
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);

        TaulaUI.aplicarRenderer(taula, renderPreu, 5, 6, 7);
        TaulaUI.aplicarRenderer(taula, estatComanda, 0, 13);
        TaulaUI.aplicarRenderer(taula, centre, 9, 10, 11, 12);
        TaulaUI.aplicarRenderer(taula, prioritatComanda, 2);
    }
}
