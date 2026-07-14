package com.projecte.gui.models;

import com.projecte.classes.Client;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaulaClients extends AbstractTableModel{
    private final List<Client> dades;

    private static final int COL_ID = 0;
    private static final int COL_NOM = 1;
    private static final int COL_PLATAFORMA = 2;
    private static final int COL_SERVEI = 3;
    private static final int COL_PAIS = 4;
    private static final int COL_EURO = 5;
    private static final int COL_USD = 6;
    private static final int COL_MXN = 7;
    private static final int COL_HORES = 8;
    private static final int COL_TOTAL_HORES = 9;
    private static final int COL_REBUDA = 10;
    private static final int COL_PREVISTA = 11;
    private static final int COL_ENTREGA = 12;
    private static final int COL_ESTAT = 13;

    private final String[] columnes = {
            "ID", "Nom client", "Plataforma", "Servei", "País",
            "Preu (€)", "Preu (US$)", "Preu (MX$)", "Hores",
            "Total hores", "Rebuda", "Prevista", "Entrega", "Estat"
    };

    public void actualitzar(List<Client> clients) {
        dades.clear();
        dades.addAll(clients);
        fireTableDataChanged();
    }

    public TaulaClients(List<Client> dades) {
        this.dades = dades;
    }

    @Override
    public int getRowCount() {
        return dades.size();
    }

    @Override
    public int getColumnCount() {
        return columnes.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnes[column];
    }

    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case COL_ID -> Integer.class;
            case COL_EURO, COL_USD, COL_MXN, COL_TOTAL_HORES -> java.math.BigDecimal.class;
            case COL_HORES -> Integer.class;
            case COL_REBUDA, COL_PREVISTA, COL_ENTREGA -> java.time.LocalDate.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Client c = dades.get(rowIndex);

        return switch (columnIndex) {
            case COL_ID -> c.getId();
            case COL_NOM -> c.getNomClient();
            case COL_PLATAFORMA -> c.getContacte();
            case COL_SERVEI -> c.getServeiSolicitat();
            case COL_PAIS -> c.getPais();
            case COL_EURO -> c.getPreuEuros();
            case COL_USD -> c.getPreuUSD();
            case COL_MXN -> c.getPreuMXN();
            case COL_HORES -> c.getNumHoresTreballades();
            case COL_TOTAL_HORES -> c.getPreuTotalHores();
            case COL_REBUDA -> c.getDataRebuda();
            case COL_PREVISTA -> c.getDataEntregaPrevista();
            case COL_ENTREGA -> c.getDataEntregaFinal();
            case COL_ESTAT -> c.getEstat();
            default -> null;
        };
    }

    public Client getClientAt(int row) {
        return dades.get(row);
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    public List<Client> getClients() {
        return dades;
    }
}
