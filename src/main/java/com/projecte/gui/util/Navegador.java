package com.projecte.gui.util;

import com.projecte.gui.estadistiques.FinestraEstadistiques;
import com.projecte.gui.exportacio.DialogExportacio;
import com.projecte.gui.login.*;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.configuracio.FinestraConfiguracio;
import com.projecte.gui.recordatoris.DialogRecordatoris;
import com.projecte.gui.recordatoris.FinestraRecordatoris;
import org.springframework.stereotype.Component;

import javax.swing.*;

@Component
public class Navegador {
    private FinestraPrincipal principal;
    private FinestraLogin login;
    private FinestraRegistre registre;
    private FinestraVerificacio verificacioToken;
    private FinestraEstadistiques estadistiques;
    private FinestraConfiguracio configuracio;
    private FinestraRecordatoris recordatoris;
    private FinestraRecuperacio recuperacio;
    private FinestraVerificacioCorreu verificacioCorreu;
    private DialogExportacio exportacions;

    private final FabricaFinestres fabricaFinestres;

    public Navegador(FabricaFinestres fabricaFinestres) {
        this.fabricaFinestres = fabricaFinestres;
    }

    public void registrarLogin(FinestraLogin finestra) {
        login = finestra;
    }

    public void registrarRegistre(FinestraRegistre finestra) {
        registre = finestra;
    }

    public void registrarVerificacioToken(FinestraVerificacio finestra) {
        verificacioToken = finestra;
    }

    public void registrarRecuperacio(FinestraRecuperacio finestra) {
        recuperacio = finestra;
    }

    public void registrarPrincipal(FinestraPrincipal finestra) {principal = finestra;}

    public void registrarConfiguracio(FinestraConfiguracio finestra) {
        configuracio = finestra;
    }

    public void registrarEstadistiques(FinestraEstadistiques finestra) {
        estadistiques = finestra;
    }

    public void registrarRecordatoris(FinestraRecordatoris finestra) {
        recordatoris = finestra;
    }

    public void registrarVerificacioCorreu(FinestraVerificacioCorreu finestra) {
        verificacioCorreu = finestra;
    }

    public void registrarExportacions(DialogExportacio finestra) {
        exportacions = finestra;
    }


    public void obrirLogin() {
        principal = tancar(principal);
        configuracio = tancar(configuracio);
        estadistiques = tancar(estadistiques);
        registre  = tancar(registre);
        verificacioToken = tancar(verificacioToken);

        if (login == null || !login.isDisplayable()) {
            login = fabricaFinestres.crearLogin(this);
        } else {
            mostrar(login);
        }

    }

    public void obrirRegistre() {
        if (registre == null || !registre.isDisplayable()) {
            registre = fabricaFinestres.crearRegistre(this);
        } else {
            mostrar(registre);
        }
    }

    public void obrirFinestraVerificacio(String token) {
        verificacioToken = tancar(verificacioToken);
        verificacioToken = fabricaFinestres.crearVerificacioToken(this);
    }

    public void obrirRecuperacio() {
        if (recuperacio == null || !recuperacio.isDisplayable()) {
            recuperacio = fabricaFinestres.crearRecuperacio(this);
        } else {
            mostrar(recuperacio);
        }
    }

    public void obrirPrincipal() {
        login = tancar(login);
        registre = tancar(registre);
        verificacioToken = tancar(verificacioToken);

        principal = fabricaFinestres.crearPrincipal(this);
    }

    public void obrirConfiguracio() {
        if (principal == null) {
            return;
        }

        principal.setVisible(false);

        if (configuracio == null || !configuracio.isDisplayable()) {
            configuracio = fabricaFinestres.crearConfiguracio(principal, this);
        } else {
            mostrar(configuracio);
        }
    }

    public void obrirVerificacioCorreu(String nouCorreu) {
        verificacioCorreu = tancar(verificacioCorreu);

        verificacioCorreu = fabricaFinestres.crearVerificacioCorreu(nouCorreu, this);
    }

    public void tornarAPrincipal() {
        configuracio = tancar(configuracio);

        mostrar(principal);
    }

    public void obrirFinestraEstadistiques() {
        if (estadistiques == null || !estadistiques.isDisplayable()) {
            estadistiques = fabricaFinestres.crearEstadistiques(this);
        } else {
            mostrar(estadistiques);
        }
    }

    public void obrirRecordatoris() {
        if (recordatoris == null || !recordatoris.isDisplayable()) {
            recordatoris = fabricaFinestres.crearRecordatoris(this);
        } else {
            mostrar(recordatoris);
        }
    }

    public void obrirExportacions(JFrame pare) {
        if (exportacions == null || !exportacions.isDisplayable()) {
            exportacions = fabricaFinestres.crearDialogExportacio(pare, this);
        }
    }


    public void tancarSessio() {
        estadistiques = tancar(estadistiques);
        configuracio = tancar(configuracio);
        principal = tancar(principal);

        obrirLogin();
    }

    public FinestraPrincipal getPrincipal() {
        return principal;
    }

    public FinestraConfiguracio getConfiguracio() {
        return configuracio;
    }

    public FinestraEstadistiques getEstadistiques() {
        return estadistiques;
    }

    public FinestraLogin getLogin() {
        return login;
    }

    private <T extends JFrame> T tancar(T finestra) {
        if (finestra != null) {
            finestra.dispose();
        }

        return null;
    }

    private void mostrar(JFrame finestra) {
        if (finestra != null && finestra.isDisplayable()) {
            finestra.toFront();
            finestra.requestFocus();

            finestra.setVisible(true);
        }
    }
}
