package com.projecte.gui.util;

import com.projecte.configuracio.servei.*;
import com.projecte.gui.configuracio.FinestraConfiguracio;
import com.projecte.gui.estadistiques.FinestraEstadistiques;
import com.projecte.gui.exportacio.DialogExportacio;
import com.projecte.gui.login.*;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.principal.PanellCerca;
import com.projecte.gui.principal.PanellFormulariClient;
import com.projecte.gui.principal.PanellTaulaClients;
import com.projecte.gui.recordatoris.FinestraRecordatoris;
import org.springframework.stereotype.Component;

import javax.swing.*;

@Component
public class FabricaFinestres {
    private final ServeiClient serveiClient;
    private final ServeiUsuari serveiUsuari;
    private final ServeiRecordatoris serveiRecordatoris;
    private final ServeiPreu serveiPreu;
    private final ServeiEstadistiques serveiEstadistiques;
    private final ServeiSessioUsuari serveiSessioUsuari;
    private final ServeiPermissos serveiPermissos;
    private final ServeiDashboard serveiDashboard;
    private final ServeiExportacions serveiExportacions;
    private final ServeiCanviTaxa serveiCanviTaxa;

    public FabricaFinestres(
            ServeiClient serveiClient,
            ServeiUsuari serveiUsuari,
            ServeiRecordatoris serveiRecordatoris,
            ServeiPreu serveiPreu,
            ServeiEstadistiques serveiEstadistiques,
            ServeiSessioUsuari serveiSessioUsuari,
            ServeiPermissos serveiPermissos,
            ServeiDashboard serveiDashboard,
            ServeiExportacions serveiExportacions,
            ServeiCanviTaxa serveiCanviTaxa
    ) {
        this.serveiClient = serveiClient;
        this.serveiUsuari = serveiUsuari;
        this.serveiRecordatoris = serveiRecordatoris;
        this.serveiPreu = serveiPreu;
        this.serveiEstadistiques = serveiEstadistiques;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.serveiPermissos = serveiPermissos;
        this.serveiDashboard = serveiDashboard;
        this.serveiExportacions = serveiExportacions;
        this.serveiCanviTaxa = serveiCanviTaxa;

    }

    public FinestraLogin crearLogin(Navegador navegador) {
        return new FinestraLogin(serveiUsuari, serveiSessioUsuari, navegador);
    }

    public FinestraRegistre crearRegistre(Navegador navegador) {
        return new FinestraRegistre(serveiUsuari, navegador);
    }

    public FinestraVerificacio crearVerificacioToken(Navegador navegador) {
        return new FinestraVerificacio(serveiUsuari, navegador);
    }

    public FinestraRecuperacio crearRecuperacio(Navegador navegador) {
        return new FinestraRecuperacio(serveiUsuari, navegador);
    }

    public FinestraPrincipal crearPrincipal(Navegador navegador) {
        PanellFormulariClient formulari = new PanellFormulariClient(serveiPreu);
        PanellTaulaClients taula = new PanellTaulaClients(serveiPreu, serveiExportacions);
        PanellCerca cerca = new PanellCerca();

        return new FinestraPrincipal(serveiClient, serveiRecordatoris, serveiSessioUsuari, formulari, taula, cerca, navegador, serveiDashboard, serveiEstadistiques, serveiExportacions, serveiCanviTaxa);
    }

    public FinestraConfiguracio crearConfiguracio(FinestraPrincipal principal, Navegador navegador) {
        return new FinestraConfiguracio(principal, serveiUsuari, serveiSessioUsuari, serveiPermissos, navegador);
    }

    public FinestraRecordatoris crearRecordatoris(Navegador navegador) {
        return new FinestraRecordatoris(serveiRecordatoris, navegador);
    }

    public FinestraEstadistiques crearEstadistiques(ServeiCanviTaxa serveiCanviTaxa, Navegador navegador) {
        return new FinestraEstadistiques(serveiEstadistiques, serveiCanviTaxa, navegador);
    }

    public FinestraVerificacioCorreu crearVerificacioCorreu(String nouCorreu, Navegador navegador) {
        return new FinestraVerificacioCorreu(serveiUsuari, nouCorreu, navegador);
    }

    public DialogExportacio crearDialogExportacio(JFrame pare, Navegador navegador) {
        return new DialogExportacio(pare, serveiExportacions, navegador);
    }
}
