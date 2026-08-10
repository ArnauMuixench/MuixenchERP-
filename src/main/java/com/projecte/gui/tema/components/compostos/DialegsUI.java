package com.projecte.gui.tema.components.compostos;

import javax.swing.*;
import java.awt.*;

public final class DialegsUI {
    private static final String INFORMACIO = "Informació";
    private static final String ERROR = "Error";
    private static final String AVIS = "Avís";
    private static final String CONFIRMACIO = "Confirmació";

    private DialegsUI() {}

    public static void info(Component pare, String missatge) {
        mostrar(pare, missatge, INFORMACIO, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void avis(Component pare, String missatge) {
        mostrar(pare, missatge, AVIS, JOptionPane.WARNING_MESSAGE);
    }

    public static void error(Component pare, String missatge) {
        mostrar(pare, missatge, ERROR, JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmacio(Component pare, String missatge) {
        return JOptionPane.showConfirmDialog(pare, missatge, CONFIRMACIO, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private static void mostrar(Component pare, String missatge, String titol, int tipus) {
        JOptionPane.showMessageDialog(pare, missatge, titol, tipus);
    }

    public static void clientDesat(Component pare) {
        info(pare, "Client desat correctament");
    }

    public static void clientModificat(Component pare) {
        info(pare, "Client modificat correctament");
    }

    public static void clientEliminat(Component pare) {
        info(pare, "Client eliminat correctament");
    }

    public static void usuariModificat(Component pare) {
        info(pare, "Usuari modificat correctament");
    }

    public static void usuariEliminat(Component pare) {
        info(pare, "Usuari eliminat correctament");
    }

    public static void usuariConvertitAAdmin(Component pare) {
        info(pare, "L'usuari ja és administrador");
    }

    public static void convertitAUsuari(Component pare) {
        info(pare, "L'usuari ja no és administrador");
    }

    public static void errorAlDesarClient(Component pare) {
        error(pare, "Error al desar el client");
    }

    public static void errorAlModificarClient(Component pare) {
        error(pare, "Error al modificar el client");
    }

    public static void errorAlEliminarClient(Component pare) {
        error(pare, "Error al eliminar el client");
    }

    public static void errorAlModificarUsuari(Component pare) {
        error(pare, "Error al modificar l'usuari");
    }

    public static void errorAlEliminarUsuari(Component pare) {
        error(pare, "Error al eliminar l'usuari");
    }

    public static void errorAlConvertirAAdmin(Component pare) {
        error(pare, "L'usuari no s'ha pogut convertir a administrador");
    }

    public static void errorAlConvertirAUsuari(Component pare) {
        error(pare, "No s'ha pogut convertir a usuari");
    }

    public static void excepcio(Component pare, Exception ex) {
        ex.printStackTrace();

        String missatge = ex.getMessage();

        if (missatge == null || missatge.isBlank()) {
            missatge = "S'ha produit un error inesperat";
        }

        error(pare, missatge);
    }

    public static boolean confirmacioEliminarClient(Component pare) {
        return confirmacio(pare, "Segur que vols eliminar aquest client?");
    }

    public static boolean confirmacioEliminarUsuari(Component pare) {
        return confirmacio(pare, "Segur que vols eliminar aquest usuari?");
    }
}
