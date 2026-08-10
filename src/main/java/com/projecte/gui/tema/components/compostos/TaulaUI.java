package com.projecte.gui.tema.components.compostos;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public final class TaulaUI extends JTable {
    public TaulaUI(DefaultTableModel model) {
        super(model);

        configurarAspecte();
    }

    private void configurarAspecte() {
        setRowHeight(32);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setAutoCreateRowSorter(true);
        setFillsViewportHeight(true);
        setShowGrid(false);
        setIntercellSpacing(new Dimension(0, 0));
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setResizingAllowed(true);
        getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        getTableHeader().setBackground(ColorsUI.PRIMARI);
        getTableHeader().setForeground(ColorsUI.TEXT_CLAR);
        setFont(new Font("Segoe UI", Font.PLAIN, 13));
        setSelectionBackground(ColorsUI.TEXT_PRINCIPAL);
        setSelectionForeground(ColorsUI.TEXT_CLAR);

        configurarCapsalera();
        configurarRenderers();
    }

    private void configurarCapsalera() {
        JTableHeader capsalera = new JTableHeader();
        capsalera.setReorderingAllowed(false);
        capsalera.setResizingAllowed(true);
        capsalera.setBackground(ColorsUI.PRIMARI);
        capsalera.setForeground(ColorsUI.TEXT_CLAR);
        capsalera.setFont(new Font("Segoe UI", Font.BOLD, 13));
        capsalera.setPreferredSize(new Dimension(0, 36));
    }

    private void configurarRenderers() {
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        renderer.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        setDefaultRenderer(Object.class, renderer);
    }

    public static void configurarTaula(JTable taula) {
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

    public static void configurarAmplades(JTable taula, int... amplades) {
        for (int i = 0; i < amplades.length; i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(amplades[i]);
        }
    }

    public static void aplicarRenderer(JTable taula, TableCellRenderer renderer, int... columnes) {
        for (int columna : columnes) {
            taula.getColumnModel().getColumn(columna).setCellRenderer(renderer);
        }
    }
}
