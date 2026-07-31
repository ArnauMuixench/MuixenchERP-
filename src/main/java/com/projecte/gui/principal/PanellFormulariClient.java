package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiPreu;
import com.projecte.configuracio.servei.ServeisPerPlataforma;
import com.projecte.configuracio.servei.excepcions.cli.*;
import com.projecte.gui.render.ComboBoxRenderer;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.GridBagConstraintsUtil;
import com.projecte.gui.tema.apis.Panells;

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

    public PanellFormulariClient(ServeiPreu serveiPreu) {
        this.serveiPreu = serveiPreu;

        inicialitzarComponents();
        configurarLayout();
        configurarEvents();
        actualitzarServeis();
        actualitzarVisibilitatUpwork();
    }

    private void validarDades() {
        validarDadesBasiques();
        validarDadesEconomiques();
        validarDadesTemporals();
    }

    private void validarDadesBasiques() {
        validarNom();
        validarSelectors();
    }

    private void validarDadesEconomiques() {
        validarImport();
    }

    private void validarDadesTemporals() {
        validarDates();
    }

    public Client obtenirClient() {
        validarDades();

        return crearClient();
    }

    public void carregarClient(Client client) {
        carregarDadesBasiques(client);
        carregarPreus(client);
        carregarDates(client);

        actualitzarCampsPreuHores();
        actualitzarConversions();
    }

    private void carregarDadesBasiques(Client client) {
        textNomClient.setText(client.getNomClient());
        comboPlataforma.setSelectedItem(client.getContacte());
        comboServeiSolicitat.setSelectedItem(client.getServeiSolicitat());
        comboDivisaSeleccionada.setSelectedItem(client.getDivisa());
        comboPais.setSelectedItem(client.getPais());
        comboEstatComanda.setSelectedItem(client.getEstat());
    }

    private void carregarPreus(Client client) {
        textPreuIntroduit.setText(client.getPreuIntroduit().toString());
        textNumHores.setText(String.valueOf(client.getNumHoresTreballades()));
        textPreuTotalHores.setText(client.getPreuTotalHores().toString());
    }

    private void carregarDates(Client client) {
        textDataRebuda.setText(client.getDataRebuda().toString());
        textDataPrevista.setText(client.getDataEntregaPrevista().toString());

        textDataFinal.setText(
                client.getDataEntregaFinal() != null
                ? client.getDataEntregaFinal().toString()
                        : ""
        );
    }

    public void netejar() {
        netejarDadesBasiques();
        netejarPreus();
        netejarDates();

        actualitzarServeis();
    }

    private void netejarDadesBasiques() {
        idClientActual = null;
        textNomClient.setText("");
        comboPlataforma.setSelectedItem(0);
        comboServeiSolicitat.setSelectedItem(0);
        comboDivisaSeleccionada.setSelectedItem(0);
        comboPais.setSelectedItem(0);
        comboEstatComanda.setSelectedItem(0);
    }

    private void netejarPreus() {
        textPreuIntroduit.setText("");
        textPreuEuros.setText("");
        textPreuUSD.setText("");
        textPreuMXN.setText("");
        textNumHores.setText("");
        textPreuTotalHores.setText("");
    }

    private void netejarDates() {
        textDataRebuda.setText("");
        textDataPrevista.setText("");
        textDataFinal.setText("");
    }

    private void inicialitzarComponents() {
        textNomClient = new PlaceHolderTextField(20, "Escriu aquí el nom");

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

        textPreuIntroduit = new PlaceHolderTextField(10, "escriu el preu");
        textPreuEuros = new PlaceHolderTextField(10, "€");
        textPreuUSD = new PlaceHolderTextField(10, "US$");
        textPreuMXN = new PlaceHolderTextField(10, "MX$");
        textNumHores = new PlaceHolderTextField(10, "Escriu aquí el Nº d'hores");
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
        textPreuMXN.setFocusable(false);
        textPreuMXN.setBorder(null);
        textPreuMXN.setBackground(getBackground());

        textPreuTotalHores.setEditable(false);
        textPreuTotalHores.setFocusable(false);
        textPreuTotalHores.setBorder(null);
        textPreuTotalHores.setBackground(getBackground());

        actualitzarCampsPreuHores();
    }

    private void configurarLayout() {
        setLayout(new GridBagLayout());

        setBorder(BorderFactory.createTitledBorder("DADES DEL CLIENT"));

        GridBagConstraints gbc = GridBagConstraintsUtil.crear();

        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        Panells.afegirFilaFormulari(this, gbc, fila++, "Nom del client:", textNomClient);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Plataforma de contacte:", comboPlataforma);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Servei sol·licitat:", comboServeiSolicitat);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Divisa:", comboDivisaSeleccionada);
        Panells.afegirFilaFormulari(this, gbc, fila++, "País:", comboPais);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Preu introduït:", textPreuIntroduit);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Preu en Euros:", textPreuEuros);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Preu en $USD:", textPreuUSD);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Preu en $MXN:", textPreuMXN);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Nº d'hores treballades:", textNumHores);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Preu total hores:", textPreuTotalHores);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Data de rebuda:", textDataRebuda);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Data prevista d'entrega:", textDataPrevista);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Data d'entrega final:", textDataFinal);
        Panells.afegirFilaFormulari(this, gbc, fila++, "Estat de la comanda:", comboEstatComanda);

        gbc.gridx = 0;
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

    private void configurarCamp(JTextField camp, boolean actiu) {
        camp.setEditable(actiu);
        camp.setFocusable(actiu);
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
            PlataformaContacte plataforma = (PlataformaContacte) comboPlataforma.getSelectedItem();
            Divisa divisa = (Divisa) comboDivisaSeleccionada.getSelectedItem();

            if (plataforma == null || divisa == null || textPreuIntroduit.getText().isBlank()) {
                textPreuEuros.setText("");
                textPreuUSD.setText("");
                textPreuMXN.setText("");
                return;
            }

            Client client = new Client();
            client.setContacte(plataforma);
            client.setDivisa(divisa);
            client.setPreuIntroduit(new BigDecimal(textPreuIntroduit.getText()));

            Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(client);

            textPreuEuros.setText(conversions.get(Divisa.EURO).toString());
            textPreuUSD.setText(conversions.get(Divisa.USD).toString());
            textPreuMXN.setText(conversions.get(Divisa.MXN).toString());
        } catch (Exception ex) {
            textPreuEuros.setText("");
            textPreuUSD.setText("");
            textPreuMXN.setText("");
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

        PlataformaContacte plataforma = (PlataformaContacte) comboPlataforma.getSelectedItem();

        if (plataforma == PlataformaContacte.UPWORK) {
            validarHores();
        } else {
            validarPreu();
        }
    }

    private void validarDates() {
        parseData(textDataRebuda.getText(), "La data de rebuda és invàlida");
        parseData(textDataPrevista.getText(), "La data d'entrega prevista és invàlida");

        if (!textDataFinal.getText().isBlank()) {
            parseData(textDataFinal.getText(), "La data final és invàlida");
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

        configurarCamp(textPreuIntroduit, plataformaSeleccionada && !upwork);
        configurarCamp(textNumHores, plataformaSeleccionada && upwork && entregat);

        if (upwork){
            textPreuIntroduit.setText("");
        } else {
            textNumHores.setText("");
            textPreuTotalHores.setText("");
        }
    }

    private Client crearClient() {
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

    private void validarHores() {
        EstatComanda estat = (EstatComanda) comboEstatComanda.getSelectedItem();

        if (estat != EstatComanda.ENTREGADA) {
            return;
        }

        try {
            int hores = Integer.parseInt(textNumHores.getText().trim());

            if (hores <= 0) {
                throw new QuantitatInvalidaException("Has d'introduir un número superior a zero");
            }
        } catch (NumberFormatException ex) {
            throw new QuantitatInvalidaException("Les hores tenen un format invàlid");
        }
    }

    private void validarPreu() {
        try {
            BigDecimal preu = new BigDecimal(textPreuIntroduit.getText().trim());

            if (preu.compareTo(BigDecimal.ZERO) <= 0) {
                throw new QuantitatInvalidaException("El preu ha de ser major a zero");
            }
        } catch (NumberFormatException ex) {
            throw new QuantitatInvalidaException("El preu té un format invàlid");
        }
    }

    private LocalDate parseData(String text, String missatge) {
        try {
            return LocalDate.parse(text.trim());
        } catch (Exception ex) {
            throw new DataInvalidaException(missatge);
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
