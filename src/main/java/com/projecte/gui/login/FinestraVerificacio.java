package com.projecte.gui.login;

import com.projecte.configuracio.daos.servei.ServeiUsuari;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.Icones;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class FinestraVerificacio extends JFrame{
    private JLabel titol;
    private JLabel subtitol;

    private final ServeiUsuari serveiUsuari;
    private final String tokenGenerat;

    private JTextField textTokenGenerat;
    private PlaceHolderTextField textTokenIntroduit;
    private JButton botoCopiar;
    private JButton botoVerificar;
    private JButton botoIniciSessio;

    public FinestraVerificacio(String tokenGenerat) {
        this.tokenGenerat = tokenGenerat;

        serveiUsuari = new ServeiUsuari();

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textTokenIntroduit.requestFocusInWindow());

        Navegador.registrarVerificacio(this);

        setVisible(true);

        textTokenGenerat.selectAll();
        textTokenGenerat.setCaretPosition(0);
        copiarToken(false);
        JOptionPane.showMessageDialog(this, """
                El token ja s'ha copiat al porta-retalls automàticament.
                
                Només cal que l'enganxis al camp inferior""", "Informació", JOptionPane.INFORMATION_MESSAGE);
    }

    private void inicialitzarComponents() {
        titol = new JLabel("Verificació del compte");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 28));

        subtitol = new JLabel("Últim pas abans de començar");
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        subtitol.setForeground(Color.GRAY);

        textTokenGenerat = new JTextField(tokenGenerat);
        textTokenGenerat.setEditable(false);
        textTokenGenerat.setHorizontalAlignment(JTextField.CENTER);
        textTokenGenerat.setFont(new Font("SansSerif", Font.BOLD, 15));
        textTokenGenerat.setBackground(new Color(245, 245, 245));
        textTokenGenerat.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        textTokenIntroduit = new PlaceHolderTextField(30, "Enganxa aquí el token de verificació");

        botoCopiar = Botons.botoSecundari("Copiar", "copiar.png");
        botoVerificar = Botons.botoPrimari("Verificar", "verificar.png");
        botoIniciSessio = Botons.botoSecundari("Tornar al login", "tornar.png");
    }

    private void configurarFinestra() {
        setTitle("Verificació del compte");

        TemaUI.aplicarFrame(this);

        setSize(650, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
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

        gbc.gridy = fila;
        JLabel info = new JLabel("""
                <html>
                <center>
                Copia el codi generat i enganxa'l al camp inferior<br>
                per a activar definitivament el teu compte
                </center>
                </html>
                """);
        TemaUI.aplicarEtiqueta(info);
        info.setForeground(Color.GRAY);
        info.setHorizontalAlignment(SwingConstants.CENTER);
        panellPrincipal.add(info, gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(textTokenGenerat, gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(botoCopiar, gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(new JLabel("Enganxa aquí el token"), gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(textTokenIntroduit, gbc);

        fila ++;

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        panellBotons.add(botoVerificar);
        panellBotons.add(botoIniciSessio);

        gbc.gridy = fila;
        panellPrincipal.add(panellBotons, gbc);

        add(capsalera, BorderLayout.NORTH);
        add(panellPrincipal, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoCopiar.addActionListener(e -> copiarToken(true));
        botoVerificar.addActionListener(e -> verificar());
        botoIniciSessio.addActionListener(e -> tornarLogin());
        getRootPane().setDefaultButton(botoVerificar);
        textTokenIntroduit.addActionListener(e -> verificar());
    }

    private void copiarToken(boolean mostrarMissatge) {
        StringSelection selection = new StringSelection(tokenGenerat);

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        if (mostrarMissatge) {
            JOptionPane.showMessageDialog(this, "Token copiat al porta-retalls");
        }
    }

    private void verificar() {
        try {
            String token = textTokenIntroduit.getText().trim();

            if (token.isBlank()) {
                JOptionPane.showMessageDialog(this, "Has d'introduir el token per a verificar el teu compte", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            serveiUsuari.verificarToken(token);

            JOptionPane.showMessageDialog(this, "El teu compte s'ha verificat correctament.\nJa pots iniciar sessió", "Compte verificat", JOptionPane.INFORMATION_MESSAGE);

                Navegador.obrirLogin();
                dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tornarLogin() {
        Navegador.obrirLogin();
        dispose();
    }
}
