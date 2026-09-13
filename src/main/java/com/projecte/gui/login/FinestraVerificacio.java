package com.projecte.gui.login;

import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraVerificacio extends JFrame{
    private final ServeiUsuari serveiUsuari;
    private final Navegador navegador;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textTokenIntroduit;

    private JButton botoVerificar;
    private JButton botoTornar;

    public FinestraVerificacio(ServeiUsuari serveiUsuari, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textTokenIntroduit.requestFocusInWindow());

        navegador.registrarVerificacioToken(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("Verificació del compte");
        subtitol = TemaUI.crearSubtitol("Últim pas abans de començar");

        textTokenIntroduit = new PlaceHolderTextField(30, "Enganxa aquí el token de verificació");

        botoVerificar = Botons.botoPrimari("Verificar", "verificar.svg");
        botoTornar = Botons.botoSecundari("Tornar al login", "tornar.svg");
    }

    private void configurarFinestra() {
        setTitle("Verificació del compte");

        TemaUI.aplicarFrame(this);

        setSize(MidesUI.FINESTRA_MOLT_PETITA);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear();

        int fila = 0;

        JLabel info = new JLabel("""
                <html>
                <center>
                Hem enviat el token al teu correu electrònic<br>
                Introdueix-lo per a activar el teu compte
                </center>
                </html>
                """);
        TemaUI.aplicarEtiqueta(info);
        info.setForeground(ColorsUI.FONS);
        info.setHorizontalAlignment(SwingConstants.CENTER);
        panellPrincipal.add(info, GridBagConstraintsUtil.posicioCentrada(gbc, 0, fila++));

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Token:", textTokenIntroduit);

        JPanel panellBotons = Panells.botonsFlow(botoVerificar, botoTornar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicioCentrada(gbc, 0, fila));

        JPanel contenidorFormulari = Panells.contenidorCentrat(panellPrincipal);

        add(capsalera, BorderLayout.NORTH);
        add(contenidorFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoVerificar.addActionListener(e -> verificar());
        botoTornar.addActionListener(e -> tornarLogin());
        textTokenIntroduit.addActionListener(e -> verificar());
        getRootPane().setDefaultButton(botoVerificar);
    }

    private void verificar() {
        try {
            String token = obtenirToken();

            if (token.isBlank()) {
                Dialogs.avis(this, "Has d'introduir el token, per a verificar el teu compte");
                return;
            }

            serveiUsuari.verificarToken(token);

            Dialogs.info(this, "El teu compte s'ha verificat correctament!\nJa pots iniciar sessió");

            navegador.obrirLogin();
            dispose();
        } catch (Exception ex) {
            Dialogs.error(this, ex.getMessage());
        }
    }

    private String obtenirToken() {
        return textTokenIntroduit.getText().trim();
    }

    private void tornarLogin() {
        navegador.obrirLogin();
        dispose();
    }
}
