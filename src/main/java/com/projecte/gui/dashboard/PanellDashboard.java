package com.projecte.gui.dashboard;

import com.projecte.configuracio.servei.ServeiDashboard;
import com.projecte.configuracio.servei.dtos.DashboardDTO;
import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import java.awt.*;

public class PanellDashboard extends JPanel {
    private final ServeiDashboard serveiDashboard;

    private PanellResumDashboard panellResum;

    private CartaDashboard cartaClients;
    private CartaDashboard cartaPendents;
    private CartaDashboard cartaEntregats;
    private CartaDashboard cartaCancelats;

    private CartaDashboard cartaEntreguesAvui;
    private CartaDashboard cartaEntreguesSetmana;
    private CartaDashboard cartaEndarrerides;

    private CartaDashboard cartaRecordatoris;

    //private CartaDashboard cartaBeneficis;
    //private CartaDashboard cartaBeneficiMensual;

    public PanellDashboard(ServeiDashboard serveiDashboard) {
        this.serveiDashboard = serveiDashboard;

        inicialitzarComponents();
        configurarLayout();

        actualitzar();
    }

    private void inicialitzarComponents() {
        panellResum = new PanellResumDashboard();

        cartaClients = new CartaDashboard("Clients", "client.png", ColorsUI.PRIMARI, ColorsUI.TEXT_FOSC);
        cartaPendents = new CartaDashboard("Pendents", "pendent.png", ColorsUI.PENDENT, ColorsUI.TEXT_FOSC);
        cartaEntregats = new CartaDashboard("Entregats", "entregat.png", ColorsUI.ENTREGADA, ColorsUI.TEXT_FOSC);
        cartaCancelats = new CartaDashboard("Cancel·lats", "cancelat.png", ColorsUI.CANCELADA, ColorsUI.TEXT_FOSC);

        cartaEntreguesAvui = new CartaDashboard("Entregues avui", "avui.png", ColorsUI.ENTREGA_AVUI, ColorsUI.TEXT_FOSC);
        cartaEntreguesSetmana = new CartaDashboard("Entregues setmana", "setmana.png", ColorsUI.ENTREGA_SETMANA, ColorsUI.TEXT_FOSC);
        cartaEndarrerides = new CartaDashboard("Entregues endarrerides", "Endarrerit.png", ColorsUI.ENTREGA_ENDARRERIDA, ColorsUI.TEXT_FOSC);

        cartaRecordatoris = new CartaDashboard("Recordatoris", "recordatori.png", ColorsUI.AVIS, ColorsUI.TEXT_FOSC);

        //cartaBeneficis = new CartaDashboard("Beneficis", "benefici.png", ColorsUI.BENEFICIS, ColorsUI.TEXT_FOSC);
        //cartaBeneficiMensual = new CartaDashboard("Beneficis mensuals", "benefici.png", ColorsUI.BENEFICIS, ColorsUI.TEXT_FOSC);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(15, 15));

        add(crearPanellTargetes(), BorderLayout.NORTH);
        add(panellResum, BorderLayout.CENTER);
    }

    private JPanel crearPanellTargetes() {
        JPanel panell = new JPanel(new GridLayout(2, 4, 15, 15));

        panell.add(cartaClients);

        panell.add(cartaPendents);
        panell.add(cartaEntregats);
        panell.add(cartaCancelats);

        panell.add(cartaEntreguesAvui);
        panell.add(cartaEntreguesSetmana);
        panell.add(cartaEndarrerides);
        panell.add(cartaRecordatoris);

        return panell;
    }

    public void actualitzar() {
        DashboardDTO dto = serveiDashboard.carregarDashboard();

        if (dto == null) {
            return;
        }

        actualitzarClients(dto);
        actualitzarEntregues(dto);
        actualitzarRecordatoris(dto);
        //actualitzarBeneficis(dto);

        panellResum.actualitzar(dto);
    }

    private void actualitzarClients(DashboardDTO dto) {
        cartaClients.setValor(dto.getTotalClients());
        cartaPendents.setValor(dto.getClientsPendents());
        cartaEntregats.setValor(dto.getClientsEntregats());
        cartaCancelats.setValor(dto.getClientsCancelats());
    }

    private void actualitzarEntregues(DashboardDTO dto) {
        cartaEntreguesAvui.setValor(dto.getEntreguesAvui());
        cartaEntreguesSetmana.setValor(dto.getEntreguesSetmana());
        cartaEndarrerides.setValor(dto.getComandesEndarrerides());
    }

    private void actualitzarRecordatoris(DashboardDTO dto) {
        cartaRecordatoris.setValor(dto.getRecordatorisPendents());
    }

    /*private void actualitzarBeneficis(DashboardDTO dto) {
        cartaBeneficis.setValor(dto.getBeneficiTotal());
        cartaBeneficiMensual.setValor(dto.getBeneficiMensual());
    }*/
}
