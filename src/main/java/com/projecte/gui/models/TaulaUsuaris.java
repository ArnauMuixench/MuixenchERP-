package com.projecte.gui.models;

import com.projecte.classes.Usuari;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaulaUsuaris extends AbstractTableModel {
    private final List<Usuari> usuaris;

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
            case 0 -> usuari.getId();
            case 1 -> usuari.getNomUsuari();
            case 2 -> usuari.getCorreuElectronic();
            case 3 -> usuari.getRol();
            case 4 -> usuari.isValidat() ? "Validat" : "No validat";
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return switch (columna) {
            case 0 -> Integer.class;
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

    public Usuari getAt(int row) {
        if (row < 0 || row >= usuaris.size()) {
            return null;
        }

        return usuaris.get(row);
    }

    public List<Usuari> getUsuaris() {
        return usuaris;
    }
}
