package com.projecte.gui.dashboard;

import com.projecte.classes.Client;
import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.servei.dtos.DashboardDTO;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.compostos.TaulaUI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.SwingUtilities;

public class PanellResumDashboard extends JPanel {
    private JTable taulaProperesEntregues;
    private JTable taulaUrgents;

    private DefaultTableModel modelEntregues;
    private DefaultTableModel modelUrgents;

    public PanellResumDashboard() {
        inicialitzarComponents();
        configurarLayout();
    }

    private void inicialitzarComponents() {
        modelEntregues = new DefaultTableModel(
                new String[]{
                        "Client",
                        "Entrega",
                        "Prioritat"
                }, 0);

        modelUrgents = new DefaultTableModel(
                new String[]{
                        "Client",
                        "Dies",
                        "Prioritat"
                }, 0);

        taulaProperesEntregues = new TaulaUI(modelEntregues);
        taulaUrgents = new TaulaUI(modelUrgents);
    }

    private DefaultTableModel crearModel(String... columnes) {
        return new DefaultTableModel(columnes, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JSplitPane dividit = Panells.dividitHoritzontal(crearPanellEntregues(), crearPanellUrgents(), 1);

        add(dividit, BorderLayout.CENTER);
    }

    private JPanel crearPanellEntregues() {
        JPanel panell = new JPanel(new BorderLayout());
        panell.setBorder(BorderFactory.createTitledBorder("Properes entregues"));
        panell.add(new JScrollPane(taulaProperesEntregues));

        panell.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!SwingUtilities.isDescendingFrom(e.getComponent(), taulaProperesEntregues)) {
                    taulaProperesEntregues.clearSelection();
                }
            }
        });

        return panell;
    }

    private JPanel crearPanellUrgents() {
        JPanel panell = new JPanel(new BorderLayout());
        panell.setBorder(BorderFactory.createTitledBorder("Entregues urgents"));

        JScrollPane scroll = Panells.scroll(taulaUrgents);

        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        panell.add(scroll, BorderLayout.CENTER);

        panell.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!SwingUtilities.isDescendingFrom(e.getComponent(), taulaUrgents)) {
                    taulaUrgents.clearSelection();
                }
            }
        });

        return panell;
    }

    public void actualitzar(DashboardDTO dto) {
        if (dto == null) {
            return;
        }

        actualitzarEntregues(dto);
        actualitzarUrgents(dto);
    }

    private void actualitzarEntregues(DashboardDTO dto) {
        modelEntregues.setRowCount(0);

        if (dto.getProperesEntregues() == null) {
            return;
        }

        for (Client client : dto.getProperesEntregues()) {
            modelEntregues.addRow(new Object[] {
                    client.getNomClient(),
                    client.getDataEntregaPrevista(),
                    client.getPrioritat()
            });
        }
    }

    private void actualitzarUrgents(DashboardDTO dto) {
        modelUrgents.setRowCount(0);

        if (dto.getRecordatorisUrgents() == null) {
            return;
        }

        for (Recordatori recordatori : dto.getRecordatorisUrgents()) {
            modelUrgents.addRow(new Object[]{
                    recordatori.getClient().getNomClient(),
                    recordatori.getDiesRestants(),
                    recordatori.getPrioritat()
            });
        }
    }

    public void desseleccionarTaules() {
        if (taulaProperesEntregues != null) taulaProperesEntregues.clearSelection();
        if (taulaUrgents != null) taulaUrgents.clearSelection();
    }
}
