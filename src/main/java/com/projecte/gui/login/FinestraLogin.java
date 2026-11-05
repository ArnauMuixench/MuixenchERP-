package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.configuracio.servei.ServeiSessioUsuari;
import com.projecte.configuracio.servei.excepcions.usu.ContrassenyaInvalidaException;
import com.projecte.configuracio.servei.excepcions.usu.CorreuInvalidException;
import com.projecte.gui.tema.*;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;


public class FinestraLogin extends JFrame {
    private final ServeiUsuari serveiUsuari;
    private final Navegador navegador;
    private final ServeiSessioUsuari serveiSessioUsuari;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textCorreu;
    private JPasswordField textContrassenya;

    private JButton botoLogin;
    private JButton botoRegistrar;
    private JButton botoRecuperarContrassenya;

    public FinestraLogin(ServeiUsuari serveiUsuari, ServeiSessioUsuari serveiSessioUsuari, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textCorreu.requestFocusInWindow());

        navegador.registrarLogin(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("MUIXENCH-ERP");
        subtitol = TemaUI.crearSubtitol("Inicia sessió per continuar");

        textCorreu = new PlaceHolderTextField(20, "Introdueix el teu correu electrònic");
        textContrassenya = new PlaceHolderPasswordField(20, "Introdueix la teva contrassenya");

        botoLogin = Botons.botoPrimari("Iniciar sessió", "iniciarSessio.svg");
        botoRegistrar = Botons.botoSecundari("Registrar-se", "registrarse.svg");
        botoRecuperarContrassenya = Botons.botoSecundari("He oblidat la contrassenya", "recuperarContrassenya.png");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Inici de sessió");
        setSize(MidesUI.FINESTRA_MOLT_PETITA);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Correu electrònic:", textCorreu);
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Contrassenya:", textContrassenya);

        JPanel panellBotons = Panells.botonsFlow(botoLogin, botoRegistrar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 1, fila, 2));
        panellPrincipal.add(botoRecuperarContrassenya, GridBagConstraintsUtil.posicio(gbc, 1, fila, 2));

        JPanel contenidorFormulari = Panells.contenidorCentrat(panellPrincipal);
        contenidorFormulari.add(capsalera);
        contenidorFormulari.add(Box.createVerticalStrut(15));
        contenidorFormulari.add(panellPrincipal);

        add(capsalera, BorderLayout.NORTH);
        add(contenidorFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoLogin.addActionListener(e -> iniciarSessio());

        botoRegistrar.addActionListener(e -> navegador.obrirRegistre());

        botoRecuperarContrassenya.addActionListener(e -> navegador.obrirRecuperacio());

        getRootPane().setDefaultButton(botoLogin);
    }

    private void iniciarSessio() {
        try {
            String correu = textCorreu.getText().trim();
            String contrassenya = new String(textContrassenya.getPassword());

            validarDades(correu, contrassenya);

            Usuari usuari = serveiUsuari.iniciSessio(correu, contrassenya);

            serveiSessioUsuari.iniciarSessio(usuari);

            navegador.obrirPrincipal();
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            Dialogs.error(this, ex);
        }
    }

    private void validarDades(String correu, String contrassenya) {
        if (correu.isBlank()) {
            throw new CorreuInvalidException("Has d'introduir el teu correu electrònic");
        }

        if (contrassenya.isBlank()) {
            throw new ContrassenyaInvalidaException("Has d'introduir la teva contrassenya");
        }
    }
}
