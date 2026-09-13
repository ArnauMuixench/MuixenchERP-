package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiPermissos;
import com.projecte.configuracio.servei.ServeiSessioUsuari;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FinestraConfiguracio extends JFrame{
    private final FinestraPrincipal principal;
    private final Navegador navegador;
    private final ServeiUsuari serveiUsuari;
    private final ServeiSessioUsuari serveiSessioUsuari;
    private final ServeiPermissos serveiPermissos;

    private JLabel campUsuari;
    private JLabel campRol;

    private JLabel titol;

    private PlaceHolderTextField textNomUsuari;
    private PlaceHolderTextField textCorreu;

    private JPasswordField textContrassenyaActual;
    private JPasswordField textNovaContrassenya;
    private JPasswordField textConfirmacio;

    private JButton botoGestioUsuaris;
    private JButton botoTancarSessio;
    private JButton botoTornar;
    private JButton botoDesarNom;
    private JButton botoDesarCorreu;
    private JButton botoCanviarContrassenya;

    public FinestraConfiguracio(FinestraPrincipal principal, ServeiUsuari serveiUsuari, ServeiSessioUsuari serveiSessioUsuari, ServeiPermissos serveiPermissos, Navegador navegador) {
        this.principal = principal;
        this.serveiUsuari = serveiUsuari;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.serveiPermissos = serveiPermissos;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        navegador.registrarConfiguracio(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        inicialitzarEtiquetes();
        inicialitzarCampsPerfil();
        inicialitzarBotons();
    }

    private void inicialitzarEtiquetes() {
        Usuari usuari = obtenirUsuariActual();

        String nomUsuari = usuari != null
                ? usuari.getNomUsuari()
                : "Sense sessió";

        String rol = usuari != null
                ? usuari.getRol().toString()
                : "-";

        titol = TemaUI.crearTitol("Configuració");

        campUsuari = TemaUI.crearEtiqueta("Usuari: " + nomUsuari);
        campRol = TemaUI.crearEtiqueta("Rol: " + rol);
    }

    private void inicialitzarCampsPerfil() {
        Usuari usuari = obtenirUsuariActual();


        String nomUsuari = usuari != null
                ? usuari.getNomUsuari()
                : "";

        String correu = usuari != null
                ? usuari.getCorreuElectronic()
                : "";

        textNomUsuari = new PlaceHolderTextField(20, "Introdueix el teu nom d'usuari");
        textNomUsuari.setText(nomUsuari);

        textCorreu = new PlaceHolderTextField(20, "Introdueix el teu correu electrònic");
        textCorreu.setText(correu);

        textContrassenyaActual = new JPasswordField(20);
        textNovaContrassenya = new JPasswordField(20);
        textConfirmacio = new JPasswordField(20);
    }

    private void inicialitzarBotons() {
        botoGestioUsuaris = Botons.botoSecundari("Gestió d'usuaris", "usuari.svg");
        botoTancarSessio = Botons.botoPerillos("Tancar la sessió", "tancarSessio.svg");
        botoTornar = Botons.botoSecundari("Tornar", "tornar.svg");
        botoDesarNom = Botons.botoSecundari("Desar nom", "desar.svg");
        botoDesarCorreu = Botons.botoSecundari("Canviar correu", "mail.svg");
        botoCanviarContrassenya = Botons.botoSecundari("Canviar contrassenya", "contrassenya.svg");
    }

    private void configurarFinestra() {
        setTitle("Configuració");
        setSize(MidesUI.FINESTRA_PETITA);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                tornarPrincipal();
            }
        });

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());
        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear();

        int fila = 0;

        panellPrincipal.add(campUsuari, GridBagConstraintsUtil.posicioEsquerra(gbc, 0, fila++));
        panellPrincipal.add(campRol, GridBagConstraintsUtil.posicioEsquerra(gbc, 0, fila++));

        FormulariUI.afegirFila(panellPrincipal, gbc, fila, "Nom d'usuari:", textNomUsuari);
        panellPrincipal.add(botoDesarNom, GridBagConstraintsUtil.posicioCentrada(gbc, 2, fila++));

        FormulariUI.afegirFila(panellPrincipal, gbc, fila, "Correu electrònic:", textCorreu);
        panellPrincipal.add(botoDesarCorreu, GridBagConstraintsUtil.posicioCentrada(gbc, 2, fila++));

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Contrassenya actual:", textContrassenyaActual);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Nova contrassenya:", textNovaContrassenya);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Confirmar:", textConfirmacio);

        JPanel panellBotons = crearPanellBotons();
        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicioCentrada(gbc, 0, fila));

        JPanel contenidor = Panells.contenidorCentrat(panellPrincipal);

        add(contenidor, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoTancarSessio.addActionListener(e -> tancarSessio());
        botoTornar.addActionListener(e -> tornarPrincipal());
        botoGestioUsuaris.addActionListener(e -> obrirGestioUsuaris());
        botoDesarNom.addActionListener(e -> desarNomUsuari());
        botoDesarCorreu.addActionListener(e -> canviarCorreu());
        botoCanviarContrassenya.addActionListener(e -> canviarContrassenya());
    }

    private JPanel crearPanellBotons() {
        JPanel panell = new JPanel(new FlowLayout(FlowLayout.CENTER));

        if (serveiPermissos.potGestionarUsuaris()) {
            panell.add(botoGestioUsuaris);
        }

        panell.add(botoTornar);
        panell.add(botoTancarSessio);

        return panell;
    }

    private Usuari obtenirUsuariActual() {
        return serveiSessioUsuari.obtenirUsuariActual();
    }

    private void desarNomUsuari() {
        try {
            Usuari usuari = comprovarConnectivitatUsuari();

            if (usuari == null) {
                return;
            }

            String nouNom = textNomUsuari.getText().trim();

            serveiUsuari.canviarNomUsuari(usuari, nouNom);

            Dialogs.info(this, "El nom d'usuari s'ha canviat correctament");

            textNomUsuari.setText(nouNom);
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void canviarCorreu() {
        try {
            Usuari usuari = comprovarConnectivitatUsuari();

            if (usuari == null) {
                return;
            }

            String nouCorreu = textCorreu.getText().trim();

            serveiUsuari.solicitarCanviCorreu(usuari, nouCorreu);

            Dialogs.info(this, "Hem enviat un token de verificació al nou correu electrònic");

            navegador.obrirVerificacioCorreu(nouCorreu);
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void canviarContrassenya() {
        try {
            Usuari usuari = comprovarConnectivitatUsuari();

            if (usuari == null) {
                return;
            }

            String actual = new String(textContrassenyaActual.getPassword());
            String nova = new String(textNovaContrassenya.getPassword());
            String confirmacio = new String(textConfirmacio.getPassword());

            serveiUsuari.canviarContrassenya(usuari, actual, nova, confirmacio);

            Dialogs.info(this, "La contrassenya s'ha canviat correctament");

            textContrassenyaActual.setText("");
            textNovaContrassenya.setText("");
            textConfirmacio.setText("");
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void tancarSessio() {
        int resposta = JOptionPane.showConfirmDialog(this, "N'estàs segur?", "Confirmació", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        serveiSessioUsuari.tancarSessio();
        tancarFinestres();
        navegador.tancarSessio();
    }

    private void tancarFinestres() {
        dispose();

        if (principal != null) {
            principal.dispose();
        }
    }

    private Usuari comprovarConnectivitatUsuari() {
        Usuari usuari = obtenirUsuariActual();

        if (usuari == null) {
            Dialogs.error(this, "No hi ha cap usuari amb la sessió iniciada");
            return null;
        }

        return usuari;
    }

    private void afegirBoto(
            JPanel panell,
            JButton boto,
            int columna,
            int fila
    ) {
        GridBagConstraints gbc = GridBagConstraintsUtil.posicio(
                GridBagConstraintsUtil.crear(5, 5, 5, 5),
                columna,
                fila
        );

        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        panell.add(boto, gbc);
    }

    private void obrirGestioUsuaris() {
        new GestioUsuarisDialog(this, serveiUsuari);
    }

    private void tornarPrincipal() {
        navegador.tornarAPrincipal();
    }
}
