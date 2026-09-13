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
        //Configuració del layout. 5 zones (Nord, Sud, Est, Oest i Centre) i 15 píxels de separació entre totes
        setLayout(new BorderLayout(15, 15));

        /*
        Marge intern de 20 píxels als 4 costats del contingut del diàleg, per evitar que es quedi enganxat als extrems de la finestra.
        Retornem un contàiner usant un getContentPane(), derivat de JComponent, i determinem els valors que hem comentat.
        */
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //Creació del títol cridant a la classe de la API interna TemaUI, per a crear una etiqueta amb les característiques d'un títol
        JLabel titol = TemaUI.crearTitol("Desglossament de preus");

        //Paràmetres de l'etiqueta de la informació del preu.
        String infoPreu = obtenirPreuOriginal(client);
        JLabel info = TemaUI.crearEtiqueta(infoPreu);
        info.setFont(FontsUI.SUBTITOL);

        //Càlculs del preu en les diferents divises.
        BigDecimal preuOriginal = client.obtenirPreuRellevant();
        Divisa divisa = client.getDivisa();
        String preuDestacat = String.format("%s %s",
                preuOriginal.toPlainString(),
                divisa != null ? divisa.getSimbol() : "");

        //Paràmetres de l'etiqueta que mostrarà el preu destacat.
        JLabel preu = TemaUI.crearEtiqueta(preuDestacat);
        preu.setFont(FontsUI.TEXT_GRAN);
        preu.setForeground(ColorsUI.PRIMARI);
        preu.setHorizontalAlignment(SwingConstants.CENTER);

        //Afegiment de les etiquetes i de la taula de conversions.
        add(Panells.capsalera(titol, info, preu), BorderLayout.NORTH);
        add(Panells.scroll(crearTaulaConversions(client)), BorderLayout.CENTER);

        //Creació i configuració del botó de tancar.
        JButton botoTancar = Botons.botoSecundari("Tancar", "tornar.svg");
        botoTancar.addActionListener(e -> dispose());
        add(Panells.botonsFlow(botoTancar), BorderLayout.SOUTH);
    }

    //Configuració general de la finestra.
    private void configurarFinestra() {
        setSize(MidesUI.DIALOG_PETIT);

        setLocationRelativeTo(getOwner());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarDialog(this);
    }

    //Aquest mètode dóna context a l'usuari, sobre el preu i com es tracta, depenent de la plataforma escollida i de com s'ha arribat a dit preu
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
        //Definició del model de la taula, i posem que no sigui editable
        String[] columnes = {"Divisa", "Símbol", "Preu convertit"};
        DefaultTableModel model = new DefaultTableModel(columnes, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        //Variables clau del client relacionades amb el preu i la divisa
        BigDecimal preuOriginal = client.obtenirPreuRellevant();
        Divisa divisaOriginal = client.getDivisa();

        //Càlcul de les conversions al vol utilitzant el serveiPreu.
        Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(preuOriginal, divisaOriginal);

        //Ompliment de la taula amb les dades ja calculades
        for (Map.Entry<Divisa, BigDecimal> entry : conversions.entrySet()) {
            Divisa divisa = entry.getKey();
            BigDecimal preuConvertit = entry.getValue();

            //Indiquem la divisa original.
            String estil = (divisa == divisaOriginal) ? " (original)" : "";

            model.addRow(new Object[]{
                    divisa.getNomMoneda() + estil,
                    divisa.getSimbol(),
                    preuConvertit.toPlainString() + " " + divisa.getSimbol()
            });
        }

        //Creació i configuració de la taula que veurem.
        JTable taula = Taules.crear(model);
        taula.setRowHeight(35);

        //Ajustament de les amplades
        taula.getColumnModel().getColumn(0).setPreferredWidth(180);
        taula.getColumnModel().getColumn(1).setPreferredWidth(80);
        taula.getColumnModel().getColumn(2).setPreferredWidth(160);

        //Inclusió dels renderers per a definir l'alineació de les columnes
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();
        centre.setHorizontalAlignment(SwingConstants.CENTER);
        taula.getColumnModel().getColumn(1).setCellRenderer(centre);

        DefaultTableCellRenderer dreta = new DefaultTableCellRenderer();
        dreta.setHorizontalAlignment(SwingConstants.RIGHT);
        taula.getColumnModel().getColumn(2).setCellRenderer(dreta);

        //Retornem la taula embolicada en un JScrollPane cirdant a la classe Panells, de la API interna de l'aplicació
        return Panells.scroll(taula);
    }
}
