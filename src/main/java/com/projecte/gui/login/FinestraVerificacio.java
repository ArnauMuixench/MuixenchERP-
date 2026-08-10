package com.projecte.gui.login;

import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.components.compostos.DialegsUI;
import com.projecte.gui.tema.components.compostos.FormulariUI;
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
        DialegsUI.info(this, """
                El token ja s'ha copiat al porta-retalls automàticament.
                
                Només cal que l'enganxis al camp inferior""");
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

        setSize(MidesUI.FINESTRA_MOLT_PETITA);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void configurarLayout() {
        JPanel capsalera = Panells.capsalera(titol, subtitol);

        JPanel panellPrincipal = Panells.crearFormulari();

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

        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Token:", textTokenGenerat);
        panellPrincipal.add(botoCopiar, GridBagConstraintsUtil.posicio(gbc, 1, fila++));
        FormulariUI.afegirFila(panellPrincipal, gbc, fila++, "Enganxa aquí el token:", textTokenIntroduit);

        JPanel panellBotons = Panells.botonsFlow(botoVerificar, botoIniciSessio);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, fila));

        JPanel contenidorFormulari = Panells.crearContenidorCentrat(panellPrincipal);

        add(capsalera, BorderLayout.NORTH);
        add(contenidorFormulari, BorderLayout.CENTER);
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
            DialegsUI.info(this, "Token copiat al porta-retalls");
        }
    }

    private void verificar() {
        try {
            String token = obtenirToken();

            if (token.isBlank()) {
                DialegsUI.avis(this, "Has d'introduir el token, per a verificar el teu compte");
                return;
            }

            serveiUsuari.verificarToken(token);

            DialegsUI.info(this, "El teu compte s'ha verificat correctament!\nJa pots iniciar sessió");

            navegador.obrirLogin();
            dispose();

        } catch (Exception ex) {
            DialegsUI.error(this, ex.getMessage());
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
