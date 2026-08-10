package com.projecte.gui.models;

import com.projecte.classes.recordatoris.Recordatori;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TaulaRecordatoris extends AbstractTableModel {
    private static final String[] COLUMNES = {"Prioritat", "Client", "Data d'entrega", "Dies restants", "Missatge"};

    private static final int COL_PRIORITAT = 0;
    private static final int COL_CLIENT = 1;
    private static final int COL_DATA = 2;
    private static final int COL_DIES = 3;
    private static final int COL_MISSATGE = 4;

    private final List<Recordatori> dades;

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
        Recordatori recordatori = getRecordatoriAt(fila);

        return switch (columna) {
            case COL_PRIORITAT -> recordatori.getPrioritat();
            case COL_CLIENT -> recordatori.getClient().getNomClient();
            case COL_DATA -> recordatori.getDataEntrega().format(FORMAT);
            case COL_DIES -> recordatori.getDiesRestants();
            case COL_MISSATGE -> recordatori.getMissatge();
            default -> "";
        };
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return switch (columna) {
            case COL_PRIORITAT, COL_CLIENT, COL_DATA, COL_MISSATGE -> String.class;
            case COL_DIES -> Long.class;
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
        return dades.get(fila);
    }

    public List<Recordatori> getRecordatoris() {
        return List.copyOf(dades);
    }

    public int ampladaColumna(int columna) {
        return switch (columna) {
            case COL_PRIORITAT -> 90;
            case COL_CLIENT -> 220;
            case COL_DATA -> 120;
            case COL_DIES -> 90;
            case COL_MISSATGE -> 420;
            default -> 100;
        };
    }
}
