package com.projecte.gui.estadistiques;

import com.projecte.configuracio.servei.ServeiCanviTaxa;
import com.projecte.configuracio.servei.ServeiEstadistiques;
import com.projecte.gui.tema.apis.MidesUI;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.Taules;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FinestraEstadistiques extends JFrame {
    private PanellEstadistiques estadistiques;

    private final ServeiEstadistiques serveiEstadistiques;
    private final ServeiCanviTaxa serveiCanviTaxa;
    private final Navegador navegador;

    public FinestraEstadistiques(ServeiEstadistiques serveiEstadistiques, ServeiCanviTaxa serveiCanviTaxa, Navegador navegador) {
        this.serveiEstadistiques = serveiEstadistiques;
        this.serveiCanviTaxa = serveiCanviTaxa;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();

        navegador.registrarEstadistiques(this);

        TemaUI.aplicarFrame(this);
    }

    private void inicialitzarComponents() {
        estadistiques = new PanellEstadistiques(serveiEstadistiques, serveiCanviTaxa);
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Estadístiques");
        setSize(MidesUI.FINESTRA_MITJANA);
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
                navegador.registrarEstadistiques(null);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JPanel panellNord = Panells.capsalera(TemaUI.crearTitol("Estadístiques del negoci"), Box.createVerticalStrut(8), TemaUI.crearSubtitol("Resum de l'activitat del negoci"));

        JScrollPane scroll = Taules.scroll(estadistiques, 16);

        add(panellNord, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public void refrescar() {
        estadistiques.refrescar();
    }
}
