package com.projecte.gui.models;

import com.projecte.classes.recordatoris.Recordatori;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TaulaRecordatoris extends AbstractTableModel {
    private static final String[] COLUMNES = {"Prioritat", "Client", "Data d'entrega", "Dies restants", "Missatge"};

    private List<Recordatori> dades;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TaulaRecordatoris(List<Recordatori> dades) {
        this.dades = dades;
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
    public String getColumnName(int columna) {
        return COLUMNES[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Recordatori recordatori = dades.get(fila);

        return switch (columna) {
            case 0 -> recordatori.getPrioritat();
            case 1 -> recordatori.getClient().getNomClient();
            case 2 -> recordatori.getDataEntrega().format(FORMAT);
            case 3-> recordatori.getDiesRestants();
            case 4 -> recordatori.getMissatge();
            default -> "";
        };
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return switch (columna) {
            case 3 -> Long.class;
            default -> Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    public void actualitzar(List<Recordatori> recordatoris) {
        dades.clear();

        if (recordatoris != null) {
            dades.addAll(recordatoris);
        }

        fireTableDataChanged();
    }

    public Recordatori getRecordatoriAt(int fila) {
        if (fila < 0 || fila >= dades.size()) {
            return null;
        }

        return dades.get(fila);
    }

    public List<Recordatori> getRecordatoris() {
        return dades;
    }

    public int ampladaColumna(int columna) {
        return switch (columna) {
            case 0 -> 90;
            case 1 -> 220;
            case 2 -> 120;
            case 3 -> 90;
            case 4 -> 420;
            default -> 100;
        };
    }
}
