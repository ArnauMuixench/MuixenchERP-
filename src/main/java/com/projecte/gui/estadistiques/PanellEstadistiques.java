package com.projecte.gui.estadistiques;

import com.projecte.configuracio.servei.ServeiEstadistiques;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.tema.components.compostos.TaulaUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;

public class PanellEstadistiques extends JPanel {
    private final ServeiEstadistiques servei;
    private final NumberFormat formatador = NumberFormat.getNumberInstance();

    private DefaultTableModel modelPaisos;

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

    private TargetaEstadistica targetaEspanya;
    private TargetaEstadistica targetaEUA;
    private TargetaEstadistica targetaMexic;

    public PanellEstadistiques(ServeiEstadistiques servei) {
        this.servei = servei;

        inicialitzarComponents();
        configurarLayout();
        carregarDades();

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
        targetaEspanya = new TargetaEstadistica("Espanya", "0");
        targetaEUA = new TargetaEstadistica("Estats Units", "0");
        targetaMexic = new TargetaEstadistica("Mèxic", "0");

        modelPaisos = new DefaultTableModel(
                new String[]{"País", "Clients"}, 0
        );

        targetaIngressos.setBackground(ColorsUI.FONS);
        targetaClients.setBackground(ColorsUI.FONS);
        targetaHores.setBackground(ColorsUI.FONS);
        targetaProjectesMes.setBackground(ColorsUI.FONS);

        setOpaque(true);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(30, 30));
        setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel contingut = Panells.vertical();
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

        contingut.add(crearSeccio(
                "Països",
                targetaEspanya,
                targetaEUA,
                targetaMexic
        ));

        TemaUI.aplicarPanell(contingut);

        JScrollPane scroll = Panells.scroll(contingut);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    public void carregarDades() {
        EstadistiquesDTO estadistiques = servei.obtenirResum();

        actualitzar(targetaClients, estadistiques.getTotalClients());
        actualitzar(targetaIngressos, estadistiques.getIngressosTotalsEuros());
        actualitzar(targetaHores, estadistiques.getHoresTotals());
        actualitzar(targetaProjectesMes, estadistiques.getProjectesAquestMes());
        actualitzar(targetaPendents, estadistiques.getComandesPendents());
        actualitzar(targetaEntregades, estadistiques.getComandesEntregades());
        actualitzar(targetaCancelades, estadistiques.getComandesCancelades());
        actualitzar(targetaUpwork, estadistiques.getClientsUpwork());
        actualitzar(targetaFiverr, estadistiques.getClientsFiverr());
        actualitzar(targetaWallapop, estadistiques.getClientsWallapop());
        actualitzar(targetaEUR, estadistiques.getIngressosTotalsEuros());
        actualitzar(targetaUSD, estadistiques.getIngressosTotalsUSD());
        actualitzar(targetaMXN, estadistiques.getIngressosTotalsMXN());
        actualitzar(targetaEspanya, estadistiques.getClientsEspanya());
        actualitzar(targetaEUA, estadistiques.getClientsEUA());
        actualitzar(targetaMexic, estadistiques.getClientsMexic());

        actualitzarClientsPerPais(estadistiques);
    }

    private JPanel crearSeccio(String titol, Component... components) {
        JPanel panell = new JPanel(new BorderLayout(10, 10));

        JLabel etiqueta = new JLabel(titol);
        etiqueta.setFont(FontsUI.TITOL);

        JPanel contingut = new JPanel(new GridLayout(1, components.length, 15, 15));

        for (Component c : components) {
            contingut.add(c);
        }

        panell.add(etiqueta, BorderLayout.NORTH);
        panell.add(contingut, BorderLayout.CENTER);

        return panell;
    }

    private void actualitzarClientsPerPais(EstadistiquesDTO estadistiques) {
        modelPaisos.setRowCount(0);

        if (estadistiques.getClientsPerPais() == null) {
            return;
        }

        estadistiques.getClientsPerPais().forEach(
                (pais, clients) -> modelPaisos.addRow(new Object[]{pais, clients})
        );
    }

    private void actualitzar(TargetaEstadistica targeta, Number valor) {
        if (valor == null) {
            targeta.setValor("0");
            return;
        }

        targeta.setValor(formatador.format(valor));
    }

    public void refrescar() {
        carregarDades();
        revalidate();
        repaint();
    }
}
