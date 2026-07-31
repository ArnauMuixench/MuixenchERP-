package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.servei.ServeiPermissos;
import com.projecte.configuracio.servei.ServeiSessioUsuari;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.principal.FinestraPrincipal;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.util.Navegador;
import com.projecte.gui.tema.apis.GridBagConstraintsUtil;

import javax.swing.*;
import java.awt.*;

public class FinestraConfiguracio extends JFrame{
    private final FinestraPrincipal principal;
    private final Navegador navegador;
    private final ServeiUsuari serveiUsuari;
    private final ServeiSessioUsuari serveiSessioUsuari;
    private final ServeiPermissos serveiPermissos;

    private static final int AMPLADA = 2;

    private JLabel campUsuari;
    private JLabel campRol;

    private JLabel titol;

    private JButton botoGestioUsuaris;
    private JButton botoTancarSessio;
    private JButton botoTornar;

    public FinestraConfiguracio(FinestraPrincipal principal, ServeiUsuari serveiUsuari, ServeiSessioUsuari serveiSessioUsuari, ServeiPermissos serveiPermissos, Navegador navegador) {
        this.principal = principal;
        this.serveiUsuari = serveiUsuari;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.serveiPermissos = serveiPermissos;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();
        configurarEvents();

        navegador.registrarConfiguracio(this);

        getRootPane().setDefaultButton(botoTornar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        inicialitzarEtiquetes();
        inicialitzarBotons();
    }

    private void inicialitzarEtiquetes() {
        Usuari usuari = obtenirUsuariActual();

        String nomUsuari = usuari != null
                ? usuari.getNomUsuari()
                : "Sense sessió";

        String rol = usuari != null
                ? usuari.getRol().toString()
                : "-";

        titol = TemaUI.crearTitol("Configuració");

        campUsuari = TemaUI.crearEtiqueta("Usuari" + nomUsuari);
        campRol = TemaUI.crearEtiqueta("Rol: " + rol);
    }

    private void inicialitzarBotons() {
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
        setLayout(new BorderLayout());
        JPanel panellPrincipal = Panells.formulari();

        GridBagConstraints gbc = GridBagConstraintsUtil.crear();

        int fila = 0;

        panellPrincipal.add(campUsuari, GridBagConstraintsUtil.posicio(gbc, fila++));
        panellPrincipal.add(campRol, GridBagConstraintsUtil.posicio(gbc, fila++));

        JPanel panellBotons = Panells.botonsFlow(botoGestioUsuaris, botoTornar, botoTancarSessio);

        panellPrincipal.add(panellBotons, GridBagConstraintsUtil.posicio(gbc, fila));

        add(panellPrincipal, BorderLayout.CENTER);
    }

    private void configurarEvents() {
        botoTancarSessio.addActionListener(e -> tancarSessio());
        botoTornar.addActionListener(e -> tornarPrincipal());
        botoGestioUsuaris.addActionListener(e -> obrirGestioUsuaris());
    }

    private JPanel crearPanellBotons() {
        JPanel panell = new JPanel(new FlowLayout(FlowLayout.CENTER));

        if (serveiPermissos.esAdmin()) {
            panell.add(botoGestioUsuaris);
        }

        panell.add(botoTornar);
        panell.add(botoTancarSessio);

        return panell;
    }

    private Usuari obtenirUsuariActual() {
        return serveiSessioUsuari.obtenirUsuariActual();
    }

    private void tancarSessio() {
        int resposta = JOptionPane.showConfirmDialog(this, "N'estàs segur?", "Confirmació", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        serveiSessioUsuari.tancarSessio();
        tancarFinestres();
        navegador.tancarSessio();
    }

    private void tancarFinestres() {
        dispose();

        if (principal != null) {
            principal.dispose();
        }
    }

    private void obrirGestioUsuaris() {
        new GestioUsuarisDialog(this, serveiUsuari);
    }

    private void tornarPrincipal() {
        navegador.tornarAPrincipal();
    }
}
