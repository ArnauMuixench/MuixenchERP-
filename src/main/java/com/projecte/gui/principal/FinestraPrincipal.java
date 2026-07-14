package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.configuracio.daos.servei.ServeiClient;
import com.projecte.configuracio.daos.servei.ServeiRecordatoris;
import com.projecte.configuracio.daos.servei.ServeiSessioUsuari;
import com.projecte.gui.recordatoris.DialogRecordatoris;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.List;

public class FinestraPrincipal extends JFrame {
    private final ServeiClient serveiClient;
    private final PanellCerca panellCerca;
    private final PanellTaulaClients panellTaulaClients;
    private final PanellFormulariClient panellFormulariClient;
    private final ServeiRecordatoris serveiRecordatoris;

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

    public FinestraPrincipal() {
        serveiClient = new ServeiClient();
        panellCerca = new PanellCerca();
        panellTaulaClients = new PanellTaulaClients();
        panellFormulariClient = new PanellFormulariClient();
        serveiRecordatoris = new ServeiRecordatoris();
        //serveiBenefici = new ServeiBenefici();

        inicialitzarComponents();
        configurarFinestra();
        configurarBarraEines();
        configurarLayout();
        configurarEvents();

        configurarCercaTempsReal();
        configurarTemporitzadorCerca();

        carregarClients();

        comprovarRecordatoris();

        Navegador.registrarPrincipal(this);

        getRootPane().setDefaultButton(botoDesar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        botoNou = Botons.botoPrimari("Nou", "nou.png");
        botoDesar = Botons.botoPrimari("Desar", "desar.png");
        botoModificar = Botons.botoSecundari("Modificar", "modificar.png");
        botoEliminar = Botons.botoPerillos("Eliminar", "eliminar.png");
        botoTancarSessio = Botons.botoPerillos("Tancar sessió", "tancarSessio.png");
        botoEstadistiques = Botons.botoSecundari("Estadístiques", "estadistiques.png");
        botoConfiguracio = Botons.botoSecundari("Configuració", "configuracio.png");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - " + ServeiSessioUsuari.obtenirUsuariActual().getNomUsuari());

        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JSplitPane dividit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panellTaulaClients, panellFormulariClient);

        dividit.setDividerLocation(850);
        dividit.setResizeWeight(0.60);

        JPanel panellNord = new JPanel(new BorderLayout());
        panellNord.add(barraEines, BorderLayout.NORTH);
        panellNord.add(panellCerca, BorderLayout.SOUTH);

        add(panellNord, BorderLayout.NORTH);
        add(dividit, BorderLayout.CENTER);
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

        botoEstadistiques.addActionListener(e -> obrirEstadistiques());

        botoConfiguracio.addActionListener(e -> obrirConfiguracio());

        botoTancarSessio.addActionListener(e -> tancarSessio());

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
        try {
            List<Client> clients = serveiClient.obtenirTots();

            panellTaulaClients.carregarClients(clients);
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void cercarClients() {
        try {
            String text = panellCerca.obtenirTextCerca();

            List<Client> clients = serveiClient.cercar(text);

            panellTaulaClients.carregarClients(clients);
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void desarClient() {
        try {
            Client client = panellFormulariClient.obtenirClient();

            serveiClient.desar(client);

            //Funcionalitat a implementar en el futur
            //serveiBenefici.actualitzar(client);

            refrescarVista();
            netejarFormulari();

            mostrarMissatge("Comanda desada correctament");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void modificarClient() {
        try {
            if (!panellTaulaClients.hiHaSeleccio()) {
                mostrarMissatge("Selecciona una comanda");
                return;
            }

            Client client = panellFormulariClient.obtenirClient();

            serveiClient.modificar(client);

            refrescarVista();
            netejarFormulari();

            mostrarMissatge("La comanda s'ha modificat correctament");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void eliminarClient() {
        try {
            Client client = panellTaulaClients.getClientSeleccionat();

            if (client == null) {
                mostrarMissatge("Selecciona una comanda");
                return;
            }

            if (!confirmar("Segur que vols eliminar aquesta comanda?")) {
                return;
            }

            serveiClient.eliminar(client);

            refrescarVista();
            netejarFormulari();
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void obrirEstadistiques() {
        Navegador.obrirFinestraEstadistiques();
    }

    private void obrirConfiguracio() {
        Navegador.obrirConfiguracio();
    }

    private void tancarSessio() {
        if (!confirmar("Segur que vols tancar la teva sessió?")) {
            return;
        }

        ServeiSessioUsuari.tancarSessio();

        Navegador.tancarSessio();
    }

    private void comprovarRecordatoris() {
        if (serveiRecordatoris.hiHaRecordatoris()) {
            new DialogRecordatoris(this);
        }

        new DialogRecordatoris(this);
    }

    private void mostrarMissatge(String missatge) {
        JOptionPane.showMessageDialog(this, missatge, "Informació", JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean confirmar(String missatge) {
        return JOptionPane.showConfirmDialog(this, missatge, "Confirmació", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void refrescarVista() {
        carregarClients();
        comprovarRecordatoris();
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

    private void mostrarError(Exception ex) {
        String missatge = ex.getMessage();

        if (missatge == null || missatge.isBlank()) {
            missatge = "S'ha produït un error inesperat.";
        }

        JOptionPane.showMessageDialog(this, missatge, "Error: ", JOptionPane.ERROR_MESSAGE);
    }
}
