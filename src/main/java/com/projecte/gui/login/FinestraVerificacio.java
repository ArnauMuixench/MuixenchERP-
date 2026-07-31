package com.projecte.gui.login;

import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.GridBagConstraintsUtil;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class FinestraVerificacio extends JFrame{
    private JLabel titol;
    private JLabel subtitol;

    private final ServeiUsuari serveiUsuari;
    private final String tokenGenerat;
    private final Navegador navegador;

    private JTextField textTokenGenerat;
    private PlaceHolderTextField textTokenIntroduit;
    private JButton botoCopiar;
    private JButton botoVerificar;
    private JButton botoIniciSessio;

    public FinestraVerificacio(String tokenGenerat, ServeiUsuari serveiUsuari, Navegador navegador) {
        this.tokenGenerat = tokenGenerat;

        this.serveiUsuari = serveiUsuari;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        SwingUtilities.invokeLater(() -> textTokenIntroduit.requestFocusInWindow());

        navegador.registrarVerificacio(this);

        setVisible(true);

        textTokenGenerat.selectAll();
        textTokenGenerat.setCaretPosition(0);
        copiarToken(false);
        JOptionPane.showMessageDialog(this, """
                El token ja s'ha copiat al porta-retalls automàticament.
                
                Només cal que l'enganxis al camp inferior""", "Informació", JOptionPane.INFORMATION_MESSAGE);
    }

    private void inicialitzarComponents() {
        titol = TemaUI.crearTitol("Verificació del compte");
        subtitol = TemaUI.crearSubtitol("Últim pas abans de començar");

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
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear(new Insets(10, 10, 10, 10));

        int fila = 0;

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
        panellPrincipal.add(info, GridBagConstraintsUtil.posicio(gbc, fila++));

        panellPrincipal.add(textTokenGenerat, GridBagConstraintsUtil.posicio(gbc, fila++));

        panellPrincipal.add(botoCopiar, GridBagConstraintsUtil.posicio(gbc, fila++));

        panellPrincipal.add(TemaUI.crearEtiqueta("Enganxa aquí el token"), GridBagConstraintsUtil.posicio(gbc, fila++));

        panellPrincipal.add(textTokenIntroduit, GridBagConstraintsUtil.posicio(gbc, fila++));

        JPanel panellBotons = Panells.botonsFlow(botoVerificar, botoIniciSessio);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, fila));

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

                navegador.obrirLogin();
                dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tornarLogin() {
        navegador.obrirLogin();
        dispose();
    }
}
