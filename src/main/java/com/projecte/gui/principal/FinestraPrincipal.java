package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiClient;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.configuracio.servei.ServeiSessioUsuari;
import com.projecte.gui.recordatoris.DialogRecordatoris;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.List;

public class FinestraPrincipal extends JFrame {
    private final ServeiClient serveiClient;
    private final ServeiRecordatoris serveiRecordatoris;
    private final PanellCerca panellCerca;
    private final PanellTaulaClients panellTaulaClients;
    private final PanellFormulariClient panellFormulariClient;
    private final Navegador navegador;
    private final ServeiSessioUsuari serveiSessioUsuari;

    //Implementar ServeiBenefici a futur
    //private final ServeiBenefici serveiBenefici;

    private JButton botoNou;
    private JButton botoDesar;
    private JButton botoModificar;
    private JButton botoEliminar;
    private JButton botoConfiguracio;
    private JButton botoTancarSessio;
    private JButton botoEstadistiques;

    private Timer temporitzador;

    private JToolBar barraEines;

    public FinestraPrincipal(ServeiClient serveiClient, ServeiRecordatoris serveiRecordatoris, ServeiSessioUsuari serveiSessioUsuari, PanellFormulariClient panellFormulariClient, PanellTaulaClients panellTaulaClients, PanellCerca panellCerca, Navegador navegador) {
        this.serveiClient = serveiClient;
        this.serveiRecordatoris = serveiRecordatoris;
        this.panellFormulariClient = panellFormulariClient;
        this.panellTaulaClients = panellTaulaClients;
        this.panellCerca = panellCerca;
        //this.serveiBenefici = serveiBenefici;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarBarraEines();
        configurarLayout();
        configurarEvents();

        configurarCercaTempsReal();
        configurarTemporitzadorCerca();

        carregarClients();

        comprovarRecordatoris();

        navegador.registrarPrincipal(this);

        getRootPane().setDefaultButton(botoDesar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        inicialitzarBotons();
    }

    private void inicialitzarBotons() {
        botoNou = Botons.botoPrimari("Nou", "nou.png");
        botoDesar = Botons.botoPrimari("Desar", "desar.png");
        botoModificar = Botons.botoSecundari("Modificar", "modificar.png");
        botoEliminar = Botons.botoPerillos("Eliminar", "eliminar.png");
        botoTancarSessio = Botons.botoPerillos("Tancar la sessió", "tancarSessio.png");
        botoEstadistiques = Botons.botoSecundari("Estadístiques", "estadistiques.png");
        botoConfiguracio = Botons.botoSecundari("Configuració", "configuracio.png");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - " + serveiSessioUsuari.obtenirUsuariActual().getNomUsuari());

        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        add(crearPanellNord(), BorderLayout.NORTH);
        add(crearPanellDividit(), BorderLayout.CENTER);
    }

    private JSplitPane crearPanellDividit() {
        JSplitPane dividit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panellTaulaClients, panellFormulariClient);

        dividit.setDividerLocation(850);
        dividit.setResizeWeight(0.60);

        return dividit;
    }

    private JPanel crearPanellNord() {
        JPanel panell = new JPanel(new BorderLayout());

        panell.add(barraEines, BorderLayout.NORTH);
        panell.add(panellCerca, BorderLayout.SOUTH);

        return panell;
    }

    private void configurarEvents() {
        panellCerca.addCercarListener(e -> cercarClients());
        panellCerca.addMostrarTotsListener(e -> carregarClients());

        botoNou.addActionListener(e -> {
            panellFormulariClient.netejar();
            panellTaulaClients.netejarSeleccio();
        });
        botoDesar.addActionListener(e -> desarClient());
        botoModificar.addActionListener(e -> modificarClient());
        botoEliminar.addActionListener(e -> eliminarClient());

        botoEstadistiques.addActionListener(e -> navegador.obrirFinestraEstadistiques());

        botoConfiguracio.addActionListener(e -> navegador.obrirConfiguracio());

        botoTancarSessio.addActionListener(e -> tancarSessio());

        configurarSeleccioTaula();
    }

