package com.projecte.gui.models;

import com.projecte.classes.Client;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.List;

public class TaulaClients extends AbstractTableModel{
    private final List<Client> dades;

    private static final String[] COLUMNES = {
            "ID", "Nom client", "Plataforma", "Servei", "País",
            "Benefici net", "Hores", "Rebuda", "Prevista", "Entrega", "Estat"
    };

    private static final int COL_ID = 0;
    private static final int COL_NOM = 1;
    private static final int COL_PLATAFORMA = 2;
    private static final int COL_SERVEI = 3;
    private static final int COL_PAIS = 4;
    private static final int COL_BEN_NET = 5;
    private static final int COL_HORES = 6;
    private static final int COL_REBUDA = 7;
    private static final int COL_PREVISTA = 8;
    private static final int COL_ENTREGA = 9;
    private static final int COL_ESTAT = 10;
    private static final int COL_PRIORITAT = 11;

    public TaulaClients(List<Client> dades) {
        this.dades = dades;
    }

    public void actualitzar(List<Client> clients) {
        dades.clear();
        dades.addAll(clients);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return dades.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNES.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNES[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case COL_ID, COL_HORES -> Integer.class;
            case COL_BEN_NET -> String.class;
            case COL_REBUDA, COL_PREVISTA, COL_ENTREGA -> java.time.LocalDate.class;
            default -> Object.class;
        };
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Client client = dades.get(rowIndex);

        return switch (columnIndex) {
            case COL_ID -> client.getId();
            case COL_NOM -> client.getNomClient();
            case COL_PLATAFORMA -> client.getContacte();
            case COL_SERVEI -> client.getServeiSolicitat();
            case COL_PAIS -> client.getPais();
            case COL_BEN_NET -> obtenirPreuFormatejat(client);
            case COL_HORES -> client.getNumHoresTreballades();
            case COL_REBUDA -> client.getDataRebuda();
            case COL_PREVISTA -> client.getDataEntregaPrevista();
            case COL_ENTREGA -> client.getDataEntregaFinal();
            case COL_ESTAT -> client.getEstat();
            case COL_PRIORITAT -> client.getPrioritat();
            default -> null;
        };
    }

    private String obtenirPreuFormatejat(Client client) {
        if (client.getDivisa() == null) {
            return "-";
        }

        BigDecimal preu = client.getBeneficiNet();
        if (preu == null || preu.signum() == 0) {
            return "-";
        }

        String simbol = client.getDivisa().getSimbol();
        String preuFormatat = String.format("%,.2f", preu).replace(',', 'X').replace('X', '.');

        return preuFormatat + " " + simbol;
    }

    public Client getClientAt(int row) {
        return dades.get(row);
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    public List<Client> getClients() {
        return List.copyOf(dades);
    }
}
