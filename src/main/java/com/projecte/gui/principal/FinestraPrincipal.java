package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.*;
import com.projecte.configuracio.servei.dtos.EstatDivisesDTO;
import com.projecte.configuracio.servei.filtres.FiltreClient;
import com.projecte.gui.dashboard.PanellDashboard;
import com.projecte.gui.estadistiques.PanellEstadistiques;
import com.projecte.gui.recordatoris.DialogRecordatoris;
import com.projecte.gui.recordatoris.PanellRecordatoris;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.basics.BarraEinesUI;
import com.projecte.gui.tema.components.basics.BarraEstatUI;
import com.projecte.gui.tema.components.basics.EtiquetaUI;
import com.projecte.gui.tema.components.compostos.PanellDividitUI;
import com.projecte.gui.tema.components.compostos.PanellUI;
import com.projecte.gui.tema.components.compostos.PestanyesUI;
import com.projecte.gui.tema.listeners.EscoltadorsAccionsUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.AWTEvent;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;
import java.awt.event.MouseEvent;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import java.util.List;

public class FinestraPrincipal extends JFrame {
    private final ServeiClient serveiClient;
    private final ServeiRecordatoris serveiRecordatoris;
    private final PanellCerca panellCerca;
    private final PanellTaulaClients panellTaulaClients;
    private final PanellFormulariClient panellFormulariClient;
    private final Navegador navegador;
    private final ServeiSessioUsuari serveiSessioUsuari;
    private final ServeiDashboard serveiDashboard;
    private final ServeiEstadistiques serveiEstadistiques;
    private final ServeiExportacions serveiExportacions;
    private final ServeiCanviTaxa serveiCanviTaxa;

    private PestanyesUI pestanyes;

    private PanellDashboard panellDashboard;
    private PanellEstadistiques panellEstadistiques;
    private PanellRecordatoris panellRecordatoris;

    private JButton botoNou;
    private JButton botoDesar;
    private JButton botoModificar;
    private JButton botoEliminar;
    private JButton botoConfiguracio;
    private JButton botoTancarSessio;
    private JButton botoExportar;
    private JButton botoActualitzarDivises;

    private JLabel etiquetaEstatDivises;

    private Timer temporitzador;

    private BarraEinesUI barraEines;
    private BarraEstatUI barraEstat;

    private int indexRecordatoris;

    public FinestraPrincipal(ServeiClient serveiClient, ServeiRecordatoris serveiRecordatoris, ServeiSessioUsuari serveiSessioUsuari, PanellFormulariClient panellFormulariClient, PanellTaulaClients panellTaulaClients, PanellCerca panellCerca, Navegador navegador, ServeiDashboard serveiDashboard, ServeiEstadistiques serveiEstadistiques, ServeiExportacions serveiExportacions, ServeiCanviTaxa serveiCanviTaxa) {
        this.serveiClient = serveiClient;
        this.serveiRecordatoris = serveiRecordatoris;
        this.panellFormulariClient = panellFormulariClient;
        this.panellTaulaClients = panellTaulaClients;
        this.panellCerca = panellCerca;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.navegador = navegador;
        this.serveiDashboard = serveiDashboard;
        this.serveiEstadistiques = serveiEstadistiques;
        this.serveiExportacions = serveiExportacions;
        this.serveiCanviTaxa = serveiCanviTaxa;

        inicialitzarComponents();
        configurarFinestra();
        configurarBarraEines();
        configurarPestanyes();
        configurarLayout();
        configurarEvents();
        configurarBarraEstat();

        panellCerca.afegirListenerCanvis(this::reiniciarTemporitzador);
        configurarTemporitzadorCerca();

        carregarClients();

        actualitzarPestanyaRecordatoris();

        navegador.registrarPrincipal(this);

        getRootPane().setDefaultButton(botoDesar);

        Toolkit.getDefaultToolkit().addAWTEventListener(new AWTEventListener() {
            @Override
            public void eventDispatched(AWTEvent event) {
                if (event instanceof MouseEvent && event.getID() == MouseEvent.MOUSE_PRESSED) {
                    MouseEvent me = (MouseEvent) event;

                    if (me.getButton() == MouseEvent.BUTTON1 && me.getComponent() != null) {
                        JTable taulaClicada = (JTable) SwingUtilities.getAncestorOfClass(JTable.class, me.getComponent());
                        JPopupMenu menuClicat = (JPopupMenu) SwingUtilities.getAncestorOfClass(JPopupMenu.class, me.getComponent());
                        JButton botoClicat = (JButton) SwingUtilities.getAncestorOfClass(JButton.class, me.getComponent());

                        boolean esDinsDelFormulari = SwingUtilities.isDescendingFrom(me.getComponent(), panellFormulariClient);
                        boolean esPressionaModificar = SwingUtilities.isDescendingFrom(me.getComponent(), botoModificar);
                        boolean esPressionaEliminar = SwingUtilities.isDescendingFrom(me.getComponent(), botoEliminar);
                        if (taulaClicada == null && menuClicat == null && botoClicat == null && !esDinsDelFormulari && !esPressionaModificar && !esPressionaEliminar) {
                            deseleccionarTotesLesTaules();
                        }
                    }
                }
            }
        }, AWTEvent.MOUSE_EVENT_MASK);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        panellDashboard = new PanellDashboard(serveiDashboard);
        panellEstadistiques = new PanellEstadistiques(serveiEstadistiques, serveiCanviTaxa);
        panellRecordatoris = new PanellRecordatoris(serveiRecordatoris);
        pestanyes = new PestanyesUI();
        barraEstat = new BarraEstatUI();

        etiquetaEstatDivises = EtiquetaUI.crear("carregant estat de les divises...");
        etiquetaEstatDivises.setFont(FontsUI.PETITA);

        botoActualitzarDivises = Botons.botoSecundari("actualitzarTaxes", "actualitzar.svg");
        botoActualitzarDivises.setToolTipText("Força la connexió amb FreeCurrencyAPI");

        inicialitzarBotons();
    }

