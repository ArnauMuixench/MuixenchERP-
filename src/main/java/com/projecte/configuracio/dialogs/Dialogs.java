package com.projecte.configuracio.dialogs;

import javax.swing.*;
import java.awt.*;

public class Dialogs {
    private static final String TITOL_INFO = "Informació";
    private static final String TITOL_ERROR = "Error";
    private static final String TITOL_AVIS = "Atenció";
    private static final String TITOL_CONFIRMACIO = "Confirmació";

    private  Dialogs() {}

    public static void info(Component parent, String missatge) {
        mostrarMissatge(parent, TITOL_INFO, missatge, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(Component parent, Exception ex) {
        String missatge = ""; //Variable String per a emmagatzemar el missatge.

        if (ex != null) {
            missatge = ex.getMessage();
        }

        if (missatge == null || missatge.isBlank()) {
            missatge = "S'ha produit un error inesperat";
        }

        mostrarMissatge(parent, TITOL_ERROR, missatge, JOptionPane.ERROR_MESSAGE);
    }

    public static void error(Component parent, String missatge) {
        mostrarMissatge(parent, TITOL_ERROR, missatge, JOptionPane.ERROR_MESSAGE);
    }

    public static void avis(Component parent, String missatge) {
        mostrarMissatge(parent, TITOL_AVIS, missatge, JOptionPane.WARNING_MESSAGE);
    }

    public static boolean confirmar(Component parent, String missatge) {

        return JOptionPane.showConfirmDialog(parent, missatge, TITOL_CONFIRMACIO, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private static void mostrarMissatge(Component parent, String titol, String missatge, int tipus) {
        JOptionPane.showMessageDialog(parent, missatge, titol, tipus);
    }
}
