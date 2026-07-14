package com.projecte.gui.estadistiques;

import com.projecte.gui.estadistiques.PanellEstadistiques;
import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FinestraEstadistiques extends JFrame {
    private PanellEstadistiques estadistiques;

    public FinestraEstadistiques() {
        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();

        Navegador.registrarEstadistiques(this);

        TemaUI.aplicarFrame(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        estadistiques = new PanellEstadistiques();
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Estadístiques");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                refrescar();
            }

            @Override
            public void windowActivated(WindowEvent e) {
                refrescar();
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent ev) {
                Navegador.registrarEstadistiques(null);
            }
        });

        setVisible(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JLabel titol = new JLabel("Panell d'estadístiques");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 24));
        titol.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel subtitol = new JLabel("Resum de l'activitat del negoci");
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        subtitol.setForeground(Color.GRAY);

        JPanel panellNord = new JPanel(new BorderLayout());
        TemaUI.aplicarPanell(panellNord);
        panellNord.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        panellNord.add(titol, BorderLayout.NORTH);
        panellNord.add(subtitol, BorderLayout.SOUTH);
        add(panellNord, BorderLayout.NORTH);

        add(estadistiques, BorderLayout.CENTER);
    }

    public void refrescar() {
        estadistiques.refrescar();
    }
}