    private void inicialitzarBotons() {
        botoNou = Botons.botoPrimari("Nou", "nou.svg");
        botoDesar = Botons.botoPrimari("Desar", "afegir.svg");
        botoModificar = Botons.botoSecundari("Modificar", "editar.svg");
        botoEliminar = Botons.botoPerillos("Eliminar", "eliminar.svg");
        botoTancarSessio = Botons.botoPerillos("Tancar la sessió", "tancarSessio.svg");
        botoConfiguracio = Botons.botoSecundari("Configuració", "configuracio.svg");
        botoExportar = Botons.botoSecundari("Exportar", "exportar.svg");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - " + serveiSessioUsuari.obtenirUsuariActual().getNomUsuari());

        setSize(MidesUI.FINESTRA_GRAN);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        add(barraEines, BorderLayout.NORTH);
        add(pestanyes, BorderLayout.CENTER);

        JPanel panellInferior = Panells.crear(new BorderLayout());
        panellInferior.add(barraEstat, BorderLayout.CENTER);

        JPanel panellDivises = Panells.crear(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panellDivises.add(etiquetaEstatDivises);
        panellDivises.add(botoActualitzarDivises);

        panellInferior.add(panellDivises, BorderLayout.EAST);

        add(panellInferior, BorderLayout.SOUTH);
    }

    private JSplitPane crearPanellDividit() {
        JScrollPane scrollFormulari = Panells.scroll(panellFormulariClient);
        scrollFormulari.setBorder(null);
        scrollFormulari.getVerticalScrollBar().setUnitIncrement(16);

        JSplitPane dividit = PanellDividitUI.horitzontal(panellTaulaClients, scrollFormulari);

        dividit.setDividerLocation(0.60);
        dividit.setResizeWeight(0.60);

        return dividit;
    }

    private JPanel crearPanellClients() {
        JPanel panell = new JPanel(new BorderLayout());

        panell.add(panellCerca, BorderLayout.NORTH);
        panell.add(crearPanellDividit(), BorderLayout.CENTER);

        return panell;
    }

    private JPanel crearPanellDashboard() {
        return Panells.ambBorderLayout(panellDashboard);
    }

    private JPanel crearPanellEstadistiques() {
        return Panells.ambBorderLayout(panellEstadistiques);
    }

    private JPanel crearPanellRecordatoris() {
        return Panells.ambBorderLayout(panellRecordatoris);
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

        botoConfiguracio.addActionListener(e -> navegador.obrirConfiguracio());

        botoTancarSessio.addActionListener(e -> tancarSessio());

        botoExportar.addActionListener(e -> obrirExportacio());

        EscoltadorsAccionsUI.afegir(botoActualitzarDivises, () -> {
            botoActualitzarDivises.setEnabled(false);
            etiquetaEstatDivises.setText("actualitzant...");
            etiquetaEstatDivises.setForeground(Color.GRAY);

            new Thread(() -> {
                String resultat = serveiCanviTaxa.forçarActualitzacioManual();

                SwingUtilities.invokeLater(() -> {
                    actualitzarVisualitzacioEstatDivises();
                    botoActualitzarDivises.setEnabled(true);

                    if (!resultat.contains("Error")) {
                        Dialogs.info(this, "S'ha aconseguit establir connexió amb l'API");
                    } else {
                        Dialogs.avis(this, "No s'ha pogut establir connexió amb l'API. Es fan servir les últimes dades registrades o les estàtiques");
                    }
                });
            }).start();
        });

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
        barraEines = new BarraEinesUI();

        afegirBotonsBarra();
    }

    private void configurarBarraEstat() {
        barraEstat.netejarEsquerra();
        actualitzarBarraEstat();
    }

    private void configurarPestanyes() {
        pestanyes.afegirPestanya("Dashboard", crearPanellDashboard());
        pestanyes.afegirPestanya("Clients", crearPanellClients());
        pestanyes.afegirPestanya("Estadístiques", crearPanellEstadistiques());

        indexRecordatoris = pestanyes.getTabCount();
        pestanyes.afegirPestanya("Recordatoris", crearPanellRecordatoris());
    }

    private void actualitzarDashboard() {
        panellDashboard.actualitzar();
    }

    private void afegirBotonsBarra() {
        barraEines.afegir(botoNou);
        barraEines.afegir(botoDesar);
        barraEines.afegir(botoModificar);
        barraEines.afegir(botoEliminar);
        barraEines.afegirSeparador();
        barraEines.afegir(botoExportar);
        barraEines.afegirSeparador();
        barraEines.afegir(botoConfiguracio);
        barraEines.afegirEspaiFlexible();
        barraEines.afegir(botoTancarSessio);
    }

    private void configurarTemporitzadorCerca() {
        temporitzador = new Timer(500, e -> cercarClients());
        temporitzador.setRepeats(false);
    }

    private void reiniciarTemporitzador() {
        temporitzador.restart();
    }

    private void carregarClients() {
        panellCerca.netejar();
        cercarClients();
    }

    private void cercarClients() {
        FiltreClient filtre = panellCerca.obtenirFiltre();

        List<Client> clients = serveiClient.cercarClients(filtre);

        panellTaulaClients.actualitzar(clients);
    }

    private void desarClient() {
        executar(() -> {
            Client client = panellFormulariClient.obtenirClient();

            serveiClient.desar(client);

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

    private void mostrarRecordatoris() {
        new DialogRecordatoris(this, serveiRecordatoris);

        actualitzarVista();
        actualitzarPestanyaRecordatoris();
    }

    private void actualitzarPestanyaRecordatoris() {
        int quantitat = serveiRecordatoris.quantitatPendents();

        String titol = quantitat > 0
                ? "Recordatoris (" + quantitat + ")"
                : "Recordatoris";

        pestanyes.canviarTitol(indexRecordatoris, titol);
    }

    private void actualitzarVista() {
        cercarClients();
        actualitzarDashboard();
        panellEstadistiques.refrescar();
        panellRecordatoris.refrescar();

        actualitzarBarraEstat();

        actualitzarPestanyaRecordatoris();

        panellTaulaClients.netejarSeleccio();
    }

    private void actualitzarBarraEstat() {
        barraEstat.mostrarUsuari(serveiSessioUsuari.obtenirUsuariActual().getNomUsuari());
        barraEstat.mostrarComandes(serveiClient.obtenirTots().size());
        barraEstat.mostrarRecordatoris(serveiRecordatoris.quantitatPendents());
    }

    private void finalitzarOperacio() {
        actualitzarVista();
        netejarFormulari();
    }

    private void netejarFormulari() {
        panellFormulariClient.netejar();
        panellTaulaClients.netejarSeleccio();
    }

    private void obrirExportacio() {
        navegador.obrirExportacions(this);
    }

    private void executar(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception ex) {
            ex.printStackTrace();
            Dialogs.error(this, ex);
        }
    }

    private void actualitzarVisualitzacioEstatDivises() {
        EstatDivisesDTO estat = serveiCanviTaxa.obtenirEstatActual();

        etiquetaEstatDivises.setText(estat.getTextEstat());
        etiquetaEstatDivises.setToolTipText(estat.getToolTip());

        if (estat.isEsOnline()) {
            etiquetaEstatDivises.setForeground(ColorsUI.EXIT);
        } else {
            etiquetaEstatDivises.setForeground(ColorsUI.ERROR);
        }
    }

    private void deseleccionarTotesLesTaules() {
        if (panellTaulaClients != null && panellTaulaClients.getTaula() != null) {
            panellTaulaClients.getTaula().clearSelection();
        }

        if (panellDashboard != null) {
            panellDashboard.desseleccionarTot();
        }

        if (panellRecordatoris != null) {
            panellRecordatoris.desSeleccionarTot();
        }
    }
}
