package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.PlaceHolderPasswordField;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.components.compostos.DialegsUI;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraRegistre extends JFrame {

    private final ServeiUsuari serveiUsuari;
    private final Navegador navegador;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textNomUsuari;
    private PlaceHolderTextField textCorreuElectronic;
    private JPasswordField textContrassenya;
    private JPasswordField textConfirmacio;

    private JButton botoRegistrar;
    private JButton botoTornar;

    public FinestraRegistre(ServeiUsuari serveiUsuari, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        navegador.registrarRegistre(this);

        getRootPane().setDefaultButton(botoRegistrar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("MUIXENCH-ERP");
        subtitol = TemaUI.crearSubtitol("Crea el teu compte per començar");

        textNomUsuari = new PlaceHolderTextField(20, "Escriu aquí");
        textCorreuElectronic = new PlaceHolderTextField(20, "Introdueix el teu correu electrònic");
        textContrassenya = new PlaceHolderPasswordField(20, "Introdueix la teva contrassenya");
        textConfirmacio = new PlaceHolderPasswordField(20, "Confirma la teva contrassenya");

        botoRegistrar = Botons.botoSecundari("Registrar-se", "registrarse.png");
        botoTornar = Botons.botoSecundari("Tornar", "tornar.png");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Registrar-se");

        setSize(MidesUI.FINESTRA_MOLT_PETITA);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.crearFormulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Nom d'usuari:", textNomUsuari);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Correu electrònic:", textCorreuElectronic);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Contrassenya:", textContrassenya);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Confirmar contrassenya:", textConfirmacio);

        JPanel panellBotons = Panells.botonsFlow(botoRegistrar, botoTornar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 0, fila, 2));

        JPanel contenidorFormulari = Panells.crearContenidorCentrat(panellPrincipal);

        add(capsalera, BorderLayout.NORTH);
        add(contenidorFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoRegistrar.addActionListener(e -> registrar());
        botoTornar.addActionListener(e -> tornarLogin());
    }

    private void registrar() {
        try {
            String token = serveiUsuari.registrar(crearUsuari(), obtenirConfirmacio());
            mostrarMissatgeExit(token);
        } catch (Exception ex) {
            DialegsUI.error(this, ex.getMessage());
        }
    }

    private Usuari crearUsuari() {
        Usuari usuari = new Usuari();

        usuari.setNomUsuari(textNomUsuari.getText().trim());
        usuari.setCorreuElectronic(textCorreuElectronic.getText().trim());
        usuari.setContrassenya(new String(textContrassenya.getPassword()));

        return usuari;
    }

    private String obtenirConfirmacio() {
        return new String(textConfirmacio.getPassword());
    }

    private void mostrarMissatgeExit(String token) {
        DialegsUI.info(this, "El compte s'ha creat correctament");

        dispose();

        navegador.obrirFinestraVerificacio(token);
    }

    private void tornarLogin() {
        dispose();
    }
}
