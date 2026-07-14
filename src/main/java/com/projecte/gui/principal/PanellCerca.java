package com.projecte.gui.principal;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.PlaceHolderTextField;
import lombok.Getter;

@Getter
public class PanellCerca extends JPanel{
    private final PlaceHolderTextField textCerca;
    private final JButton botoCerca;
    private final JButton botoMostrarTots;

    public PanellCerca() {
        setLayout(new BorderLayout(10, 0));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel barraCerca = new JLabel("Cerca:");

        textCerca = new PlaceHolderTextField(30, "Cerca per paràmetres específics...");
        botoCerca = Botons.botoPrimari("Cercar", "cercar.png");
        botoMostrarTots = Botons.botoSecundari("Mostrar tots", "mostrar.png");

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panellBotons.add(botoCerca);
        panellBotons.add(botoMostrarTots);

        textCerca.setPreferredSize(new Dimension(300, 34));
        textCerca.addActionListener(e -> botoCerca.doClick());

        add(barraCerca, BorderLayout.WEST);
        add(textCerca, BorderLayout.CENTER);
        add(panellBotons, BorderLayout.EAST);
    }

    public String obtenirTextCerca() {
        return textCerca.getText().trim();
    }

    public void netejar() {
        textCerca.setText("");
    }

    public void addCercarListener(ActionListener listener) {
        botoCerca.addActionListener(listener);
    }

    public void addMostrarTotsListener(ActionListener listener) {
        botoMostrarTots.addActionListener(e -> {
            netejar();
            listener.actionPerformed(e);
        });
    }
}
