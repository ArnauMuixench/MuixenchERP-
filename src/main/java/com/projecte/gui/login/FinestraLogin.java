package com.projecte.gui.login;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.daos.servei.ServeiUsuari;
import com.projecte.configuracio.daos.servei.ServeiSessioUsuari;
import com.projecte.configuracio.daos.servei.excepcions.usu.ContrassenyaInvalidaException;
import com.projecte.configuracio.daos.servei.excepcions.usu.CorreuInvalidException;
import com.projecte.configuracio.daos.servei.excepcions.usu.ValidacioException;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.PlaceHolderPasswordField;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraLogin extends JFrame {
    private final ServeiUsuari serveiUsuari;

    private JLabel titol;
    private JLabel subtitol;

    private PlaceHolderTextField textCorreu;
    private JPasswordField textContrassenya;

    private JButton botoLogin;
    private JButton botoRegistrar;

    public FinestraLogin() {
        serveiUsuari = new ServeiUsuari();

        TemaUI.aplicarFrame(this);

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textCorreu.requestFocusInWindow());

        Navegador.registrarLogin(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = new JLabel("MUIXENCH ERP");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 28));

        subtitol = new JLabel("Inicia sessió per continuar");
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        TemaUI.aplicarEtiqueta(subtitol);
        subtitol.setForeground(Color.GRAY);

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

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Correu electrònic:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textCorreu, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Contrassenya:"), gbc);

        gbc.gridx = 1;
        panellPrincipal.add(textContrassenya, gbc);

        fila++;

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        panellBotons.add(botoLogin);
        panellBotons.add(botoRegistrar);

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;

        panellPrincipal.add(panellBotons, gbc);

        add(capsalera, BorderLayout.NORTH);
        add(panellPrincipal, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoLogin.addActionListener(e -> iniciarSessio());

        botoRegistrar.addActionListener(e -> Navegador.obrirRegistre());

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

            ServeiSessioUsuari.iniciarSessio(usuari);

            Navegador.obrirPrincipal();
            dispose();
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void mostrarError(Exception ex) {
        String missatge = ex.getMessage();

        if (missatge == null || missatge.isBlank()) {
            missatge = ex.toString();
        }

        JOptionPane.showMessageDialog(this, missatge, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
