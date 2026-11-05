package com.projecte.gui.estadistiques;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiCanviTaxa;
import com.projecte.configuracio.servei.ServeiEstadistiques;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.tema.components.basics.ComboBoxUI;
import com.projecte.gui.tema.components.basics.EtiquetaUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PanellEstadistiques extends JPanel {
    private final ServeiEstadistiques serveiEstadistiques;
    private final ServeiCanviTaxa serveiCanviTaxa;
    private final NumberFormat formatador = NumberFormat.getNumberInstance();

    private TargetaEstadistica targetaClients;
    private TargetaEstadistica targetaHores;
    private TargetaEstadistica targetaProjectesMes;

    private TargetaEstadistica targetaPendents;
    private TargetaEstadistica targetaEntregades;
    private TargetaEstadistica targetaCancelades;

    private TargetaEstadistica targetaIngressos;
    private TargetaEstadistica targetaComissions;
    private TargetaEstadistica targetaBeneficiBrut;
    private TargetaEstadistica targetaImpostos;
    private TargetaEstadistica targetaBeneficiNet;

    private JComboBox<Divisa> selectorDivisaFinancera; // NOU: Per a Brut/Impostos/Net

    private EstadistiquesDTO estadistiquesActuals;

    private JPanel panellDivisesDinamic;
    private JPanel panellPaisosDinamic;
    private JPanel panellPlataformesDinamic;

    public PanellEstadistiques(ServeiEstadistiques serveiEstadistiques, ServeiCanviTaxa serveiCanviTaxa) {
        this.serveiEstadistiques = serveiEstadistiques;
        this.serveiCanviTaxa = serveiCanviTaxa;

        inicialitzarComponents();
        configurarLayout();
        carregarDades();

        TemaUI.aplicarPanell(this);
    }

    private void inicialitzarComponents() {
        targetaClients = new TargetaEstadistica("Clients", "0");
        targetaHores = new TargetaEstadistica("Hores treballades", "0");
        targetaProjectesMes = new TargetaEstadistica("Projectes d'aquest més", "0");
        targetaPendents = new TargetaEstadistica("Comandes pendents", "0");
        targetaEntregades = new TargetaEstadistica("Comandes entregades", "0");
        targetaCancelades = new TargetaEstadistica("Comandes cancel·lades", "0");

        targetaIngressos = new TargetaEstadistica("Ingressos sense comissions", "0");
        targetaComissions = new TargetaEstadistica("Comissions", "0");
        targetaBeneficiBrut = new TargetaEstadistica("Benefici Brut", "0");
        targetaImpostos = new TargetaEstadistica("Impostos Destinats", "0");
        targetaBeneficiNet = new TargetaEstadistica("Benefici Net", "0");

        selectorDivisaFinancera = ComboBoxUI.crear(Divisa.values(), "Selecciona la divisa");
        selectorDivisaFinancera.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                javax.swing.JLabel label = (javax.swing.JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Divisa) {
                    label.setText(((Divisa) value).name());
                }
                label.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12));
                label.setFont(com.projecte.gui.tema.apis.FontsUI.NORMAL);
                return label;
            }
        });
        selectorDivisaFinancera.addActionListener(e -> actualitzarSalutFinancera());

        targetaIngressos.setBackground(ColorsUI.FONS);
        targetaClients.setBackground(ColorsUI.FONS);
        targetaHores.setBackground(ColorsUI.FONS);
        targetaProjectesMes.setBackground(ColorsUI.FONS);
        targetaBeneficiBrut.setBackground(ColorsUI.FONS);
        targetaImpostos.setBackground(ColorsUI.FONS);
        targetaBeneficiNet.setBackground(ColorsUI.FONS);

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
                targetaHores,
                targetaProjectesMes
        ));

        contingut.add(crearSeccioAmbSelector(
                "Salut Financera Global",
                selectorDivisaFinancera,
                targetaIngressos,
                targetaComissions,
                targetaBeneficiBrut,
                targetaImpostos,
                targetaBeneficiNet
        ));

        contingut.add(crearSeccio(
                "Comandes",
                targetaPendents,
                targetaEntregades,
                targetaCancelades
        ));

        panellPlataformesDinamic = Panells.crear(new GridLayout(0, 1, 0, 10));
        contingut.add(crearSeccioAmbPanell("Plataformes", panellPlataformesDinamic));

        panellDivisesDinamic = Panells.crear(new GridLayout(0, 1, 0, 10));
        contingut.add(crearSeccioAmbPanell("Benefici Net per Divisa (Només es compten les comandes en les que s'ha treballat amb cada divisa, no el total ingressat)", panellDivisesDinamic));

        panellPaisosDinamic = Panells.crear(new GridLayout(0, 1, 0, 10));
        contingut.add(crearSeccioAmbPanell("Països", panellPaisosDinamic));

        TemaUI.aplicarPanell(contingut);

        JScrollPane scroll = Panells.scroll(contingut);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    public void carregarDades() {
        estadistiquesActuals = serveiEstadistiques.obtenirResum();

        actualitzar(targetaClients, estadistiquesActuals.getTotalClients());
        actualitzar(targetaHores, estadistiquesActuals.getHoresTotals());
        actualitzar(targetaProjectesMes, estadistiquesActuals.getProjectesAquestMes());
        actualitzar(targetaPendents, estadistiquesActuals.getComandesPendents());
        actualitzar(targetaEntregades, estadistiquesActuals.getComandesEntregades());
        actualitzar(targetaCancelades, estadistiquesActuals.getComandesCancelades());

        actualitzar(targetaIngressos, estadistiquesActuals.getIngressosTotalsEuros());
        actualitzar(targetaComissions, estadistiquesActuals.getTotalComissionsEuros());
        actualitzar(targetaBeneficiBrut, estadistiquesActuals.getBeneficiBrutTotalEuros());
        actualitzar(targetaImpostos, estadistiquesActuals.getImpostosTotalEuros());
        actualitzar(targetaBeneficiNet, estadistiquesActuals.getBeneficiNetTotalEuros());

        actualitzarTargetesPlataformes(estadistiquesActuals);
        actualitzarTargetesDivises(estadistiquesActuals); // Ara mostra Benefici Net per divisa
        actualitzarClientsPerPais(estadistiquesActuals);

        actualitzarIngressosSeleccionats();
        actualitzarSalutFinancera();
    }

    private void actualitzarIngressosSeleccionats() {
        if (estadistiquesActuals == null) return;

        Divisa divisa = (Divisa) selectorDivisaFinancera.getSelectedItem();

        if (divisa == null) {
            actualitzar(targetaIngressos, BigDecimal.ZERO);
            return;
        }

        BigDecimal totalEnEuros = estadistiquesActuals.getIngressosTotalsEuros();
        if (totalEnEuros == null) totalEnEuros = BigDecimal.ZERO;

        try {
            BigDecimal taxaDesti = serveiCanviTaxa.obtenirTaxa(divisa);
            if (taxaDesti == null || taxaDesti.compareTo(BigDecimal.ZERO) == 0) {
                taxaDesti = BigDecimal.ONE;
            }

            if (divisa == Divisa.EURO) {
                actualitzar(targetaIngressos, totalEnEuros);
                return;
            }

            BigDecimal totalConvertit = totalEnEuros.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP);
            actualitzar(targetaIngressos, totalConvertit);
        } catch (Exception ex) {
            actualitzar(targetaIngressos, totalEnEuros);
        }
    }

    private void actualitzarSalutFinancera() {
        if (estadistiquesActuals == null) return;

        Divisa divisa = (Divisa) selectorDivisaFinancera.getSelectedItem();

        if (divisa == null) {
            actualitzar(targetaIngressos, BigDecimal.ZERO);
            actualitzar(targetaComissions, BigDecimal.ZERO);
            actualitzar(targetaBeneficiBrut, BigDecimal.ZERO);
            actualitzar(targetaImpostos, BigDecimal.ZERO);
            actualitzar(targetaBeneficiNet, BigDecimal.ZERO);
            return;
        }

        BigDecimal totalEur = estadistiquesActuals.getIngressosTotalsEuros() != null ? estadistiquesActuals.getIngressosTotalsEuros() : BigDecimal.ZERO;
        BigDecimal comissionsEur = estadistiquesActuals.getTotalComissionsEuros() != null ? estadistiquesActuals.getTotalComissionsEuros() : BigDecimal.ZERO;
        BigDecimal brutEur = estadistiquesActuals.getBeneficiBrutTotalEuros() != null ? estadistiquesActuals.getBeneficiBrutTotalEuros() : BigDecimal.ZERO;
        BigDecimal impostosEur = estadistiquesActuals.getImpostosTotalEuros() != null ? estadistiquesActuals.getImpostosTotalEuros() : BigDecimal.ZERO;
        BigDecimal netEur = estadistiquesActuals.getBeneficiNetTotalEuros() != null ? estadistiquesActuals.getBeneficiNetTotalEuros() : BigDecimal.ZERO;

        try {
            BigDecimal taxaDesti = serveiCanviTaxa.obtenirTaxa(divisa);
            if (taxaDesti == null || taxaDesti.compareTo(BigDecimal.ZERO) == 0) {
                taxaDesti = BigDecimal.ONE;
            }

            if (divisa == Divisa.EURO) {
                actualitzar(targetaIngressos, totalEur);
                actualitzar(targetaComissions, comissionsEur);
                actualitzar(targetaBeneficiBrut, brutEur);
                actualitzar(targetaImpostos, impostosEur);
                actualitzar(targetaBeneficiNet, netEur);
                return;
            }

            actualitzar(targetaIngressos, totalEur.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP));
            actualitzar(targetaComissions, comissionsEur.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP));
            actualitzar(targetaBeneficiBrut, brutEur.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP));
            actualitzar(targetaImpostos, impostosEur.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP));
            actualitzar(targetaBeneficiNet, netEur.multiply(taxaDesti).setScale(2, RoundingMode.HALF_UP));
        } catch (Exception ex) {
            actualitzar(targetaIngressos, totalEur);
            actualitzar(targetaComissions, comissionsEur);
            actualitzar(targetaBeneficiBrut, brutEur);
            actualitzar(targetaImpostos, impostosEur);
            actualitzar(targetaBeneficiNet, netEur);
        }
    }

    private void actualitzarTargetesDivises(EstadistiquesDTO estadistiques) {
        panellDivisesDinamic.removeAll();

        Map<Divisa, BigDecimal> netPerDivisa = estadistiques.getBeneficiNetPerDivisa();
        List<TargetaEstadistica> targetes = new ArrayList<>();

        if (netPerDivisa != null && !netPerDivisa.isEmpty()) {
            for (Map.Entry<Divisa, BigDecimal> entrada : netPerDivisa.entrySet()) {
                Divisa divisa = entrada.getKey();
                BigDecimal valor = entrada.getValue();
                targetes.add(new TargetaEstadistica("Net en " + divisa.name(), formatador.format(valor)));
            }
        } else {
            targetes.add(new TargetaEstadistica("Sense dades", "0"));
        }

        afegirFilesDeTargetes(panellDivisesDinamic, targetes, 5);
        panellDivisesDinamic.revalidate();
        panellDivisesDinamic.repaint();
    }

    private void actualitzarTargetesPlataformes(EstadistiquesDTO estadistiques) {
        panellPlataformesDinamic.removeAll();

        Map<PlataformaContacte, Long> clientsPerPlataforma = estadistiques.getClientsPerPlataforma();
        List<TargetaEstadistica> targetes = new ArrayList<>();

        if (clientsPerPlataforma != null && !clientsPerPlataforma.isEmpty()) {
            for (Map.Entry<PlataformaContacte, Long> entrada : clientsPerPlataforma.entrySet()) {
                PlataformaContacte plataforma = entrada.getKey();
                Long quantitat = entrada.getValue();
                targetes.add(new TargetaEstadistica(plataforma.getNomPlataforma(), String.valueOf(quantitat)));
            }
        } else {
            targetes.add(new TargetaEstadistica("Sense plataformes", "0"));
        }

        afegirFilesDeTargetes(panellPlataformesDinamic, targetes, 5);
        panellPlataformesDinamic.revalidate();
        panellPlataformesDinamic.repaint();
    }

    private void actualitzarClientsPerPais(EstadistiquesDTO estadistiques) {
        panellPaisosDinamic.removeAll();

        Map<Pais, Long> clientsPerPais = estadistiques.getClientsPerPais();
        List<TargetaEstadistica> targetes = new ArrayList<>();

        if (clientsPerPais != null && !clientsPerPais.isEmpty()) {
            for (Map.Entry<Pais, Long> entrada : clientsPerPais.entrySet()) {
                Pais pais = entrada.getKey();
                Long quantitat = entrada.getValue();
                targetes.add(new TargetaEstadistica(pais.getNomPais(), String.valueOf(quantitat)));
            }
        } else {
            targetes.add(new TargetaEstadistica("Sense països", "0"));
        }

        afegirFilesDeTargetes(panellPaisosDinamic, targetes, 5);
        panellPaisosDinamic.revalidate();
        panellPaisosDinamic.repaint();
    }

    private JPanel crearPanellSalutFinancera() {
        JPanel panell = Panells.vertical();
        Panells.ambBorda(panell);

        JPanel selector = Panells.horitzontal();
        selector.add(EtiquetaUI.crear("Divisa:"));
        selector.add(selectorDivisaFinancera);

        panell.add(selector, BorderLayout.NORTH);

        return panell;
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

    private JPanel crearSeccioAmbSelector(String titol, JComboBox<?> selector, Component... components) {
        JPanel principal = Panells.crear(new BorderLayout(10, 15));
        principal.setOpaque(false);

        JPanel capçalera = Panells.crear(new BorderLayout());
        capçalera.setOpaque(false);

        JLabel etiqueta = EtiquetaUI.crear(titol);
        etiqueta.setFont(FontsUI.TITOL);
        capçalera.add(etiqueta, BorderLayout.WEST);

        JPanel contenidorSelector = Panells.crear(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        contenidorSelector.setOpaque(false);

        JLabel etiquetaDivisa = EtiquetaUI.crear("Divisa:");
        etiquetaDivisa.setFont(FontsUI.NORMAL);
        contenidorSelector.add(etiquetaDivisa);

        selector.setMaximumSize(new Dimension(180, 30));
        contenidorSelector.add(selector);

        capçalera.add(contenidorSelector, BorderLayout.EAST);
        principal.add(capçalera, BorderLayout.NORTH);

        int numComponents = components.length;
        JPanel graella = Panells.crear(new GridLayout(1, numComponents, 15, 15));
        for (Component c : components) {
            graella.add(c);
        }

        principal.add(graella, BorderLayout.CENTER);

        return principal;
    }

    private JPanel crearSeccioAmbPanell(String titol, JPanel contingut) {
        JPanel panell = new JPanel(new BorderLayout(10, 10));

        JLabel etiqueta = EtiquetaUI.crear(titol);
        etiqueta.setFont(FontsUI.TITOL);

        panell.add(etiqueta, BorderLayout.NORTH);
        panell.add(contingut, BorderLayout.CENTER);

        return panell;
    }

    private JPanel afegirFilesDeTargetes(JPanel contenidor, List<TargetaEstadistica> targetes, int maxPerFila) {
        for (int i = 0; i < targetes.size(); i += maxPerFila) {
            int finalIndex = Math.min(i + maxPerFila, targetes.size());
            int numTargetesEnAquestaFila = finalIndex - i;

            JPanel fila = Panells.crear(new GridLayout(1, numTargetesEnAquestaFila, 15, 15));
            fila.setOpaque(false);

            for (int j = i; j < finalIndex; j++) {
                fila.add(targetes.get(j));
            }

            contenidor.add(fila);
        }

        return contenidor;
    }

    private void actualitzar(TargetaEstadistica targeta, Number valor) {
        if (valor == null) {
            targeta.setValor("0");
            return;
        } else {
            targeta.setValor(formatador.format(valor));
        }
    }

    public void refrescar() {
        carregarDades();
        revalidate();
        repaint();
    }

    @Override
    public Dimension getMaximumSize() {
        return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        return new Dimension(Math.max(d.width, 200), Math.max(d.height, 100));
    }
}
