package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.daos.servei.ServeiSessioUsuari;
import com.projecte.configuracio.daos.servei.ServeiUsuari;
import com.projecte.gui.tema.Botons;
import com.projecte.gui.tema.TemaUI;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GestioUsuarisDialog extends JDialog {
    private final ServeiUsuari serveiUsuari;
    private final PanellGestioUsuaris panellGestio;

    private JLabel titol;

    private JButton botoAdmin;
    private JButton botoUsuari;
    private JButton botoEliminar;
    private JButton botoActualitzar;
    private JButton botoTancar;

    public GestioUsuarisDialog(JFrame pare) {
        super(pare, "Gestió d'usuaris", true);

        serveiUsuari = new ServeiUsuari();
        panellGestio = new PanellGestioUsuaris();

        inicialitzarComponents();
        configurarDialog();
        configurarLayout();
        configurarEvents();
        carregarUsuaris();

        setVisible(true);
    }

    private void inicialitzarComponents() {
        titol = new JLabel("Gestió d'usuaris");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(new Font("SansSerif", Font.BOLD, 22));
        TemaUI.aplicarEtiqueta(titol);

        botoAdmin = Botons.botoExit("Convertir a Admin", "admin.png");
        botoUsuari = Botons.botoSecundari("Convertir a Usuari", "usuaris.png");
        botoEliminar = Botons.botoPerillos("Eliminar", "eliminar.png");
        botoActualitzar = Botons.botoPrimari("Actualitzar", "actualitzar.png");
        botoTancar = Botons.botoSecundari("Tancar", "tancarSessio.png");
    }

    private void configurarDialog() {
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarDialog(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));

        add(titol, BorderLayout.NORTH);
        add(panellGestio, BorderLayout.CENTER);

        JPanel panellBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panellBotons.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        TemaUI.aplicarPanell(panellBotons);

        panellBotons.add(botoAdmin);
        panellBotons.add(botoUsuari);
        panellBotons.add(botoEliminar);
        panellBotons.add(Box.createHorizontalStrut(20));
        panellBotons.add(botoActualitzar);
        panellBotons.add(botoTancar);
        add(panellBotons, BorderLayout.SOUTH);
    }

    private void configurarEvents() {
        botoAdmin.addActionListener(e -> convertirAAdmin());
        botoUsuari.addActionListener(e -> convertirAUsuari());
        botoEliminar.addActionListener(e -> eliminarUsuari());
        botoActualitzar.addActionListener(e -> carregarUsuaris());
        botoTancar.addActionListener(e -> dispose());

        getRootPane().setDefaultButton(botoActualitzar);
    }

    private void carregarUsuaris() {
        try {
            List<Usuari> usuaris = serveiUsuari.obtenirTots();
            panellGestio.carregarUsuaris(usuaris);
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void convertirAAdmin() {
        try {
            Usuari usuari = panellGestio.getUsuariSeleccionat();

            if (usuari == null) {
                mostrarMissatge("Has de seleccionar un usuari");
                return;
            }

            if (!confirmar("Segur que vols convertir aquest usuari en un administrador?")) {
                return;
            }

            serveiUsuari.ferAdmin(usuari);
            JOptionPane.showMessageDialog(this, "L'usuari ara és administrador");
            carregarUsuaris();
            panellGestio.netejarSeleccio();
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void convertirAUsuari() {
        try {
            Usuari usuari = panellGestio.getUsuariSeleccionat();

            if (usuari == null) {
                mostrarMissatge("Has de seleccionar un usuari");
                return;
            }

            if (!confirmar("Segur que vols convertir aquest usuari en un no administrador?")) {
                return;
            }

            serveiUsuari.ferUsuari(usuari);
            mostrarMissatge("L'usuari ja no és administrador");
            carregarUsuaris();
            panellGestio.netejarSeleccio();
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void eliminarUsuari() {
        try {
            Usuari usuari = panellGestio.getUsuariSeleccionat();

            if (usuari == null) {
                JOptionPane.showMessageDialog(this, "Selecciona un usuari");
                return;
            }

            if (!confirmar("Segur que vols eliminar aquest usuari?")) {
                return;
            }

            serveiUsuari.eliminar(usuari);
            carregarUsuaris();
            panellGestio.netejarSeleccio();

            JOptionPane.showMessageDialog(this, "Usuari eliminat correctament");
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private boolean confirmar(String missatge) {
        return JOptionPane.showConfirmDialog(this, missatge, "Confirmació", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void mostrarMissatge(String missatge) {
        JOptionPane.showMessageDialog(this, missatge, "Informació", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
