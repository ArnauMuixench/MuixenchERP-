package com.projecte.gui.recordatoris;

import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.Taules;
import com.projecte.gui.tema.apis.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FinestraRecordatoris extends JFrame {
    private PanellRecordatoris panellRecordatoris;

    private final ServeiRecordatoris serveiRecordatoris;
    private final Navegador navegador;

    public FinestraRecordatoris(ServeiRecordatoris serveiRecordatoris, Navegador navegador) {
        this.serveiRecordatoris = serveiRecordatoris;
        this.navegador = navegador;

        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();

        navegador.registrarRecordatoris(this);

        TemaUI.aplicarFrame(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        panellRecordatoris = new PanellRecordatoris(serveiRecordatoris);
    }

    private void configurarFinestra() {
        setTitle("MUIXENCH ERP - Recordatoris");

        setSize(900, 500);

        setMinimumSize(new Dimension(750, 450));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {

                navegador.registrarRecordatoris(null);

            }
        });
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JPanel panellNord = Panells.capsalera(TemaUI.crearTitol("Recordatoris d'entrega"), TemaUI.crearSubtitol("Projectes que necessiten la teva atenció"));

        JScrollPane scroll = Taules.scroll(panellRecordatoris);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(panellNord, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public void refrescar() {
        panellRecordatoris.refrescar();

        revalidate();
        repaint();
    }
}
