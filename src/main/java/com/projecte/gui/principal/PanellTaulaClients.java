package com.projecte.gui.principal;

import com.projecte.classes.Client;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiPreu;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.gui.models.TaulaClients;
import com.projecte.gui.recordatoris.DialogRecordatoris;
import com.projecte.configuracio.servei.ServeiExportacions;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.components.compostos.TaulaUI;
import com.projecte.gui.tema.render.RenderEstatComanda;
import com.projecte.gui.tema.render.RendererPrioritatComanda;
import com.projecte.gui.tema.render.RenderPreu;
import com.projecte.gui.util.DialogConversionsDivisa;
import lombok.Getter;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
public class PanellTaulaClients extends JPanel {
    private final JTable taula;
    private final TaulaClients model;
    private final RendererPrioritatComanda prioritatComanda;
    private final ServeiPreu serveiPreu;
    private final ServeiExportacions serveiExportacions;

    private final RenderPreu renderPreu = new RenderPreu();
    private final RenderEstatComanda estatComanda = new RenderEstatComanda();

    private static final int[] AMPLADES = {50, 200, 160, 150, 120, 140, 100, 120, 120, 120, 110};

    public PanellTaulaClients(ServeiPreu serveiPreu, ServeiExportacions serveiExportacions) {
        this.serveiPreu = serveiPreu;
        this.serveiExportacions = serveiExportacions;

        model = new TaulaClients(new ArrayList<>());
        taula = new JTable(model);
        prioritatComanda = new RendererPrioritatComanda(model);

        configurarLayout();
        TaulaUI.configurarTaula(taula);
        taula.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        TaulaUI.configurarAmplades(taula, AMPLADES);
        configurarRenderers();
        configurarMenuContextual();
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        add(Panells.scroll(taula), BorderLayout.CENTER);
    }

    public void actualitzar(List<Client> clients) {
        model.actualitzar(clients);
    }

    public Client getClientSeleccionat() {
        int filaVista = taula.getSelectedRow();

        if (filaVista == -1) {
            return null;
        }

        int filaModel = taula.convertRowIndexToModel(filaVista);

        return model.getClientAt(filaModel);
    }

    public List<Client> getClientsSeleccionats() {
        int[] filesVista = taula.getSelectedRows();
        List<Client> clientsSeleccionats = new ArrayList<>();

        for (int filaVista : filesVista) {
            int filaModel = taula.convertRowIndexToModel(filaVista);
            clientsSeleccionats.add(model.getClientAt(filaModel));
        }

        return clientsSeleccionats;
    }

    public void netejarSeleccio() {
        taula.clearSelection();
    }

    public boolean hiHaSeleccio() {
        return taula.getSelectedRow() != -1;
    }

    private void configurarRenderers() {
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);

        TaulaUI.aplicarRenderer(taula, renderPreu, 5);
        TaulaUI.aplicarRenderer(taula, estatComanda, 10);
        TaulaUI.aplicarRenderer(taula, centre, 6, 7, 8, 9);
        TaulaUI.aplicarRenderer(taula, prioritatComanda, 2);
    }

    private void configurarMenuContextual() {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemConversions = new JMenuItem("Veure conversions de divisa");
        itemConversions.addActionListener(e -> obrirDialogConversions());
        menu.add(itemConversions);

        menu.addSeparator();

        JMenu subMenuExportar = new JMenu("Exportar clients seleccionats a...");

        JMenuItem itemExcel = new JMenuItem("Excel/LibreOffice calc (.xlsx)");
        itemExcel.addActionListener(e -> exportarSeleccionats("excel"));
        subMenuExportar.add(itemExcel);

        JMenuItem itemPDF = new JMenuItem("PDF (.pdf)");
        itemPDF.addActionListener(e -> exportarSeleccionats("pdf"));
        subMenuExportar.add(itemPDF);

        JMenuItem itemCSV = new JMenuItem("CSV (.csv)");
        itemCSV.addActionListener(e -> exportarSeleccionats("csv"));
        subMenuExportar.add(itemCSV);

        JMenuItem itemJSON = new JMenuItem("JSON (.json)");
        itemJSON.addActionListener(e -> exportarSeleccionats("json"));
        subMenuExportar.add(itemJSON);

        menu.add(subMenuExportar);
        taula.setComponentPopupMenu(menu);
    }

    private void obrirDialogConversions() {
        Client client = getClientSeleccionat();

        if (client == null) {
            Dialogs.avis(this, "Primer has de seleccionar una comanda");
            return;
        }

        BigDecimal preu = client.obtenirPreuRellevant();

        if (preu == null || preu.signum() == 0) {
            Dialogs.avis(this, "Aquesta comanda no té cap preu per convertir");
            return;
        }

        if (client.getDivisa() == null) {
            Dialogs.avis(this, "Aquesta comanda no té cap divisa assignada");
            return;
        }

        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
        new DialogConversionsDivisa(parent, client, serveiPreu);
    }

    private void exportarSeleccionats(String format) {
        List<Client> clientsAExportar = getClientsSeleccionats();

        if (clientsAExportar.isEmpty()) {
            Dialogs.avis(this, "Has de seleccionar almenys un registre per a exportar");
            return;
        }

        JFileChooser selectorFitxer = new JFileChooser();
        selectorFitxer.setDialogTitle("Exportar clients seleccionats a " + format.toUpperCase());
        selectorFitxer.setSelectedFile(new File("clients_seleccionats.xlsx"));

        String nomBase = "clients_seleccionats";
        String extensio;
        FileNameExtensionFilter filtre;

        switch (format) {
            case "excel" -> {
                extensio = ".xlsx";
                filtre = new FileNameExtensionFilter("Full de càlcul Excel/LibreOffice Calc (*.xlsx)", "xlsx");
            }

            case "pdf" -> {
                extensio = ".pdf";
                filtre = new FileNameExtensionFilter("Fitxer PDF (*.pdf)", "pdf");
            }

            case "csv" -> {
                extensio = ".csv";
                filtre = new FileNameExtensionFilter("Fitxer CSV (*.csv)", "csv");
            }

            case "json" -> {
                extensio = ".json";
                filtre = new FileNameExtensionFilter("Fitxer JSON (*.json)", "json");
            }

            default -> throw new IllegalArgumentException("Format no reconegut: " + format);
        }

        selectorFitxer.setSelectedFile(new File(nomBase + extensio));
        selectorFitxer.setFileFilter(filtre);

        int resultat = selectorFitxer.showSaveDialog(this);

        if (resultat != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File fitxerDesti = selectorFitxer.getSelectedFile();

        if (!fitxerDesti.getName().toLowerCase().endsWith(extensio)) {
            fitxerDesti = new File(fitxerDesti.getAbsolutePath() + extensio);
        }

        try {
            switch (format) {
                case "excel" -> serveiExportacions.exportarClientsExcel(clientsAExportar, fitxerDesti);
                case "pdf" -> serveiExportacions.exportarClientsPDF(clientsAExportar, fitxerDesti);
                case "csv" -> serveiExportacions.exportarClientsCSV(clientsAExportar, fitxerDesti);
                case "json" -> serveiExportacions.exportarClientsJSON(clientsAExportar, fitxerDesti);
            }

            Dialogs.info(this, "Exportació completada amb èxit\nFitxer: " + fitxerDesti.getAbsolutePath());
        } catch (Exception ex) {
            Dialogs.error(this, "Error al intentar exportar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