    private void configurarSeleccioTaula() {
        panellTaulaClients.getTaula().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }

            Client client = panellTaulaClients.getClientSeleccionat();

            if (client != null) {
                panellFormulariClient.carregarClient(client);
            }
        });
    }

    private void configurarBarraEines() {
        barraEines = new JToolBar();

        barraEines.setFloatable(false);
        barraEines.setRollover(true);

        afegirBotonsBarra();
    }

    private void afegirBotonsBarra() {
        barraEines.add(botoNou);
        barraEines.add(botoDesar);
        barraEines.add(botoModificar);
        barraEines.add(botoEliminar);
        barraEines.addSeparator(new Dimension(15, 0));
        barraEines.add(botoEstadistiques);
        barraEines.add(botoConfiguracio);
        barraEines.add(Box.createHorizontalGlue());
        barraEines.add(botoTancarSessio);
    }

    private void configurarCercaTempsReal() {
        panellCerca.getTextCerca().getDocument().addDocumentListener(crearDocumentListener());
    }

    private void configurarTemporitzadorCerca() {
        temporitzador = new Timer(300, e -> cercarClients());
        temporitzador.setRepeats(false);
    }

    private void reiniciarTemporitzador() {
        temporitzador.restart();
    }

    private void carregarClients() {
        executar(() -> {
            List<Client> clients = serveiClient.obtenirTots();
            panellTaulaClients.carregarClients(clients);
        });
    }

    private void cercarClients() {
        executar(() -> {
            String text = panellCerca.obtenirTextCerca();

            List<Client> clients = serveiClient.cercar(text);

            panellTaulaClients.carregarClients(clients);
        });
    }

    private void desarClient() {
        executar(() -> {
            Client client = panellFormulariClient.obtenirClient();

            serveiClient.desar(client);

            //Funcionalitat a implementar en el futur
            //serveiBenefici.actualitzar(client);

            finalitzarOperacio();

            Dialogs.info(this, "Comanda desada correctament");
        });
    }

    private void modificarClient() {
        executar(() -> {
            Client client = panellFormulariClient.obtenirClient();
            serveiClient.modificar(client);

            finalitzarOperacio();

            Dialogs.info(this, "La comanda s'ha modificat correctament");
        });
    }

    private void eliminarClient() {
        executar(() -> {
            Client client = panellTaulaClients.getClientSeleccionat();

            if (client == null) {
                Dialogs.info(this, "Selecciona una comanda");
                return;
            }

            if (!Dialogs.confirmar(this, "Segur que vols eliminar aquesta comanda?")) {
                return;
            }

            serveiClient.eliminar(client);

            finalitzarOperacio();
        });
    }

    private void tancarSessio() {
        if (!Dialogs.confirmar(this, "Segur que vols tancar la teva sessió?")) {
            return;
        }

        serveiSessioUsuari.tancarSessio();

        navegador.tancarSessio();
    }

    private void comprovarRecordatoris() {
        if (serveiRecordatoris.hiHaRecordatoris()) {
            new DialogRecordatoris(this, serveiRecordatoris);
        }
    }

    private void actualitzarVista() {
        carregarClients();
        comprovarRecordatoris();

        panellTaulaClients.netejarSeleccio();
    }

    private void finalitzarOperacio() {
        actualitzarVista();
        netejarFormulari();
    }

    private void netejarFormulari() {
        panellFormulariClient.netejar();
        panellTaulaClients.netejarSeleccio();
    }

    private DocumentListener crearDocumentListener() {
        return new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                reiniciarTemporitzador();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                reiniciarTemporitzador();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                reiniciarTemporitzador();
            }
        };
    }

    private void executar(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }
}
