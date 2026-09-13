package com.projecte.gui.principal;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

import com.projecte.classes.enums.cli.*;
import com.projecte.configuracio.servei.ServeisPerPlataforma;
import com.projecte.configuracio.servei.filtres.FiltreClient;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.MidesUI;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.basics.CampTextUI;
import com.projecte.gui.tema.components.basics.DateChooserUI;
import com.projecte.gui.tema.components.basics.ComboBoxUI;
import com.projecte.gui.tema.components.basics.EtiquetaUI;
import com.projecte.gui.tema.listeners.EscoltadorDocumentsUI;
import com.toedter.calendar.JDateChooser;
import lombok.Getter;

@Getter
public class PanellCerca extends JPanel{
    private PlaceHolderTextField textNom;
    private JComboBox<PlataformaContacte> comboPlataforma;
    private JComboBox<String> comboServei;
    private JComboBox<Divisa> comboDivisa;
    private JComboBox<Pais> comboPais;
    private JComboBox<EstatComanda> comboEstat;
    private JComboBox<PrioritatComanda> comboPrioritat;

    private JDateChooser dataRebudaDesDe;
    private JDateChooser dataRebudaFinsA;
    private JDateChooser dataPrevistaDesDe;
    private JDateChooser dataPrevistaFinsA;
    private JDateChooser dataEntregaDesDe;
    private JDateChooser dataEntregaFinsA;

    private JButton botoCerca;
    private JButton botoMostrarTots;

    public PanellCerca() {
        inicialitzarComponents();
        inicialitzarCombos();
        configurarAmplades();
        configurarLayout();
    }

    private void inicialitzarComponents() {
        textNom = new PlaceHolderTextField(30, "Nom del client...");

        dataRebudaDesDe = DateChooserUI.crear();
        dataRebudaFinsA = DateChooserUI.crear();

        dataPrevistaDesDe = DateChooserUI.crear();
        dataPrevistaFinsA = DateChooserUI.crear();

        dataEntregaDesDe = DateChooserUI.crear();
        dataEntregaFinsA = DateChooserUI.crear();

        botoCerca = Botons.botoPrimari("Cercar", "cercar.svg");
        botoMostrarTots = Botons.botoSecundari("Mostrar tots", "mostrarTots.svg");
    }

    private void inicialitzarCombos() {
        comboPlataforma = ComboBoxUI.crear(PlataformaContacte.values(), "Escull la plataforma");

        comboServei = new JComboBox<>();
        comboServei.addItem("Tots");
        comboPlataforma.addActionListener(e -> actualitzarServeis());
        actualitzarServeis();

        comboDivisa = ComboBoxUI.crear(Divisa.values(), "Escull la divisa");
        comboPais = ComboBoxUI.crear(Pais.values(), "Escull el país");
        comboEstat = ComboBoxUI.crear(EstatComanda.values(), "Escull l'estat");
        comboPrioritat = ComboBoxUI.crear(PrioritatComanda.values(), "Escull la prioritat");
    }

    private void configurarAmplades() {
        MidesUI.aplicar(textNom, MidesUI.CAMP_GRAN);

        MidesUI.aplicar(
                MidesUI.COMBO_GRAN,
                comboPlataforma,
                comboServei,
                comboPais,
                comboDivisa,
                comboEstat,
                comboPrioritat
        );
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel panellFiltres = Panells.panellTransparent();

        panellFiltres.add(Panells.crearFila(
                EtiquetaUI.crear("Nom:"), textNom,
                EtiquetaUI.crear("Plataforma:"), comboPlataforma,
                EtiquetaUI.crear("Servei:"), comboServei,
                EtiquetaUI.crear("País"), comboPais,
                EtiquetaUI.crear("Divisa:"), comboDivisa
        ));

        panellFiltres.add(Panells.crearFila(
                EtiquetaUI.crear("Estat:"), comboEstat,
                EtiquetaUI.crear("Prioritat"), comboPrioritat,
                EtiquetaUI.crear("Rebut des de:"), dataRebudaDesDe,
                EtiquetaUI.crear("Rebut fins a:"), dataRebudaFinsA,
                EtiquetaUI.crear("Entrega des de:"), dataEntregaDesDe,
                EtiquetaUI.crear("Entrega fins a:"), dataEntregaFinsA
        ));

        panellFiltres.add(Panells.crearFila(
                EtiquetaUI.crear("Prevista des de:"), dataPrevistaDesDe,
                EtiquetaUI.crear("Prevista fins a:"), dataPrevistaFinsA
        ));

        JScrollPane scrollFiltres = Panells.scroll(panellFiltres);

        JPanel panellBotons = Panells.botonsFlow(botoCerca, botoMostrarTots);

        add(scrollFiltres, BorderLayout.CENTER);
        add(panellBotons, BorderLayout.SOUTH);
    }

