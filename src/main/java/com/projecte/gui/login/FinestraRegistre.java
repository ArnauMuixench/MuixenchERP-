package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.daos.servei.ServeiUsuari;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.PlaceHolderPasswordField;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraRegistre extends JFrame {

    private final ServeiUsuari serveiUsuari;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textNomUsuari;
    private PlaceHolderTextField textCorreuElectronic;
    private JPasswordField textContrassenya;
    private JPasswordField textConfirmacio;

    private JButton botoRegistrar;
    private JButton botoTornar;

    public FinestraRegistre() {
        serveiUsuari = new ServeiUsuari();

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        Navegador.registrarRegistre(this);

        TemaUI.aplicarFrame(this);

        getRootPane().setDefaultButton(botoRegistrar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = new JLabel("MUIXENCH ERP");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 28));

        subtitol = new JLabel("Crea el teu compte per començar");
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        subtitol.setForeground(Color.GRAY);

        textNomUsuari = new PlaceHolderTextField(20, "Escriu el teu nom d'usuari");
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
        JPanel capsalera = new JPanel();
        capsalera.setLayout(new BoxLayout(capsalera, BoxLayout.Y_AXIS));
        capsalera.setBorder(BorderFactory.createEmptyBorder(25, 20, 15, 20));

        titol.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitol.setAlignmentX(Component.CENTER_ALIGNMENT);

        capsalera.add(titol);
        capsalera.add(Box.createVerticalStrut(5));
        capsalera.add(subtitol);

        JPanel panellPrincipal = new JPanel(new GridBagLayout());
        panellPrincipal.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets= new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Nom d'usuari:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textNomUsuari, gbc);

        fila ++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Correu electrònic:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textCorreuElectronic, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Contrassenya:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textContrassenya, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Confirmar contrassenya:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textConfirmacio, gbc);

        fila++;

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        panellBotons.add(botoRegistrar);
        panellBotons.add(botoTornar);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;

        panellPrincipal.add(panellBotons, gbc);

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

            Navegador.obrirFinestraVerificacio(token);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tornarLogin() {
        dispose();
    }
}
