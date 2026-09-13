package com.projecte.gui.exportacio;

import com.projecte.classes.enums.cli.FormatExportacio;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiExportacions;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DialogExportacio extends JDialog {
    private final ServeiExportacions serveiExportacions;
    private final Navegador navegador;

    private JComboBox<FormatExportacio> comboFormat;
    private JButton botoExportar;
    private JButton botoTornar;

    public DialogExportacio(JFrame pare, ServeiExportacions serveiExportacions, Navegador navegador) {
        super(pare, "Exportar clients", true);

        this.serveiExportacions = serveiExportacions;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        setVisible(true);
    }

    private void inicialitzarComponents() {
        comboFormat = new JComboBox<>(FormatExportacio.values());

        botoExportar = Botons.botoPrimari("Exportar", "exportar.svg");
        botoTornar = Botons.botoPerillos("Tornar", "tornar.svg");
    }

    private void configurarFinestra() {
        setSize(MidesUI.FINESTRA_MOLT_PETITA);
        setLocationRelativeTo(getParent());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void configurarLayout() {
        JPanel panellPrincipal = Panells.principal();
        panellPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titol = TemaUI.crearTitol("Exportar clients");
        titol.setFont(FontsUI.TITOL);

        JLabel etiquetaFormat = TemaUI.crearEtiqueta("Format:");

        JPanel formulari = Panells.horitzontal();
        formulari.add(etiquetaFormat);
        formulari.add(comboFormat);

        JPanel panellBotons = Panells.botonsFlow(FlowLayout.RIGHT, botoExportar, botoTornar);

        panellPrincipal.add(titol, BorderLayout.NORTH);
        panellPrincipal.add(formulari, BorderLayout.CENTER);
        panellPrincipal.add(panellBotons, BorderLayout.SOUTH);

        add(panellPrincipal);
    }

    private void configurarEvents() {
        botoExportar.addActionListener(e -> exportar());
        botoTornar.addActionListener(e -> dispose());
    }

    private void exportar() {
        FormatExportacio format = (FormatExportacio) comboFormat.getSelectedItem();

        if (format == null) {
            return;
        }

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Selecciona on desar l'exportació");
        selector.setSelectedFile(new File("clients" + format.getExtensio()));

        int resultat = selector.showSaveDialog(this);

        if (resultat != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File fitxer = selector.getSelectedFile();

        fitxer = assegurarExtensio(fitxer, format.getExtensio());

        if (fitxer.exists()) {
            boolean confirmar = Dialogs.confirmar(this, "El fitxer ja existeix. El vols substituir?");

            if (!confirmar) {
                return;
            }
        }

        try {
            switch (format) {
                case JSON -> serveiExportacions.exportarTotsClientsJSON(fitxer);
                case CSV -> serveiExportacions.exportarTotsClientsCSV(fitxer);
                case EXCEL -> serveiExportacions.exportarTotsClientsExcel(fitxer);
                case PDF -> serveiExportacions.exportarTotsClientsPDF(fitxer);
            }

            Dialogs.info(this, "Exportació realitzada correctament");
            dispose();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private File assegurarExtensio(File fitxer, String extensio) {
        String nom = fitxer.getName();

        if (!nom.toLowerCase().endsWith(extensio)) {
            return new File(fitxer.getParentFile(), nom + extensio);
        }

        return fitxer;
    }
}
