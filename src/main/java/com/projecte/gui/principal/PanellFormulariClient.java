package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiPreu;
import com.projecte.configuracio.servei.ServeisPerPlataforma;
import com.projecte.configuracio.servei.excepcions.cli.*;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.basics.CampTextUI;
import com.projecte.gui.tema.components.basics.ComboBoxUI;
import com.projecte.gui.tema.components.basics.EtiquetaUI;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.listeners.EscoltadorsAccionsUI;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class PanellFormulariClient extends JPanel {

    private Integer idClientActual;
    private final ServeiPreu serveiPreu;

    private PlaceHolderTextField textNomClient;
    private JComboBox<PlataformaContacte> comboPlataforma;
    private JComboBox<String> comboServeiSolicitat;
    private JComboBox<Divisa> comboDivisaSeleccionada;
    private JComboBox<Pais> comboPais;
    private PlaceHolderTextField textPreuIntroduit;
    private PlaceHolderTextField textNumHores;
    private PlaceHolderTextField textPreuTotalHores;
    private PlaceHolderTextField textDataRebuda;
    private PlaceHolderTextField textDataPrevista;
    private PlaceHolderTextField textDataFinal;
    private JComboBox<EstatComanda> comboEstatComanda;

    private JLabel etiquetaBaseImposable;
    private JLabel etiquetaComissio;
    private JLabel etiquetaBeneficiBrut;
    private JLabel etiquetaIva;
    private JLabel etiquetaBeneficiNet;
    private final NumberFormat formatMoneda = NumberFormat.getCurrencyInstance(new Locale("ca", "ES"));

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
        setLayout(new BorderLayout());

        JPanel panellFormulari = Panells.formulariAmbTitol("DADES DEL CLIENT");

        GridBagConstraints gbc = FormulariUI.crearConstraints();

        int fila = 0;

        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Nom del client:", textNomClient);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Plataforma de contacte:", comboPlataforma);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Servei sol·licitat:", comboServeiSolicitat);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Divisa:", comboDivisaSeleccionada);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "País:", comboPais);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Preu introduït:", textPreuIntroduit);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Nº d'hores treballades:", textNumHores);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Preu total hores:", textPreuTotalHores);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Data de rebuda:", textDataRebuda);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Data prevista d'entrega:", textDataPrevista);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Data d'entrega final:", textDataFinal);
        FormulariUI.afegirFila(panellFormulari, gbc, fila++, "Estat de la comanda:", comboEstatComanda);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weighty = 1.0;

        panellFormulari.add(Box.createVerticalGlue(), gbc);
        add(panellFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        EscoltadorsAccionsUI.afegir(comboPlataforma, () -> {
            actualitzarDivisaPerDefecte();
            actualitzarCampsPreuHores();
            actualitzarServeis();
            actualitzarVisibilitatUpwork();
            actualitzarTotalHores();
            actualitzarEstatPerDataFinal();
        });

        EscoltadorsAccionsUI.afegir(comboDivisaSeleccionada, () -> {
            actualitzarTotalHores();
        });

        EscoltadorsAccionsUI.afegir(this::actualitzarTotalHores, textNumHores);
        EscoltadorsAccionsUI.afegir(() -> {
            actualitzarCampsPreuHores();
            actualitzarTotalHores();
        }, textDataFinal);

        comboEstatComanda.addActionListener(e -> {
            if (ComboBoxUI.obtenir(comboEstatComanda) == EstatComanda.ENTREGADA) {
                if (CampTextUI.obtenirText(textDataFinal).isBlank()) {
                    CampTextUI.establirValor(textDataFinal, LocalDate.now());
                }
            }
        });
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

    private void actualitzarDivisaPerDefecte() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        if (plataforma == PlataformaContacte.UPWORK || plataforma == PlataformaContacte.FIVERR) {
            ComboBoxUI.establirValor(comboDivisaSeleccionada, Divisa.USD);
        } else if (plataforma == PlataformaContacte.WALLAPOP) {
            ComboBoxUI.establirValor(comboDivisaSeleccionada, Divisa.EURO);
        }
    }



    private Client crearClientTemporal() {
        Client client = new Client();
        client.setContacte(ComboBoxUI.obtenir(comboPlataforma));
        client.setDivisa(ComboBoxUI.obtenir(comboDivisaSeleccionada));
        client.setPreuIntroduit(CampTextUI.obtenirBigDecimal(textPreuIntroduit));

        try {
            client.setNumHoresTreballades(CampTextUI.obtenirInteger(textNumHores));
        } catch (Exception ignored) {
            client.setNumHoresTreballades(0);
        }

        return client;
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

            BigDecimal preuPerHora = serveiPreu.obtenirPreuPerHora(divisa);
            BigDecimal total = preuPerHora.multiply(BigDecimal.valueOf(hores));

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
            client.setNumHoresTreballades(textHores.isBlank() ? 0 : CampTextUI.obtenirInteger(textNumHores));
        } else {
            String textPreu = CampTextUI.obtenirText(textPreuIntroduit);
            client.setPreuIntroduit(textPreu.isBlank() ? BigDecimal.ZERO : CampTextUI.obtenirBigDecimal(textPreuIntroduit));
            client.setNumHoresTreballades(0);
        }
    }

    private void assignarDates(Client client) {
        client.setDataRebuda(CampTextUI.obtenirData(textDataRebuda));
        client.setDataEntregaPrevista(CampTextUI.obtenirData(textDataPrevista));
        client.setDataEntregaFinal(CampTextUI.obtenirData(textDataFinal));
    }

    private void actualitzarVisibilitatUpwork() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);

        boolean upwork = plataforma == PlataformaContacte.UPWORK;

        CampTextUI.habilitar(upwork, textNumHores, textPreuTotalHores);
    }

    private void actualitzarCampsPreuHores() {
        PlataformaContacte plataforma = ComboBoxUI.obtenir(comboPlataforma);
        boolean upwork = plataforma == PlataformaContacte.UPWORK;
        boolean preuEditable = plataforma == PlataformaContacte.WALLAPOP || plataforma == PlataformaContacte.FIVERR;

        boolean teDataFinal = false;
        try {
            teDataFinal = CampTextUI.obtenirData(textDataFinal) != null;
        } catch (Exception ignored) {

        }

        CampTextUI.configurarCamp(textPreuIntroduit, preuEditable);
        CampTextUI.configurarCamp(textNumHores, upwork && teDataFinal);
        CampTextUI.configurarCamp(textPreuTotalHores, false);

        if (upwork) {
            CampTextUI.netejar(textPreuIntroduit);

            String horesActuals = CampTextUI.obtenirText(textNumHores);
            boolean horesBuides = (horesActuals == null || horesActuals.isBlank() || horesActuals.equals("0"));

            if (!teDataFinal && horesBuides) {
                CampTextUI.netejar(textNumHores, textPreuTotalHores);
            }
        } else {
            CampTextUI.netejar(textNumHores, textPreuTotalHores);
        }
    }

    private Client crearClient() {
        try {
            LocalDate dataFinal = CampTextUI.obtenirData(textDataFinal);

            if (dataFinal != null) {
                ComboBoxUI.establirValor(comboEstatComanda, EstatComanda.ENTREGADA);
            }
        } catch (Exception ignored) {

        }

        if (ComboBoxUI.obtenir(comboEstatComanda) == EstatComanda.ENTREGADA) {
            String textData = CampTextUI.obtenirText(textDataFinal);

            if (textData.isBlank()) {
                CampTextUI.establirValor(textDataFinal, LocalDate.now().toString());
            }
        }

        Client client = new Client();

        if (idClientActual != null) {
            client.setId(idClientActual);
        }

        assignarDadesBasiques(client);
        assignarPreus(client);
        assignarDates(client);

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

    private JPanel crearPanellDetallEconomic() {
        JPanel panell = Panells.formulariAmbTitol("Desglossament econòmic (Només lectura)");
        panell.setLayout(new GridLayout(2, 2, 15, 15));
        panell.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        etiquetaBaseImposable = EtiquetaUI.crear("0.00");
        etiquetaComissio = EtiquetaUI.crear("0.00");
        etiquetaBeneficiBrut = EtiquetaUI.crear("0.00");
        etiquetaIva = EtiquetaUI.crear("0.00");
        etiquetaBeneficiNet = EtiquetaUI.crear("0.00");

        etiquetaBeneficiNet.setFont(FontsUI.TITOL);
        etiquetaBeneficiNet.setForeground(ColorsUI.EXIT);

        panell.add(crearFilaDetall("Ingressos bruts:", etiquetaBaseImposable));
        panell.add(crearFilaDetall("Comissió plataforma:", etiquetaComissio));
        panell.add(crearFilaDetall("Benefici brut:", etiquetaBeneficiBrut));
        panell.add(crearFilaDetall("IVA a pagar:", etiquetaIva));
        panell.add(crearFilaDetall("BENEFICI NET REAL:", etiquetaBeneficiNet));

        return panell;
    }

    private JPanel crearFilaDetall(String titol, JLabel valor) {
        JPanel fila = Panells.horitzontal();
        fila.add(EtiquetaUI.crear(titol));
        fila.add(Box.createHorizontalGlue());
        fila.add(valor);
        return fila;
    }

    public void actualitzarDetallEconomic(Client client) {
        if (client == null || client.getBaseImposable() == null) {
            etiquetaBaseImposable.setText("0.00");
            etiquetaComissio.setText("0.00");
            etiquetaBeneficiBrut.setText("0.00");
            etiquetaIva.setText("0.00");
            etiquetaBeneficiNet.setText("0.00");
            return;
        }

        Divisa divisa = client.getDivisa() != null ? client.getDivisa() : Divisa.EURO;
        String codiDivisa = divisa.name();

        etiquetaBaseImposable.setText(formatMoneda.format(client.getBaseImposable()));
        etiquetaComissio.setText(formatMoneda.format(client.getComissioImport()));
        etiquetaBeneficiBrut.setText(formatMoneda.format(client.getBeneficiBrut()));
        etiquetaIva.setText(formatMoneda.format(client.getIvaImport()));
        etiquetaBeneficiNet.setText(formatMoneda.format(client.getBeneficiNet()));
    }

    private boolean hiHaDataEntregaFinal() {
        return !CampTextUI.obtenirText(textDataFinal).isBlank();
    }

    private void actualitzarEstatPerDataFinal() {
        String dataFinalText = CampTextUI.obtenirText(textDataFinal);

        if (!dataFinalText.isBlank()) {
            try {
                CampTextUI.obtenirData(textDataFinal);

                ComboBoxUI.establirValor(comboEstatComanda, EstatComanda.ENTREGADA);
            } catch (Exception ignored) {

            }
        }
    }
}
