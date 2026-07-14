package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.daos.servei.ServeiPermissos;
import com.projecte.configuracio.daos.servei.ServeiSessioUsuari;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;

public class FinestraConfiguracio extends JFrame{
    private final FinestraPrincipal principal;

    private JLabel campUsuari;
    private JLabel campRol;

    private JLabel titol;

    private JButton botoGestioUsuaris;
    private JButton botoTancarSessio;
    private JButton botoTornar;

    public FinestraConfiguracio(FinestraPrincipal principal) {
        this.principal = principal;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        Navegador.registrarConfiguracio(this);

        getRootPane().setDefaultButton(botoTornar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        Usuari usuari = ServeiSessioUsuari.obtenirUsuariActual();

        String nomUsuari = usuari != null
                ? usuari.getNomUsuari()
                : "Sense sessió";

        String rol = usuari != null
                ? usuari.getRol().toString()
                : "-";

        titol = new JLabel("Configuració de l'aplicació");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 22));

        campUsuari = new JLabel("Usuari: " + nomUsuari);
        campRol = new JLabel("Rol: " + rol);

        TemaUI.aplicarEtiqueta(titol);
        TemaUI.aplicarEtiqueta(campUsuari);
        TemaUI.aplicarEtiqueta(campRol);

        botoGestioUsuaris = Botons.botoSecundari("Gestió d'usuaris", "usuari.png");
        botoTancarSessio = Botons.botoPerillos("Tancar la sessió", "tancarSessio.png");
        botoTornar = Botons.botoSecundari("Tornar", "tornar.png");
    }

    private void configurarFinestra() {
        setTitle("Configuració");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        TemaUI.aplicarFrame(this);
    }

    private void configurarLayout() {
        JPanel panellPrincipal = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        panellPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panellPrincipal.add(titol, gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(campUsuari, gbc);

        fila++;

        gbc.gridy = fila;
        panellPrincipal.add(campRol, gbc);

        fila++;

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        if (ServeiPermissos.esAdmin()) {
            panellBotons.add(botoGestioUsuaris);
        }

        panellBotons.add(botoTornar);
        panellBotons.add(botoTancarSessio);

        gbc.gridy = fila;
        panellPrincipal.add(panellBotons, gbc);
        add(panellPrincipal, SwingConstants.CENTER);
    }

    private void configurarEvents() {
        botoTancarSessio.addActionListener(e -> tancarSessio());
        botoTornar.addActionListener(e -> tornarPrincipal());
        botoGestioUsuaris.addActionListener(e -> obrirGestioUsuaris());
    }

    private void tancarSessio() {
        int resposta = JOptionPane.showConfirmDialog(this, "N'estàs segur?", "Confirmació", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        ServeiSessioUsuari.tancarSessio();

        dispose();

        if (principal != null) {
            principal.dispose();
        }

        Navegador.tancarSessio();
    }

    private void obrirGestioUsuaris() {
        new GestioUsuarisDialog(this);
    }

    private void tornarPrincipal() {
        Navegador.tornarAPrincipal();
    }
}
