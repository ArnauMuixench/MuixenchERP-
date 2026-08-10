package com.projecte.gui.tema.apis;

import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.tema.render.RenderEstatComanda;
import com.projecte.gui.tema.render.RenderPreu;
import com.projecte.gui.tema.render.RendererPrioritatComanda;

import javax.swing.*;
import javax.swing.table.TableModel;
import java.awt.*;

public final class Taules {
    private static final RenderPreu RENDER_PREU = new RenderPreu();
    private static final RenderEstatComanda RENDER_ESTAT = new RenderEstatComanda();

    private Taules() {}

    public static JTable crear() {
        JTable taula = new JTable();
        TemaUI.aplicarTaula(taula);

        return taula;
    }

    public static JTable crear(TableModel model) {
        JTable taula = new JTable(model);
        TemaUI.aplicarTaula(taula);

        return taula;
    }

    public static JScrollPane scroll(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        TemaUI.aplicarScroll(scroll);

        return scroll;
    }

    public static JScrollPane scroll(Component component, int increment) {
        JScrollPane scroll = scroll(component);
        scroll.getVerticalScrollBar().setUnitIncrement(increment);

        return scroll;
    }

    public static void aplicarRenderPreu(JTable taula, int... columnes) {
        for (int columna : columnes) {
            taula.getColumnModel().getColumn(columna).setCellRenderer(RENDER_PREU);
        }
    }

    public static void aplicarRenderEstat(JTable taula, int columna) {
        taula.getColumnModel().getColumn(columna).setCellRenderer(RENDER_ESTAT);
    }

    public static void aplicarRenderPrioritat(JTable taula, TaulaClients model, int columna) {
        RendererPrioritatComanda prioritat = new RendererPrioritatComanda(model);

        taula.getColumnModel().getColumn(columna).setCellRenderer(prioritat);
    }

    public static void amplades(JTable taula, int... amplades) {
        for (int i = 0; i < amplades.length; i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(amplades[i]);
        }
    }
}
