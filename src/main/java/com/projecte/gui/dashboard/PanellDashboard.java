package com.projecte.gui.dashboard;

import com.projecte.configuracio.servei.ServeiDashboard;
import com.projecte.configuracio.servei.dtos.DashboardDTO;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.components.compostos.TargetaUI;

import javax.swing.*;
import java.awt.*;

public class PanellDashboard extends JPanel {
    private final ServeiDashboard serveiDashboard;

    private PanellResumDashboard panellResum;

    private TargetaUI cartaClients;
    private TargetaUI cartaPendents;
    private TargetaUI cartaEntregats;
    private TargetaUI cartaCancelats;

    private TargetaUI cartaEntreguesAvui;
    private TargetaUI cartaEntreguesSetmana;
    private TargetaUI cartaEndarrerides;

    private TargetaUI cartaRecordatoris;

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

        cartaClients = new TargetaUI("clients.svg", "Clients", ColorsUI.PRIMARI, ColorsUI.TEXT_FOSC);
        cartaPendents = new TargetaUI("pendents.svg", "Pendents", ColorsUI.PENDENT, ColorsUI.TEXT_FOSC);
        cartaEntregats = new TargetaUI("entregades.svg", "Entregats", ColorsUI.ENTREGADA, ColorsUI.TEXT_FOSC);
        cartaCancelats = new TargetaUI("cancelades.svg", "Cancel·lats", ColorsUI.CANCELADA, ColorsUI.TEXT_FOSC);

        cartaEntreguesAvui = new TargetaUI("avui.svg", "Entregues avui", ColorsUI.ENTREGA_AVUI, ColorsUI.TEXT_FOSC);
        cartaEntreguesSetmana = new TargetaUI("setmana.svg", "Entregues setmana", ColorsUI.ENTREGA_SETMANA, ColorsUI.TEXT_FOSC);
        cartaEndarrerides = new TargetaUI("endarrerida.svg", "Entregues endarrerides", ColorsUI.ENTREGA_ENDARRERIDA, ColorsUI.TEXT_FOSC);

        cartaRecordatoris = new TargetaUI("recordatori.svg", "Recordatoris", ColorsUI.AVIS, ColorsUI.TEXT_FOSC);

        //cartaBeneficis = new TargetaUI("benefici.svg", "Beneficis", ColorsUI.BENEFICIS, ColorsUI.TEXT_FOSC);
        //cartaBeneficiMensual = new CartaDashboard("benefici.svg", "Beneficis mensuals", ColorsUI.BENEFICIS, ColorsUI.TEXT_FOSC);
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
