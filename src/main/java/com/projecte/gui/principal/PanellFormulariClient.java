package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.daos.servei.ServeiPreu;
import com.projecte.configuracio.daos.servei.ServeisPerPlataforma;
import com.projecte.configuracio.daos.servei.excepcions.cli.*;
import com.projecte.gui.tema.ComboBoxRenderer;
import com.projecte.gui.tema.PlaceHolderTextField;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class PanellFormulariClient extends JPanel {
    private Integer idClientActual;
    private final ServeiPreu serveiPreu;

    private PlaceHolderTextField textNomClient;
    private JComboBox<PlataformaContacte> comboPlataforma;
    private JComboBox<String> comboServeiSolicitat;
    private JComboBox<Divisa> comboDivisaSeleccionada;
    private JComboBox<Pais> comboPais;
    private PlaceHolderTextField textPreuIntroduit;
    private PlaceHolderTextField textPreuEuros;
    private PlaceHolderTextField textPreuUSD;
    private PlaceHolderTextField textPreuMXN;
    private PlaceHolderTextField textNumHores;
    private PlaceHolderTextField textPreuTotalHores;
    private PlaceHolderTextField textDataRebuda;
    private PlaceHolderTextField textDataPrevista;
    private PlaceHolderTextField textDataFinal;
    private JComboBox<EstatComanda> comboEstatComanda;

    public PanellFormulariClient() {
        serveiPreu = new ServeiPreu();

        inicialitzarComponents();
        configurarLayout();
        configurarEvents();
        actualitzarServeis();
        actualitzarVisibilitatUpwork();
    }

    private void validarDades() {
        validarNom();
        validarSelectors();
        validarImport();
        validarDates();
    }

    public Client obtenirClient() {
        validarDades();

        Client client = new Client();

        if (idClientActual != null) {
            client.setId(idClientActual);
        }

        assignarDadesBasiques(client);
        assignarPreus(client);
        asignarDates(client);
        assignarConversions(client);

        return client;
    }

    public void carregarClient(Client client) {
        idClientActual = client.getId();
        textNomClient.setText(client.getNomClient());
        comboPlataforma.setSelectedItem(client.getContacte());
        comboServeiSolicitat.setSelectedItem(client.getServeiSolicitat());
        comboDivisaSeleccionada.setSelectedItem(client.getDivisa());
        comboPais.setSelectedItem(client.getPais());
        textPreuIntroduit.setText(client.getPreuIntroduit().toString());
        textNumHores.setText(String.valueOf(client.getNumHoresTreballades()));
        textPreuTotalHores.setText(client.getPreuTotalHores().toString());
        textDataRebuda.setText(client.getDataRebuda().toString());
        textDataPrevista.setText(client.getDataEntregaPrevista().toString());
        textDataFinal.setText(client.getDataEntregaFinal() != null
                ? client.getDataEntregaFinal().toString()
                : "");
        comboEstatComanda.setSelectedItem(client.getEstat());

        actualitzarCampsPreuHores();
        actualitzarConversions();
    }

    public void netejar() {
        idClientActual = null;
        textNomClient.setText("");
        comboPlataforma.setSelectedIndex(0);
        comboDivisaSeleccionada.setSelectedIndex(0);
        comboPais.setSelectedIndex(0);
        textPreuIntroduit.setText("");
        textPreuEuros.setText("");
        textPreuUSD.setText("");
        textPreuMXN.setText("");
        textNumHores.setText("");
        textPreuTotalHores.setText("");
        textDataRebuda.setText("");
        textDataPrevista.setText("");
        textDataFinal.setText("");
        comboEstatComanda.setSelectedIndex(0);

        actualitzarServeis();
    }

    private void inicialitzarComponents() {
        textNomClient = new PlaceHolderTextField(20, "Escriu el nom del client");

        comboPlataforma = new JComboBox<>();
        comboPlataforma.addItem(null);
        for (PlataformaContacte pc : PlataformaContacte.values()) {
            comboPlataforma.addItem(pc);
        }
        comboPlataforma.setRenderer(new ComboBoxRenderer("Selecciona la plataforma"));
        comboPlataforma.setSelectedIndex(0);
        comboPlataforma.setMaximumRowCount(8);

        comboServeiSolicitat = new JComboBox<>();
        comboServeiSolicitat.addItem(null);
        comboServeiSolicitat.setRenderer(new ComboBoxRenderer("Selecciona el servei"));
        comboServeiSolicitat.setSelectedIndex(0);
        comboServeiSolicitat.setMaximumRowCount(8);

        comboDivisaSeleccionada = new JComboBox<>();
        comboDivisaSeleccionada.addItem(null);
        for (Divisa d : Divisa.values()) {
            comboDivisaSeleccionada.addItem(d);
        }
        comboDivisaSeleccionada.setRenderer(new ComboBoxRenderer("Selecciona la divisa"));
        comboDivisaSeleccionada.setSelectedIndex(0);

        comboPais = new JComboBox<>();
        comboPais.addItem(null);
        for (Pais p : Pais.values()) {
            comboPais.addItem(p);
        }
        comboPais.setRenderer(new ComboBoxRenderer("Selecciona el país"));
        comboPais.setSelectedIndex(0);

        textPreuIntroduit = new PlaceHolderTextField(10, "Preu a introduir");
        textPreuEuros = new PlaceHolderTextField(10, "€");
        textPreuUSD = new PlaceHolderTextField(10, "US$");
        textPreuMXN = new PlaceHolderTextField(10, "MX$");
        textNumHores = new PlaceHolderTextField(10, "Nº d'hores treballades");
        textPreuTotalHores = new PlaceHolderTextField(10, "Preu total per hores");
        textDataRebuda = new PlaceHolderTextField(10, "AAAA-MM-DD");
        textDataPrevista = new PlaceHolderTextField(10, "AAAA-MM-DD");
        textDataFinal = new PlaceHolderTextField(10, "AAAA-MM-DD");

        comboEstatComanda = new JComboBox<>();
        comboEstatComanda.addItem(null);
        for (EstatComanda ec : EstatComanda.values()) {
            comboEstatComanda.addItem(ec);
        }
        comboEstatComanda.setRenderer(new ComboBoxRenderer("Selecciona l'estat"));
        comboEstatComanda.setSelectedIndex(0);

        textPreuEuros.setEditable(false);
        textPreuEuros.setFocusable(false);
        textPreuEuros.setBorder(null);
        textPreuEuros.setBackground(getBackground());

        textPreuUSD.setEditable(false);
        textPreuUSD.setFocusable(false);
        textPreuUSD.setBorder(null);
        textPreuUSD.setBackground(getBackground());

        textPreuMXN.setEditable(false);
        textPreuMXN.setEditable(false);
        textPreuMXN.setBorder(null);
        textPreuMXN.setBackground(getBackground());

        textPreuTotalHores.setEditable(false);

        actualitzarCampsPreuHores();
    }

    private void configurarLayout() {
        setLayout(new GridBagLayout());

        setBorder(BorderFactory.createTitledBorder("DADES DEL CLIENT"));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        int xLabel = 0;
        int xCamp = 1;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Nom del client:"), gbc);

        gbc.gridx = xCamp;
        add(textNomClient, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Plataforma de contacte:"), gbc);

        gbc.gridx = xCamp;
        add(comboPlataforma, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Servei sol·licitat:"), gbc);

        gbc.gridx = xCamp;
        add(comboServeiSolicitat, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Divisa seleccionada:"), gbc);

        gbc.gridx = xCamp;
        add(comboDivisaSeleccionada, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("País del client:"), gbc);

        gbc.gridx = xCamp;
        add(comboPais, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Preu introduit:"), gbc);

        gbc.gridx = xCamp;
        add(textPreuIntroduit, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Preu en €:"), gbc);

        gbc.gridx = xCamp;
        add(textPreuEuros, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Preu en $USD:"), gbc);

        gbc.gridx = xCamp;
        add(textPreuUSD, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Preu en $MXN:"), gbc);

        gbc.gridx = xCamp;
        add(textPreuMXN, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Nº hores treballades:"), gbc);

        gbc.gridx = xCamp;
        add(textNumHores, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Preu total hores:"), gbc);

        gbc.gridx = xCamp;
        add(textPreuTotalHores, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Data de rebuda:"), gbc);

        gbc.gridx = xCamp;
        add(textDataRebuda, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Data prevista d'entrega:"), gbc);

        gbc.gridx = xCamp;
        add(textDataPrevista, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Data d'entrega final:"), gbc);

        gbc.gridx = xCamp;
        add(textDataFinal, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        add(new JLabel("Estat de la comanda:"), gbc);

        gbc.gridx = xCamp;
        add(comboEstatComanda, gbc);

        fila++;

        gbc.gridx = xLabel;
        gbc.gridy = fila;
        gbc.weighty = 1.0;

        add(Box.createVerticalGlue(), gbc);
    }

    private void configurarEvents() {
        comboPlataforma.addActionListener(e -> {
            actualitzarCampsPreuHores();
            actualitzarServeis();
            actualitzarVisibilitatUpwork();
            actualitzarTotalHores();
        });

        comboDivisaSeleccionada.addActionListener(e -> {
            actualitzarConversions();
            actualitzarTotalHores();
        });

        textPreuIntroduit.addActionListener(e -> actualitzarConversions());

        textNumHores.addActionListener(e -> actualitzarTotalHores());

        textDataFinal.getDocument().addDocumentListener(crearDocumentListener(this::actualitzarCampsPreuHores));
    }

    private void actualitzarServeis() {
        comboServeiSolicitat.removeAllItems();
        comboServeiSolicitat.addItem(null);
        comboServeiSolicitat.setRenderer(new ComboBoxRenderer("Selecciona el servei"));

        PlataformaContacte plata = (PlataformaContacte) comboPlataforma.getSelectedItem();

        if (plata == null) {
            comboServeiSolicitat.setSelectedIndex(0);
            return;
        }

        ServeisPerPlataforma.obtenirServeis(plata).forEach(comboServeiSolicitat::addItem);
        comboServeiSolicitat.setSelectedIndex(0);
    }

    private void actualitzarConversions() {
        try {
            Client client = obtenirClient();

            Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(client);

            textPreuEuros.setText(conversions.get(Divisa.EURO).toString());

            textPreuUSD.setText(conversions.get(Divisa.USD).toString());

            textPreuMXN.setText(conversions.get(Divisa.MXN).toString());
        } catch (Exception ignored) {

        }
    }

    private void actualitzarTotalHores() {
        PlataformaContacte plata = (PlataformaContacte) comboPlataforma.getSelectedItem();

        if (plata == null || plata != PlataformaContacte.UPWORK) {
            textPreuTotalHores.setText("");
            return;
        }

        try {
            int hores = Integer.parseInt(textNumHores.getText());

            Divisa div = (Divisa) comboDivisaSeleccionada.getSelectedItem();

            BigDecimal total = serveiPreu.calcularPreuTotalHores(hores, div);

            textPreuTotalHores.setText(total.toString());
        } catch (Exception ignored) {

        }
    }

    private void validarNom() {
        if (textNomClient.getText().isBlank()) {
            throw new NomInvalidException("Has d'introduir el nom del client");
        }
    }

    private void validarSelectors() {
        if (comboPlataforma.getSelectedItem() == null) {
            throw new PlataformaNulaException("Has de seleccionar la plataforma de contacte");
        }

        if (comboServeiSolicitat.getSelectedItem() == null) {
            throw new ServeiInvalidException("Has de seleccionar el servei que ha sol·licitat el client");
        }


        if (comboDivisaSeleccionada.getSelectedItem() == null) {
            throw new DivisaNoValidaException("Selecciona la divisa amb la que treballes amb el client");
        }

        if (comboPais.getSelectedItem() == null) {
            throw new PaisNoValidException("Selecciona un país");
        }

        if (comboEstatComanda.getSelectedItem() == null) {
            throw new EstatInvalidException("Selecciona l'estat de la comanda");
        }
    }


    private void validarImport() {
        try {
            PlataformaContacte plataforma = (PlataformaContacte) comboPlataforma.getSelectedItem();
            EstatComanda estat = (EstatComanda) comboEstatComanda.getSelectedItem();

            if (plataforma == PlataformaContacte.UPWORK) {
                if (estat == EstatComanda.ENTREGADA) {
                    int hores = Integer.parseInt(textNumHores.getText().trim());

                    if (hores <= 0) {
                        throw new QuantitatInvalidaException("Has d'introduir un nombre superior a zero");
                    }
                }
            } else {
                BigDecimal preu = new BigDecimal(textPreuIntroduit.getText().trim());

                if (preu.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new QuantitatInvalidaException("El preu ha de ser major a zero");
                }
            }
        } catch (NumberFormatException ex) {
            throw new QuantitatInvalidaException("El preu o les hores ténen un format invàlid");
        }
    }

    private void validarDates() {
        try {
            LocalDate.parse(textDataRebuda.getText().trim());
        } catch (Exception ex) {
            throw new DataInvalidaException("La data de rebuda és invàlida (AAAA-MM-DD)");
        }

        try {
            LocalDate.parse(textDataPrevista.getText().trim());
        } catch (Exception ex) {
            throw new DataInvalidaException("La data prevista d'entrega és invàlida (AAAA-MM-DD)");
        }

        if (!textDataFinal.getText().isBlank()) {
            try {
                LocalDate.parse(textDataFinal.getText().trim());
            } catch (Exception ex) {
                throw new DataInvalidaException("La data final és invàlida (AAAA-MM-DD)");
            }
        }
    }

    //Nous mètodes per assignar dades
    private void assignarDadesBasiques(Client client) {
        client.setNomClient(textNomClient.getText().trim());
        client.setContacte((PlataformaContacte) comboPlataforma.getSelectedItem());
        client.setServeiSolicitat((String) comboServeiSolicitat.getSelectedItem());
        client.setDivisa((Divisa) comboDivisaSeleccionada.getSelectedItem());
        client.setPais((Pais) comboPais.getSelectedItem());
        client.setEstat((EstatComanda) comboEstatComanda.getSelectedItem());
    }

    private void assignarPreus(Client client) {
        BigDecimal preuIntroduit = BigDecimal.ZERO;

        if (!textPreuIntroduit.getText().isBlank()) {
            preuIntroduit = new BigDecimal(textPreuIntroduit.getText().trim());
        }

        client.setPreuIntroduit(preuIntroduit);

        int hores = 0;

        if (!textNumHores.getText().isBlank()) {
            hores = Integer.parseInt(textNumHores.getText().trim());
        }

        client.setNumHoresTreballades(hores);

        BigDecimal preuTotal = BigDecimal.ZERO;

        if (!textPreuTotalHores.getText().isBlank()) {
            preuTotal = new BigDecimal(textPreuTotalHores.getText().trim());
        }

        client.setPreuTotalHores(preuTotal);
    }

    private void asignarDates(Client client) {
        client.setDataRebuda(LocalDate.parse(textDataRebuda.getText().trim()));

        client.setDataEntregaPrevista(LocalDate.parse(textDataPrevista.getText().trim()));

        if (!textDataFinal.getText().isBlank()) {
            client.setDataEntregaFinal(LocalDate.parse(textDataFinal.getText().trim()));
        } else {
            client.setDataEntregaFinal(null);
        }
    }

    private void assignarConversions(Client client) {
        Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(client);

        client.setPreuEuros(conversions.get(Divisa.EURO));
        client.setPreuUSD(conversions.get(Divisa.USD));
        client.setPreuMXN(conversions.get(Divisa.MXN));

        if (client.getContacte() == PlataformaContacte.UPWORK) {
            client.setPreuIntroduit(BigDecimal.ZERO);
        }
    }

    private void actualitzarVisibilitatUpwork() {
        PlataformaContacte plata = (PlataformaContacte) comboPlataforma.getSelectedItem();

        boolean upwork = plata == PlataformaContacte.UPWORK;

        textNumHores.setEnabled(upwork);
        textPreuTotalHores.setEnabled(upwork);
    }

    private void actualitzarCampsPreuHores() {
        PlataformaContacte plataforma = (PlataformaContacte) comboPlataforma.getSelectedItem();

        boolean plataformaSeleccionada = plataforma != null;
        boolean upwork = plataforma == PlataformaContacte.UPWORK;
        boolean entregat = !textDataFinal.getText().isBlank();

        textPreuIntroduit.setEditable(plataformaSeleccionada && !upwork);
        textPreuIntroduit.setFocusable(plataformaSeleccionada && !upwork);

        textNumHores.setEditable(plataformaSeleccionada && upwork && entregat);
        textNumHores.setFocusable(plataformaSeleccionada && upwork && entregat);

        if (!upwork) {
            textNumHores.setText("");
            textPreuTotalHores.setText("");
        }

        if (upwork){
            textPreuIntroduit.setText("");
        }
    }

    private DocumentListener crearDocumentListener(Runnable accio) {
        return new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                accio.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                accio.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                accio.run();
            }
        };
    }
}
