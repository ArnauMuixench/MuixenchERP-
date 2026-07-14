package com.projecte.gui.recordatoris;

import com.projecte.gui.tema.TemaUI;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FinestraRecordatoris extends JFrame {
    private PanellRecordatoris panellRecordatoris;

    public FinestraRecordatoris() {
        inicialitzarComponents();
        configurarFinestra();
        configurarLayout();

        Navegador.registrarRecordatoris(this);

        TemaUI.aplicarFrame(this);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        panellRecordatoris = new PanellRecordatoris();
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

                Navegador.registrarRecordatoris(null);

            }
        });
    }

    private void configurarLayout() {
        setLayout(new BorderLayout());

        JLabel titol = new JLabel("Recordatoris d'entrega");

        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel subtitol = new JLabel("Projectes que necessiten la teva atenció");
        subtitol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setForeground(Color.GRAY);

        JPanel panellNord = new JPanel(new BorderLayout());

        TemaUI.aplicarPanell(panellNord);

        panellNord.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panellNord.add(titol, BorderLayout.NORTH);
        panellNord.add(subtitol, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(panellRecordatoris);

        TemaUI.aplicarScroll(scroll);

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
