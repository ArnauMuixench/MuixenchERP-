package com.projecte.gui.util;

import com.projecte.gui.estadistiques.FinestraEstadistiques;
import com.projecte.gui.login.FinestraLogin;
import com.projecte.gui.login.FinestraRegistre;
import com.projecte.gui.login.FinestraVerificacio;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.configuracio.FinestraConfiguracio;
import com.projecte.gui.recordatoris.FinestraRecordatoris;
import com.projecte.gui.recordatoris.PanellRecordatoris;

public final class Navegador {
    private static FinestraPrincipal principal;
    private static FinestraLogin login;
    private static FinestraRegistre registre;
    private static FinestraVerificacio verificacio;
    private static FinestraEstadistiques estadistiques;
    private static FinestraConfiguracio configuracio;
    private static FinestraRecordatoris recordatoris;

    private Navegador() {}

    public static void registrarLogin(FinestraLogin finestra) {
        login = finestra;
    }

    public static void registrarRegistre(FinestraRegistre finestra) {
        registre = finestra;
    }

    public static void registrarVerificacio(FinestraVerificacio finestra) {
        verificacio = finestra;
    }

    public static void registrarPrincipal(FinestraPrincipal finestra) {
        principal = finestra;
    }

    public static void registrarConfiguracio(FinestraConfiguracio finestra) {
        configuracio = finestra;
    }

    public static void registrarEstadistiques(FinestraEstadistiques finestra) {
        estadistiques = finestra;
    }

    public static void registrarRecordatoris(FinestraRecordatoris finestra) {
        recordatoris = finestra;
    }


    public static void obrirLogin() {
        if (principal != null) {
            principal.dispose();
            principal = null;
        }

        if (configuracio != null) {
            configuracio.dispose();
            configuracio = null;
        }

        if (estadistiques != null) {
            estadistiques.dispose();
            estadistiques = null;
        }

        if (registre != null) {
            registre.dispose();
            registre = null;
        }

        if (verificacio != null) {
            verificacio.dispose();
            verificacio = null;
        }

        if (login == null || !login.isDisplayable()) {
            login = new FinestraLogin();
        } else {
            login.toFront();
            login.requestFocus();
        }
    }

    public static void obrirRegistre() {
        if (registre == null || !registre.isDisplayable()) {
            registre = new FinestraRegistre();
        } else {
            registre.toFront();
            registre.requestFocus();
        }
    }

    public static void obrirFinestraVerificacio(String token) {
        if (verificacio != null && verificacio.isDisplayable()) {
            verificacio.dispose();
        }

        verificacio = new FinestraVerificacio(token);
    }


    public static void obrirPrincipal() {
        if (login != null) {
            login.dispose();
            login = null;
        }

        if (registre != null) {
            registre.dispose();
            registre = null;
        }

        if (verificacio != null) {
            verificacio.dispose();
            verificacio = null;
        }

        principal = new FinestraPrincipal();
    }

    public static void obrirConfiguracio() {
        if (principal == null) {
            return;
        }

        principal.setVisible(false);

        if (configuracio == null || !configuracio.isDisplayable()) {
            configuracio = new FinestraConfiguracio(principal);
        } else {
            configuracio.toFront();
            configuracio.requestFocus();
        }
    }
    public static void tornarAPrincipal() {
        if (configuracio != null) {
            configuracio.dispose();
            configuracio = null;
        }

        if (principal != null) {
            principal.setVisible(true);
            principal.toFront();
            principal.requestFocus();
        }
    }

    public static void obrirFinestraEstadistiques() {
        if (estadistiques == null || !estadistiques.isDisplayable()) {
            estadistiques = new FinestraEstadistiques();
        } else {
            estadistiques.toFront();
            estadistiques.requestFocus();
        }
    }

    public static void obrirRecordatoris() {
        if (recordatoris == null || !recordatoris.isDisplayable()) {
            recordatoris = new FinestraRecordatoris();
        } else {
            recordatoris.toFront();
            recordatoris.requestFocus();
        }
    }


    public static void tancarSessio() {
        if (estadistiques != null) {
            estadistiques.dispose();
            estadistiques = null;
        }

        if (configuracio != null) {
            configuracio.dispose();
            configuracio = null;
        }

        if (principal != null) {
            principal.dispose();
            principal = null;
        }

        obrirLogin();
    }

    public static FinestraPrincipal getPrincipal() {
        return principal;
    }

    public static FinestraConfiguracio getConfiguracio() {
        return configuracio;
    }

    public static FinestraEstadistiques getEstadistiques() {
        return estadistiques;
    }

    public static FinestraLogin getLogin() {
        return login;
    }
}