    public void netejar() {
        CampTextUI.netejar(textNom);

        ComboBoxUI.netejar(
                comboPlataforma,
                comboServei,
                comboPais,
                comboDivisa,
                comboEstat,
                comboPrioritat
        );

        DateChooserUI.netejar(
                dataRebudaDesDe,
                dataRebudaFinsA,
                dataPrevistaDesDe,
                dataPrevistaFinsA,
                dataEntregaDesDe,
                dataEntregaFinsA
        );
    }

    public void addCercarListener(ActionListener listener) {
        botoCerca.addActionListener(listener);
    }

    public void addMostrarTotsListener(ActionListener listener) {
        botoMostrarTots.addActionListener(e -> {
            netejar();
            listener.actionPerformed(e);
        });
    }

    private void actualitzarServeis() {
        if (comboServei == null) {
            return;
        }

        comboServei.removeAllItems();
        comboServei.addItem("Tots");

        PlataformaContacte plataforma = (PlataformaContacte) comboPlataforma.getSelectedItem();

        if (plataforma == null) {
            return;
        }

        for (String servei : ServeisPerPlataforma.obtenirServeis(plataforma)) {
            comboServei.addItem(servei);
        }

        comboServei.setSelectedIndex(0);
    }

    public FiltreClient obtenirFiltre() {
        String servei = (String) comboServei.getSelectedItem();
        if ("Tots".equals(servei)) {
            servei = null;
        }

        return FiltreClient.builder()
                .nom(textNom.getText().trim())
                .plataforma((PlataformaContacte) comboPlataforma.getSelectedItem())
                .servei(servei)
                .pais((Pais) comboPais.getSelectedItem())
                .divisa((Divisa) comboDivisa.getSelectedItem())
                .estat((EstatComanda) comboEstat.getSelectedItem())
                .prioritat((PrioritatComanda) comboPrioritat.getSelectedItem())
                .dataRebudaDesDe(DateChooserUI.obtenirData(dataRebudaDesDe))
                .dataRebudaFinsA(DateChooserUI.obtenirData(dataRebudaFinsA))
                .dataPrevistaDesDe(DateChooserUI.obtenirData(dataPrevistaDesDe))
                .dataPrevistaFinsA(DateChooserUI.obtenirData(dataPrevistaFinsA))
                .dataEntregaDesDe(DateChooserUI.obtenirData(dataEntregaDesDe))
                .dataEntregaFinsA(DateChooserUI.obtenirData(dataEntregaFinsA))
                .build();
    }

    public void afegirListenerCanvis(Runnable accio) {
        textNom.getDocument().addDocumentListener(EscoltadorDocumentsUI.crear(accio));

        ComboBoxUI.afegirListener(
                accio,
                comboPlataforma,
                comboServei,
                comboDivisa,
                comboPais,
                comboEstat,
                comboPrioritat
        );

        DateChooserUI.afegirListener(
                accio,
                dataRebudaDesDe,
                dataRebudaFinsA,
                dataPrevistaDesDe,
                dataPrevistaFinsA,
                dataEntregaDesDe,
                dataEntregaFinsA
        );
    }
}
