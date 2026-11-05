package com.projecte.gui.util;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.basics.EtiquetaUI;
import org.hibernate.id.BulkInsertionCapableIdentifierGenerator;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class DialogDetallFinancer extends JDialog {
    public DialogDetallFinancer(JFrame parent, Client client) {
        super(parent, "Detall financer:" + client.getNomClient(), true);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(MidesUI.FINESTRA_MOLT_PETITA);
        setLocationRelativeTo(parent);
        TemaUI.aplicarDialog(this);

        JPanel contingut = Panells.formulariAmbTitol("Desglossament de la comanda");
        contingut.setLayout(new GridLayout(5, 2, 15, 15));
        contingut.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        Divisa divisa = client.getDivisa() != null ? client.getDivisa() : Divisa.EURO;
        String codiDivisa = divisa.name();


        NumberFormat format = NumberFormat.getNumberInstance(new Locale("ca", "ES"));
        format.setMinimumFractionDigits(2);
        format.setMaximumFractionDigits(2);
        JLabel brut = crearValor(format.format(client.getBaseImposable()) + " " + codiDivisa);

        BigDecimal comissioVal = client.getComissioImport() != null ? client.getComissioImport() : BigDecimal.ZERO;
        String textComissio = format.format(comissioVal) + " " + codiDivisa;
        if (client.getContacte() != null) {
            BigDecimal pct = client.getContacte().getComissio().multiply(new BigDecimal("100"));
            textComissio += " (" + pct.toPlainString() + "%)";
        }
        JLabel comissio = crearValor(textComissio);

        JLabel benBrut = crearValor(format.format(client.getBeneficiBrut() != null ?
                client.getBeneficiBrut() : BigDecimal.ZERO) + " " + codiDivisa);

        BigDecimal ivaVal = client.getIvaImport() != null ? client.getIvaImport() : BigDecimal.ZERO;
        String textIva = format.format(ivaVal) + " " + codiDivisa;
        if (client.getPais() != null) {
            BigDecimal pct = client.getPais().getIva().multiply(new BigDecimal("100"));
            textIva += " (" + pct.toPlainString() + "%)";
        }
        JLabel iva = crearValor(textIva);

        JLabel benNet = crearValor(format.format(client.getBeneficiNet() != null ?
                client.getBeneficiNet() : BigDecimal.ZERO) + " " + codiDivisa);
        benNet.setFont(FontsUI.TITOL);
        benNet.setForeground(ColorsUI.EXIT);

        contingut.add(crearFila("Ingressos bruts:", brut));
        contingut.add(crearFila("Comissió plataforma:", comissio));
        contingut.add(crearFila("Benefici brut:", benBrut));
        contingut.add(crearFila("IVA imposat:", iva));
        contingut.add(crearFila("BENEFICI NET REAL:", benNet));

        JButton tancar = Botons.botoPerillos("Tancar", "tancarSessio.svg");
        tancar.addActionListener(e -> dispose());

        JPanel botons = Panells.botonsFlow(tancar);
        botons.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        add(contingut, BorderLayout.CENTER);
        add(botons, BorderLayout.SOUTH);
    }

    private JLabel crearValor(String text) {
        JLabel etiqueta = EtiquetaUI.crear(text);
        etiqueta.setHorizontalAlignment(SwingConstants.RIGHT);
        return etiqueta;
    }

    private JPanel crearFila(String titol, JLabel valor) {
        JPanel fila = Panells.horitzontal(
                EtiquetaUI.crear(titol),
                Box.createHorizontalGlue(),
                valor);
        return fila;
    }
}
