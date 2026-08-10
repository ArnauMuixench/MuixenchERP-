package com.projecte.gui.util;

import com.projecte.configuracio.servei.*;
import com.projecte.gui.configuracio.FinestraConfiguracio;
import com.projecte.gui.estadistiques.FinestraEstadistiques;
import com.projecte.gui.login.FinestraLogin;
import com.projecte.gui.login.FinestraRegistre;
import com.projecte.gui.login.FinestraVerificacio;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.principal.PanellCerca;
import com.projecte.gui.principal.PanellFormulariClient;
import com.projecte.gui.principal.PanellTaulaClients;
import com.projecte.gui.recordatoris.FinestraRecordatoris;
import org.springframework.stereotype.Component;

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

    public FabricaFinestres(
            ServeiClient serveiClient,
            ServeiUsuari serveiUsuari,
            ServeiRecordatoris serveiRecordatoris,
            ServeiPreu serveiPreu,
            ServeiEstadistiques serveiEstadistiques,
            ServeiSessioUsuari serveiSessioUsuari,
            ServeiPermissos serveiPermissos,
            ServeiDashboard serveiDashboard
    ) {
        this.serveiClient = serveiClient;
        this.serveiUsuari = serveiUsuari;
        this.serveiRecordatoris = serveiRecordatoris;
        this.serveiPreu = serveiPreu;
        this.serveiEstadistiques = serveiEstadistiques;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.serveiPermissos = serveiPermissos;
        this.serveiDashboard = serveiDashboard;
    }

    public FinestraLogin crearLogin(Navegador navegador) {
        return new FinestraLogin(serveiUsuari, serveiSessioUsuari, navegador);
    }

    public FinestraRegistre crearRegistre(Navegador navegador) {
        return new FinestraRegistre(serveiUsuari, navegador);
    }

    public FinestraVerificacio crearVerificacio(String token, Navegador navegador) {
        return new FinestraVerificacio(token, serveiUsuari, navegador);
    }

    public FinestraPrincipal crearPrincipal(Navegador navegador) {
        PanellFormulariClient formulari = new PanellFormulariClient(serveiPreu);
        PanellTaulaClients taula = new PanellTaulaClients();
        PanellCerca cerca = new PanellCerca();

        return new FinestraPrincipal(serveiClient, serveiRecordatoris, serveiSessioUsuari, formulari, taula, cerca, navegador, serveiDashboard, serveiEstadistiques);
    }

    public FinestraConfiguracio crearConfiguracio(FinestraPrincipal principal, Navegador navegador) {
        return new FinestraConfiguracio(principal, serveiUsuari, serveiSessioUsuari, serveiPermissos, navegador);
    }

    public FinestraRecordatoris crearRecordatoris(Navegador navegador) {
        return new FinestraRecordatoris(serveiRecordatoris, navegador);
    }

    public FinestraEstadistiques crearEstadistiques(Navegador navegador) {
        return new FinestraEstadistiques(serveiEstadistiques, navegador);
    }
}
