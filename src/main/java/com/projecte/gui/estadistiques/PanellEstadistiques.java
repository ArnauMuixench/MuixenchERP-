package com.projecte.gui.estadistiques;

import com.projecte.gui.estadistiques.ResumEstadistiques;
import com.projecte.configuracio.daos.servei.ServeiEstadistiques;
import com.projecte.gui.tema.TemaUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.NumberFormat;

public class PanellEstadistiques extends JPanel {
    private final ServeiEstadistiques servei;
    private final NumberFormat format = NumberFormat.getNumberInstance();

    private TargetaEstadistica targetaClients;
    private TargetaEstadistica targetaIngressos;
    private TargetaEstadistica targetaHores;
    private TargetaEstadistica targetaProjectesMes;

    private TargetaEstadistica targetaPendents;
    private TargetaEstadistica targetaEntregades;
    private TargetaEstadistica targetaCancelades;

    private TargetaEstadistica targetaUpwork;
    private TargetaEstadistica targetaFiverr;
    private TargetaEstadistica targetaWallapop;

    private TargetaEstadistica targetaEUR;
    private TargetaEstadistica targetaUSD;
    private TargetaEstadistica targetaMXN;

    public PanellEstadistiques() {
        servei = new ServeiEstadistiques();

        inicialitzarComponents();
        configurarLayout();
        carregarDades();

        setBackground(Color.RED);
        TemaUI.aplicarPanell(this);
    }

    private void inicialitzarComponents() {
        targetaClients = new TargetaEstadistica("Clients", "0");
        targetaIngressos = new TargetaEstadistica("Ingressos totals", "0");
        targetaHores = new TargetaEstadistica("Hores treballades", "0");
        targetaProjectesMes = new TargetaEstadistica("Projectes d'aquest més", "0");
        targetaPendents = new TargetaEstadistica("Comandes pendents", "0");
        targetaEntregades = new TargetaEstadistica("Comandes entregades", "0");
        targetaCancelades = new TargetaEstadistica("Comandes cancel·lades", "0");
        targetaUpwork = new TargetaEstadistica("Nº clients Upwork", "0");
        targetaFiverr = new TargetaEstadistica("Nº clients Fiverr", "0");
        targetaWallapop = new TargetaEstadistica("Nº clients Wallapop", "0");
        targetaEUR = new TargetaEstadistica("Ingressos en euros", "0");
        targetaUSD = new TargetaEstadistica("Ingressos USD", "0");
        targetaMXN = new TargetaEstadistica("Ingressos MXN", "0");

        targetaIngressos.setBackground(new Color(230, 245, 255));
        targetaClients.setBackground(new Color(245, 245, 245));
        targetaHores.setBackground(new Color(240, 240, 255));
        targetaProjectesMes.setBackground(new Color(235, 255, 235));

        setOpaque(true);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(20, 20));

        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel contingut = new JPanel();
        contingut.setLayout(new BoxLayout(contingut, BoxLayout.Y_AXIS));

        contingut.add(crearSeccio(
                "Resum general",
                targetaClients,
                targetaIngressos,
                targetaHores,
                targetaProjectesMes
        ));

        contingut.add(crearSeccio(
                "Comandes",
                targetaPendents,
                targetaEntregades,
                targetaCancelades
        ));

        contingut.add(crearSeccio(
                "Plataformes",
                targetaUpwork,
                targetaFiverr,
                targetaWallapop
        ));

        contingut.add(crearSeccio(
                "Divises",
                targetaEUR,
                targetaUSD,
                targetaMXN
        ));

        contingut.setBackground(Color.YELLOW);
        contingut.setOpaque(true);

        add(contingut, BorderLayout.NORTH);
    }

    public void carregarDades() {
        ResumEstadistiques resum = servei.obtenirResum();

        targetaClients.setValor(format.format(resum.getTotalClients()));
        targetaIngressos.setValor(format.format(resum.getIngressosTotals()) + " €");
        targetaHores.setValor(format.format(resum.getTotalHores()));
        targetaProjectesMes.setValor(format.format(resum.getProjectesAquestMes()));
        targetaPendents.setValor(format.format(resum.getPendents()));
        targetaEntregades.setValor(format.format(resum.getEntregades()));
        targetaCancelades.setValor(format.format(resum.getCancelades()));
        targetaUpwork.setValor(format.format(resum.getClientsUpwork()));
        targetaFiverr.setValor(format.format(resum.getClientsFiverr()));
        targetaWallapop.setValor(format.format(resum.getClientsWallapop()));
        targetaEUR.setValor(format.format(resum.getIngressosEUR()));
        targetaUSD.setValor(format.format(resum.getIngressosUSD()));
        targetaMXN.setValor(format.format(resum.getIngressosMXN()));
    }

    private JPanel crearSeccio(String titol, Component... components) {
        JPanel panell = new JPanel(new BorderLayout(10, 10));

        JLabel etiqueta = new JLabel(titol);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel contingut = new JPanel(new GridLayout(1, components.length, 15, 15));

        for (Component c : components) {
            contingut.add(c);
        }

        panell.add(etiqueta, BorderLayout.NORTH);
        panell.add(contingut, BorderLayout.CENTER);

        return panell;
    }

    public void refrescar() {
        carregarDades();
        revalidate();
        repaint();
    }
}
