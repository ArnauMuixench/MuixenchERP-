package com.projecte.gui.login;

import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.configuracio.servei.excepcions.usu.TokenInvalidException;
import com.projecte.gui.tema.*;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraVerificacioCorreu extends JFrame {
    private  final ServeiUsuari serveiUsuari;
    private final Navegador navegador;

    private final String nouCorreu;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textToken;

    private JButton botoVerificar;
    private JButton botoTornar;

    public FinestraVerificacioCorreu(ServeiUsuari serveiUsuari,  String nouCorreu, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.navegador = navegador;
        this.nouCorreu = nouCorreu;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textToken.requestFocusInWindow());

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("VERIFICACIÓ DEL CORREU");
        subtitol = TemaUI.crearSubtitol("Introdueix el codi que hem enviat a " + nouCorreu);

        textToken = new PlaceHolderTextField(15, "Introdueix el token de verificació");

        botoVerificar = Botons.botoPrimari("Verificar correu", "verificar.svg");
        botoTornar = Botons.botoSecundari("Cancel·lar", "tornar.svg");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Verificar correu");
        setSize(MidesUI.FINESTRA_MOLT_PETITA);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Token:", textToken);

        JPanel panellBotons = Panells.botonsFlow(botoVerificar, botoTornar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 1, fila, 2));

        JPanel contenidorFormulari = Panells.contenidorCentrat(panellPrincipal);

        contenidorFormulari.add(capsalera);

        contenidorFormulari.add(Box.createVerticalStrut(15));

        contenidorFormulari.add(panellPrincipal);

        add(contenidorFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoVerificar.addActionListener(e -> verificar());
        botoTornar.addActionListener(e -> dispose());

        getRootPane().setDefaultButton(botoVerificar);
    }

    private void verificar() {
        try {
            String token = textToken.getText().trim();

            if (token.isBlank()) {
                throw new TokenInvalidException("Has d'introduir el token de verificació");
            }

            serveiUsuari.verificarCanviCorreu(token);

            Dialogs.info(this, "El teu correu electrònic s'ha canviat correctament");

            dispose();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }
}
