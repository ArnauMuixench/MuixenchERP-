package com.projecte.gui.login;

import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.configuracio.servei.excepcions.usu.CorreuInvalidException;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.components.compostos.FormulariUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraRecuperacio extends JFrame {
    private final ServeiUsuari serveiUsuari;
    private final Navegador navegador;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textCorreu;

    private JButton botoEnviar;
    private JButton botoTornar;

    public FinestraRecuperacio(ServeiUsuari serveiUsuari, Navegador navegador) {
        this.serveiUsuari = serveiUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textCorreu.requestFocusInWindow());

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("Recuperar contrassenya");
        subtitol = TemaUI.crearSubtitol("Introdueix les teves dades");

        textCorreu = new PlaceHolderTextField(
                20, "Introdueix el teu correu electrònic"
        );

        botoEnviar = Botons.botoPrimari("Enviar codi", "enviar.svg");
        botoTornar = Botons.botoSecundari("Tornar", "tornar.svg");
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Recuperar contrassenya");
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

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Correu electrònic", textCorreu);

        JPanel panellBotons = Panells.botonsFlow(botoEnviar, botoTornar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 1, fila, 2));

        JPanel contenidorFormulari = Panells.contenidorCentrat(panellPrincipal);

        add(capsalera, BorderLayout.NORTH);
        add(contenidorFormulari, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoEnviar.addActionListener(e -> enviarCodi());
        botoTornar.addActionListener(e -> tornarLogin());
    }

    private void enviarCodi() {
        try {
            String correu = textCorreu.getText().trim();
            validarCorreu(correu);
            serveiUsuari.solicitarRecuperacio(correu);

            Dialogs.info(this, "Si el teu correu existeix al sistema, " +
                    "rebràs un codi de recuperació");
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void validarCorreu(String correu) {
        if (correu.isBlank()) {
            throw new CorreuInvalidException("Has d'introduir el teu correu electrònic");
        }
    }

    private void tornarLogin() {
        navegador.obrirLogin();
        dispose();
    }
}
