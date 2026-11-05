package com.projecte.gui.util;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.ServeiPreu;
import com.projecte.gui.tema.apis.*;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.Map;

public class DialogConversionsDivisa extends JDialog {
    private final ServeiPreu serveiPreu;

    public DialogConversionsDivisa(JFrame pare, Client client, ServeiPreu serveiPreu) {
        super(pare, "Conversions de divisa - " + client.getNomClient(), true);

        this.serveiPreu = serveiPreu;

        inicialitzarComponents(client);
        configurarFinestra();

        setVisible(true);
    }

    private void inicialitzarComponents(Client client) {
        setLayout(new BorderLayout(15, 15));

        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titol = TemaUI.crearTitol("Desglossament de preus");

        String infoPreu = obtenirPreuOriginal(client);
        JLabel info = TemaUI.crearEtiqueta(infoPreu);
        info.setFont(FontsUI.SUBTITOL);

        BigDecimal preuOriginal = client.obtenirPreuRellevant();
        Divisa divisa = client.getDivisa();
        String preuDestacat = String.format("%s %s",
                preuOriginal.toPlainString(),
                divisa != null ? divisa.getSimbol() : "");

        JLabel preu = TemaUI.crearEtiqueta(preuDestacat);
        preu.setFont(FontsUI.TEXT_GRAN);
        preu.setForeground(ColorsUI.PRIMARI);
        preu.setHorizontalAlignment(SwingConstants.CENTER);

        add(Panells.capsalera(titol, info, preu), BorderLayout.NORTH);
        add(Panells.scroll(crearTaulaConversions(client)), BorderLayout.CENTER);

        JButton botoTancar = Botons.botoSecundari("Tancar", "tornar.svg");
        botoTancar.addActionListener(e -> dispose());
        add(Panells.botonsFlow(botoTancar), BorderLayout.SOUTH);
    }

    private void configurarFinestra() {
        setSize(MidesUI.DIALOG_PETIT);

        setLocationRelativeTo(getOwner());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarDialog(this);
    }

    private String obtenirPreuOriginal(Client client) {
        if (client.getContacte() == PlataformaContacte.UPWORK) {
            int hores = client.getNumHoresTreballades();
            BigDecimal preuHora = serveiPreu.obtenirPreuPerHora(client.getDivisa());

            return String.format("Upwork · %d hores x %s/hora",
                    hores, preuHora.toPlainString() + " " + client.getDivisa().getSimbol());
        }

        return String.format("%s · Preu fix", client.getContacte().getNomPlataforma());
    }

    private JScrollPane crearTaulaConversions(Client client) {
        String[] columnes = {"Divisa", "Símbol", "Preu convertit"};
        DefaultTableModel model = new DefaultTableModel(columnes, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        BigDecimal preuOriginal = client.obtenirPreuRellevant();
        Divisa divisaOriginal = client.getDivisa();

        if (preuOriginal != null && preuOriginal.signum() > 0 && divisaOriginal != null) {
            for (Divisa divisaDesti : Divisa.values()) {
                BigDecimal preuConvertit = serveiPreu.convertir(preuOriginal, divisaOriginal, divisaDesti);

                String estil = (divisaDesti == divisaOriginal) ? "(original)" : "";

                model.addRow(new Object[] {
                        divisaDesti.getNomMoneda() + estil,
                        divisaDesti.getSimbol(),
                        preuConvertit.toPlainString() + " " + divisaDesti.getSimbol()
                });
            }
        } else {
            model.addRow(new Object[] {"-", "-", "0.00"});
        }

        JTable taula = Taules.crear(model);
        taula.setRowHeight(35);

        taula.getColumnModel().getColumn(0).setPreferredWidth(180);
        taula.getColumnModel().getColumn(1).setPreferredWidth(80);
        taula.getColumnModel().getColumn(2).setPreferredWidth(160);

        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);
        taula.getColumnModel().getColumn(1).setCellRenderer(centre);

        DefaultTableCellRenderer dreta = new DefaultTableCellRenderer();
        dreta.setHorizontalAlignment(SwingConstants.RIGHT);
        taula.getColumnModel().getColumn(2).setCellRenderer(dreta);

        return Panells.scroll(taula);
    }
}
