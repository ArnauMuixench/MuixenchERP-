package com.projecte.gui.principal;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.Panells;
import com.projecte.gui.tema.apis.TemaUI;
import lombok.Getter;

@Getter
public class PanellCerca extends JPanel{
    private PlaceHolderTextField textCerca;
    private JButton botoCerca;
    private JButton botoMostrarTots;

    public PanellCerca() {
        inicialitzarComponents();
        configurarLayout();
    }

    private void inicialitzarComponents() {
        textCerca = new PlaceHolderTextField(30, "Cerca per paràmetres específics...");
        botoCerca = Botons.botoPrimari("Cercar", "cercar.png");
        botoMostrarTots = Botons.botoSecundari("Mostrar tots", "mostrar.png");

        textCerca.addActionListener(e -> botoCerca.doClick());
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 0));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        textCerca.setPreferredSize(new Dimension(300, 34));

        add(TemaUI.crearEtiqueta("Cerca:"), BorderLayout.WEST);
        add(textCerca, BorderLayout.CENTER);
        add(Panells.botonsFlow(botoCerca, botoMostrarTots), BorderLayout.EAST);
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
