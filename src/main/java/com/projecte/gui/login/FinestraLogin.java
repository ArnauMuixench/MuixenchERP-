package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.configuracio.servei.ServeiSessioUsuari;
import com.projecte.configuracio.servei.excepcions.usu.ContrassenyaInvalidaException;
import com.projecte.configuracio.servei.excepcions.usu.CorreuInvalidException;
import com.projecte.gui.tema.*;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.tema.apis.GridBagConstraintsUtil;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;


public class FinestraLogin extends JFrame {
    private final ServeiUsuari serveiUsuari;
    private final Navegador navegador;
    private final ServeiSessioUsuari serveiSessioUsuari;

    private static final int AMPLADA = 2;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textCorreu;
    private JPasswordField textContrassenya;

    private JButton botoLogin;
    private JButton botoRegistrar;

    public FinestraLogin(ServeiUsuari serveiUsuari, ServeiSessioUsuari serveiSessioUsuari, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.navegador = navegador;

        TemaUI.aplicarFrame(this);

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

        botoLogin = Botons.botoPrimari("Iniciar sessió", "iniciarSessio.png");
        botoRegistrar = Botons.botoSecundari("Registrar-se", "registrarse.png");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Inici de sessió");
        setSize(520, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

        panellPrincipal.add(TemaUI.crearEtiqueta("Correu electrònic"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textCorreu, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        panellPrincipal.add(TemaUI.crearEtiqueta("Contrassenya"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textContrassenya, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        JPanel panellBotons = Panells.botonsFlow(botoLogin, botoRegistrar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 1, fila, 2));

        add(capsalera, BorderLayout.NORTH);
        add(panellPrincipal, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoLogin.addActionListener(e -> iniciarSessio());

        botoRegistrar.addActionListener(e -> navegador.obrirRegistre());

        getRootPane().setDefaultButton(botoLogin);
    }

    private void iniciarSessio() {
        try {
            String correu = textCorreu.getText().trim();

            String contrassenya = new String(textContrassenya.getPassword());

            if (correu.isBlank()) {
                throw new CorreuInvalidException("Has d'introduir el teu correu electrònic");
            }

            if (contrassenya.isBlank()) {
                throw new ContrassenyaInvalidaException("Has d'introduir la teva contrassenya");
            }

            Usuari usuari = serveiUsuari.iniciSessio(correu, contrassenya);

            serveiSessioUsuari.iniciarSessio(usuari);

            navegador.obrirPrincipal();
            dispose();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }
}
