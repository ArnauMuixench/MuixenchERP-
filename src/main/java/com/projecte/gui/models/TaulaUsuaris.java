package com.projecte.gui.models;

import com.projecte.classes.Usuari;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaulaUsuaris extends AbstractTableModel {
    private final List<Usuari> usuaris;

    private static final int COL_ID = 0;
    private static final int COL_NOM = 1;
    private static final int COL_CORREU = 2;
    private static final int COL_ROL = 3;
    private static final int COL_ESTAT = 4;

    private static final String VALIDAT = "Validat";
    private static final String NO_VALIDAT = "No validat";

    private static final String[] COLUMNES = {
            "ID", "Nom usuari", "Correu electrònic", "Rol", "Estat"
    };

    public TaulaUsuaris(List<Usuari> usuaris) {
        this.usuaris = usuaris;
    }

    @Override
    public int getRowCount() {
        return usuaris.size();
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
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuari usuari = usuaris.get(rowIndex);

        return switch (columnIndex) {
            case COL_ID -> usuari.getId();
            case COL_NOM -> usuari.getNomUsuari();
            case COL_CORREU -> usuari.getCorreuElectronic();
            case COL_ROL -> usuari.getRol();
            case COL_ESTAT -> usuari.isValidat() ? VALIDAT : NO_VALIDAT;
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return switch (columna) {
            case COL_ID
                    -> Integer.class;
            default -> String.class;
        };
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    public void actualitzar(List<Usuari> nousUsuaris) {
        usuaris.clear();
        if (nousUsuaris != null) {
            usuaris.addAll(nousUsuaris);
        }
        fireTableDataChanged();
    }

    public Usuari getUsuariAt(int row) {
        if (row < 0 || row >= usuaris.size()) {
            return null;
        }

        return usuaris.get(row);
    }

    public List<Usuari> getUsuaris() {
        return usuaris;
    }
}
