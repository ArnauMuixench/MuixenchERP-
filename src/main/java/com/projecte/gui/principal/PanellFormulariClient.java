package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiPreu;
import com.projecte.configuracio.servei.ServeisPerPlataforma;
import com.projecte.configuracio.servei.excepcions.cli.*;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.basics.CampTextUI;
import com.projecte.gui.tema.components.basics.ComboBoxUI;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.listeners.EscoltadorsAccionsUI;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.List;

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
        this.idClientActual = client.getId();

        carregarDadesBasiques(client);
        carregarPreus(client);
        carregarDates(client);

        actualitzarCampsPreuHores();
        actualitzarConversions();
    }

    private void carregarDadesBasiques(Client client) {
        CampTextUI.establirValor(textNomClient, client.getNomClient());
        ComboBoxUI.establirValor(comboPlataforma, client.getContacte());
        ComboBoxUI.establirValor(comboServeiSolicitat, client.getServeiSolicitat());
        ComboBoxUI.establirValor(comboDivisaSeleccionada, client.getDivisa());
        ComboBoxUI.establirValor(comboPais, client.getPais());
        ComboBoxUI.establirValor(comboEstatComanda, client.getEstat());
    }

    private void carregarPreus(Client client) {
        CampTextUI.establirValor(textPreuIntroduit, client.getPreuIntroduit());
        CampTextUI.establirValor(textNumHores, client.getNumHoresTreballades());
        CampTextUI.establirValor(textPreuTotalHores, client.getPreuTotalHores());
    }

    private void carregarDates(Client client) {
        CampTextUI.establirValor(textDataRebuda, client.getDataRebuda());
        CampTextUI.establirValor(textDataPrevista, client.getDataEntregaPrevista());
        CampTextUI.establirValor(textDataFinal, client.getDataEntregaFinal());
    }

    public void netejar() {
        idClientActual = null;

        netejarDadesBasiques();
        netejarPreus();
        netejarDates();

        actualitzarServeis();
    }

    private void netejarDadesBasiques() {
        idClientActual = null;
        CampTextUI.netejar(textNomClient);
        ComboBoxUI.netejar(
                comboPlataforma,
                comboServeiSolicitat,
                comboDivisaSeleccionada,
                comboPais,
                comboEstatComanda
        );
    }

    private void netejarPreus() {
        CampTextUI.netejar(
                textPreuIntroduit,
                textPreuEuros,
                textPreuUSD,
                textPreuMXN,
                textNumHores,
                textPreuTotalHores
        );
    }

    private void netejarDates() {
        CampTextUI.netejar(textDataRebuda, textDataPrevista, textDataFinal);
    }

    private void inicialitzarComponents() {
        inicialitzarCampsText();
        inicialitzarCombos();

        actualitzarCampsPreuHores();
    }

    private void inicialitzarCampsText() {
        textNomClient = CampTextUI.crearNomClient();
        textPreuIntroduit = CampTextUI.crearPreu();
        textPreuEuros = CampTextUI.crearCalculat("€");
        textPreuUSD = CampTextUI.crearCalculat("US$");
        textPreuMXN = CampTextUI.crearCalculat("MX$");
        textNumHores = CampTextUI.crearHores();
        textPreuTotalHores = CampTextUI.crearCalculat("Preu total hores");
        textDataRebuda = CampTextUI.crearData();
        textDataPrevista = CampTextUI.crearData();
        textDataFinal = CampTextUI.crearData();
    }

    private void inicialitzarCombos() {
        comboPlataforma = ComboBoxUI.crear(PlataformaContacte.values(), "Selecciona la plataforma");

        comboServeiSolicitat = ComboBoxUI.crear();
        ComboBoxUI.configurarPlaceholder(comboServeiSolicitat, "Selecciona el servei");

        comboDivisaSeleccionada = ComboBoxUI.crear(Divisa.values(), "Selecciona la divisa");
        comboPais = ComboBoxUI.crear(Pais.values(), "Selecciona el país");

        comboEstatComanda = ComboBoxUI.crear(EstatComanda.values(), "Selecciona l'estat de la comanda");
    }

    private void configurarLayout() {
        Panells.configurarFormulari(this, "DADES DEL CLIENT");

        GridBagConstraints gbc = FormulariUI.crearConstraints();

        int fila = 0;

        FormulariUI.afegirFila(this, gbc, fila++, "Nom del client:", textNomClient);
        FormulariUI.afegirFila(this, gbc, fila++, "Plataforma de contacte:", comboPlataforma);
        FormulariUI.afegirFila(this, gbc, fila++, "Servei sol·licitat:", comboServeiSolicitat);
        FormulariUI.afegirFila(this, gbc, fila++, "Divisa:", comboDivisaSeleccionada);
        FormulariUI.afegirFila(this, gbc, fila++, "País:", comboPais);
        FormulariUI.afegirFila(this, gbc, fila++, "Preu introduït:", textPreuIntroduit);
        FormulariUI.afegirFila(this, gbc, fila++, "Preu en Euros:", textPreuEuros);
        FormulariUI.afegirFila(this, gbc, fila++, "Preu en $USD:", textPreuUSD);
        FormulariUI.afegirFila(this, gbc, fila++, "Preu en $MXN:", textPreuMXN);
        FormulariUI.afegirFila(this, gbc, fila++, "Nº d'hores treballades:", textNumHores);
        FormulariUI.afegirFila(this, gbc, fila++, "Preu total hores:", textPreuTotalHores);
        FormulariUI.afegirFila(this, gbc, fila++, "Data de rebuda:", textDataRebuda);
        FormulariUI.afegirFila(this, gbc, fila++, "Data prevista d'entrega:", textDataPrevista);
        FormulariUI.afegirFila(this, gbc, fila++, "Data d'entrega final:", textDataFinal);
        FormulariUI.afegirFila(this, gbc, fila++, "Estat de la comanda:", comboEstatComanda);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weighty = 1.0;

        add(Box.createVerticalGlue(), gbc);
    }

    private void configurarEvents() {
        EscoltadorsAccionsUI.afegir(comboPlataforma, () -> {
            actualitzarCampsPreuHores();
            actualitzarServeis();
            actualitzarVisibilitatUpwork();
            actualitzarTotalHores();
        });

        EscoltadorsAccionsUI.afegir(comboDivisaSeleccionada, () -> {
            actualitzarConversions();
            actualitzarTotalHores();
        });

        EscoltadorsAccionsUI.afegir(this::actualitzarConversions, textPreuIntroduit);
        EscoltadorsAccionsUI.afegir(this::actualitzarTotalHores, textNumHores);
        EscoltadorsAccionsUI.afegir(() -> {
            actualitzarCampsPreuHores();
            actualitzarTotalHores();
        }, textDataFinal);
    }



    private void actualitzarServeis() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        if (plataforma == null) {
            ComboBoxUI.actualitzarItems(
                    comboServeiSolicitat,
                    List.of(),
                    true
            );
            return;
        }

        ComboBoxUI.actualitzarItems(
                comboServeiSolicitat, ServeisPerPlataforma.obtenirServeis(plataforma), true
                );
    }

    private void actualitzarConversions() {
        try {
            PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);
            Divisa divisa = ComboBoxUI.obtenir(comboDivisaSeleccionada);

            if (plataforma == null || divisa == null || CampTextUI.obtenirText(textPreuIntroduit).isBlank()) {
                netejarConversions();
                return;
            }

            Client client = crearClientTemporal();

            Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(client);

            mostrarConversions(conversions);
        } catch (Exception ex) {
            netejarConversions();
        }
    }

    private Client crearClientTemporal() {
        Client client = new Client();
        client.setContacte(ComboBoxUI.obtenir(comboPlataforma));
        client.setDivisa(ComboBoxUI.obtenir(comboDivisaSeleccionada));
        client.setPreuIntroduit(CampTextUI.obtenirBigDecimal(textPreuIntroduit));

        return client;
    }

    private void mostrarConversions(Map<Divisa, BigDecimal> conversions) {
        CampTextUI.establirValor(textPreuEuros, conversions.get(Divisa.EURO));
        CampTextUI.establirValor(textPreuUSD, conversions.get(Divisa.USD));
        CampTextUI.establirValor(textPreuMXN, conversions.get(Divisa.MXN));
    }

    private void netejarConversions() {
        CampTextUI.netejar(
                textPreuEuros,
                textPreuUSD,
                textPreuMXN
        );
    }

    private void actualitzarTotalHores() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        if (plataforma != PlataformaContacte.UPWORK) {
            netejarPreuTotalHores();
            return;
        }

        try {
            LocalDate dataFinal = CampTextUI.obtenirData(textDataFinal);

            if (dataFinal == null) {
                netejarPreuTotalHores();
                return;
            }

            int hores = CampTextUI.obtenirInteger(textNumHores);
            Divisa divisa = ComboBoxUI.obtenir(comboDivisaSeleccionada);

            if (divisa == null || hores <= 0) {
                netejarPreuTotalHores();
                return;
            }

            BigDecimal total = serveiPreu.calcularPreuTotalHores(hores, divisa);

            CampTextUI.establirValor(textPreuTotalHores, total);
        } catch (Exception ignored) {
            netejarPreuTotalHores();
        }
    }

    private void netejarPreuTotalHores() {
        CampTextUI.netejar(textPreuTotalHores);
    }

    private void validarNom() {
        String nom = CampTextUI.obtenirText(textNomClient);

        if (nom.isBlank()) {
            throw new NomInvalidException("Has d'introduir el nom del client");
        }
    }

    private void validarSelectors() {
        ComboBoxUI.validar(comboPlataforma, new PlataformaNulaException("Has de seleccionar la plataforma"));
        ComboBoxUI.validar(comboServeiSolicitat, new ServeiInvalidException("Has de seleccionar el servei"));
        ComboBoxUI.validar(comboDivisaSeleccionada, new DivisaNoValidaException("Has de seleccionar la divisa"));
        ComboBoxUI.validar(comboPais,new PaisNoValidException("Has de seleccionar el país"));
        ComboBoxUI.validar(comboEstatComanda, new EstatInvalidException("Has de seleccionar l'estat de la comanda"));
    }

    private void validarImport() {

        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        if (plataforma == PlataformaContacte.UPWORK) {
            validarHores();
        } else {
            validarPreu();
        }
    }

    private void validarDates() {
        CampTextUI.obtenirData(textDataRebuda);
        CampTextUI.obtenirData(textDataPrevista);
        CampTextUI.obtenirData(textDataFinal);
    }

    //Nous mètodes per assignar dades
    private void assignarDadesBasiques(Client client) {
        client.setNomClient(textNomClient.getText().trim());
        client.setContacte(ComboBoxUI.obtenir(comboPlataforma));
        client.setServeiSolicitat(ComboBoxUI.obtenir(comboServeiSolicitat));
        client.setDivisa(ComboBoxUI.obtenir(comboDivisaSeleccionada));
        client.setPais(ComboBoxUI.obtenir(comboPais));
        client.setEstat(ComboBoxUI.obtenir(comboEstatComanda));
    }

    private void assignarPreus(Client client) {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        if (plataforma == PlataformaContacte.UPWORK) {
            client.setPreuIntroduit(BigDecimal.ZERO);

            if (!hiHaDataEntregaFinal()) {
                client.setNumHoresTreballades(0);
                return;
            }

            String textHores = CampTextUI.obtenirText(textNumHores);

            if (textHores.isBlank()) {
                client.setNumHoresTreballades(0);
            } else {
                client.setNumHoresTreballades(
                        CampTextUI.obtenirInteger(textNumHores)
                );
            }
            return;
        }

        String textPreu = CampTextUI.obtenirText(textPreuIntroduit);

        if (textPreu.isBlank()) {
            client.setPreuIntroduit(BigDecimal.ZERO);
        } else {
            client.setPreuIntroduit(CampTextUI.obtenirBigDecimal(textPreuIntroduit));
        }
        client.setNumHoresTreballades(0);
    }

    private void asignarDates(Client client) {
        client.setDataRebuda(CampTextUI.obtenirData(textDataRebuda));
        client.setDataEntregaPrevista(CampTextUI.obtenirData(textDataPrevista));
        client.setDataEntregaFinal(CampTextUI.obtenirData(textDataFinal));
    }

    private void assignarConversions(Client client) {
        boolean cancelada = client.getEstat() == EstatComanda.CANCELADA;
        boolean plataformaSenseData =
                (client.getContacte() == PlataformaContacte.UPWORK ||
                        client.getContacte() == PlataformaContacte.FIVERR ||
                        client.getContacte() == PlataformaContacte.WALLAPOP)
                        && client.getDataEntregaFinal() == null;

        if (cancelada || plataformaSenseData) {
            client.setPreuEuros(BigDecimal.ZERO);
            client.setPreuUSD(BigDecimal.ZERO);
            client.setPreuMXN(BigDecimal.ZERO);
            client.setPreuTotalHores(BigDecimal.ZERO);
            return;
        }

        Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(client);

        client.setPreuEuros(conversions.get(Divisa.EURO));
        client.setPreuUSD(conversions.get(Divisa.USD));
        client.setPreuMXN(conversions.get(Divisa.MXN));
    }

    private void actualitzarVisibilitatUpwork() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        boolean upwork = plataforma == PlataformaContacte.UPWORK;

        CampTextUI.habilitar(upwork, textNumHores, textPreuTotalHores);
    }

    private void actualitzarCampsPreuHores() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        boolean upwork = plataforma == PlataformaContacte.UPWORK;
        boolean preuEditable =
                plataforma == PlataformaContacte.WALLAPOP ||
                plataforma == PlataformaContacte.FIVERR;

        boolean teDataFinal = false;

        try {
            teDataFinal = CampTextUI.obtenirData(textDataFinal) != null;
        } catch (Exception ignored) {

        }

        CampTextUI.configurarCamp(textPreuIntroduit, preuEditable);

        CampTextUI.configurarCamp(
                textNumHores,
                upwork && teDataFinal
        );

        CampTextUI.configurarCamp(
                textPreuTotalHores,
                false
        );

        CampTextUI.configurarCamp(textPreuTotalHores, false);

        if (upwork){
            CampTextUI.netejar(textPreuIntroduit);

            if (!teDataFinal) {
                CampTextUI.netejar(textNumHores, textPreuTotalHores);
            }
        } else {
            CampTextUI.netejar(textNumHores, textPreuTotalHores);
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
        EstatComanda estat = ComboBoxUI.obtenir(comboEstatComanda);

        if (estat != EstatComanda.ENTREGADA) {
            return;
        }

        int hores = CampTextUI.obtenirInteger(textNumHores);

        if (hores <= 0) {
            throw new QuantitatInvalidaException("Has d'introduir un número superior a zero");
        }
    }

    private void validarPreu() {
        EstatComanda estat = ComboBoxUI.obtenir(comboEstatComanda);
        String textPreu = CampTextUI.obtenirText(textPreuIntroduit);

        if (estat == EstatComanda.CANCELADA && textPreu.isBlank()) {
            return;
        }

        BigDecimal preu = CampTextUI.obtenirBigDecimal(textPreuIntroduit);

        if (preu.compareTo(BigDecimal.ZERO) <= 0) {
            throw new QuantitatInvalidaException("El preu ha de ser major a zero");
        }
    }

    private boolean hiHaDataEntregaFinal() {
        return !CampTextUI.obtenirText(textDataFinal).isBlank();
    }
}
