package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.PlaceHolderPasswordField;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.tema.apis.GridBagConstraintsUtil;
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

        TemaUI.aplicarFrame(this);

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

        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

        panellPrincipal.add(TemaUI.crearEtiqueta("Nom d'usuari:"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textNomUsuari, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        panellPrincipal.add(TemaUI.crearEtiqueta("Correu electrònic:"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textCorreuElectronic, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        panellPrincipal.add(TemaUI.crearEtiqueta("Contrassenya:"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textContrassenya, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        panellPrincipal.add(TemaUI.crearEtiqueta("Confirmar contrassenya:"), GridBagConstraintsUtil.posicio(gbc, 0, fila));
        panellPrincipal.add(textConfirmacio, GridBagConstraintsUtil.posicio(gbc, 1, fila++));

        JPanel panellBotons = Panells.botonsFlow(botoRegistrar, botoTornar);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, 0, fila, 2));

        add(capsalera, BorderLayout.NORTH);
        add(panellPrincipal, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoRegistrar.addActionListener(e -> registrar());
        botoTornar.addActionListener(e -> tornarLogin());
    }

    private void registrar() {
        try {
            Usuari usuari = new Usuari();

            usuari.setNomUsuari(textNomUsuari.getText().trim());
            usuari.setCorreuElectronic(textCorreuElectronic.getText().trim());
            usuari.setContrassenya(new String(textContrassenya.getPassword()));

            String confirmacio = new String(textConfirmacio.getPassword());

            String token = serveiUsuari.registrar(usuari, confirmacio);

            JOptionPane.showMessageDialog(this, "El compte s'ha creat correctament\nAra, verifica el teu compte amb el token generat");

            dispose();

            navegador.obrirFinestraVerificacio(token);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tornarLogin() {
        dispose();
    }
}
