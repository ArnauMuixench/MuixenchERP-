package com.projecte.gui.configuracio;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.dialogs.Dialogs;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.gui.tema.apis.Botons;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.apis.MidesUI;
import com.projecte.gui.tema.apis.TemaUI;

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

    public GestioUsuarisDialog(JFrame pare, ServeiUsuari serveiUsuari) {
        super(pare, "", true);

        this.serveiUsuari = serveiUsuari;
        panellGestio = new PanellGestioUsuaris();

        inicialitzarComponents();
        configurarDialog();
        configurarLayout();
        configurarEvents();
        carregarUsuaris();

        setVisible(true);
    }

    private void inicialitzarComponents() {
        inicialitzarEtiquetes();
        inicialitzarBotons();
    }

    private void inicialitzarEtiquetes() {
        titol = TemaUI.crearTitol("Gestió d'usuaris");
        titol.setHorizontalAlignment(SwingConstants.CENTER);
        titol.setFont(FontsUI.TITOL);
        TemaUI.aplicarEtiqueta(titol);
    }

    private void inicialitzarBotons() {
        botoAdmin = Botons.botoExit("Convertir a Admin", "admin.svg");
        botoUsuari = Botons.botoSecundari("Convertir a Usuari", "usuari.svg");
        botoEliminar = Botons.botoPerillos("Eliminar", "eliminar.svg");
        botoActualitzar = Botons.botoPrimari("Actualitzar", "actualitzar.svg");
        botoTancar = Botons.botoSecundari("Tancar", "tancarSessio.svg");
    }

    private void configurarDialog() {
        setSize(MidesUI.FINESTRA_PETITA);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        TemaUI.aplicarDialog(this);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));

        add(titol, BorderLayout.NORTH);
        add(panellGestio, BorderLayout.CENTER);
        add(crearPanellBotons(), BorderLayout.SOUTH);
    }

    private JPanel crearPanellBotons() {
        JPanel panell = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        panell.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        TemaUI.aplicarPanell(panell);

        panell.add(botoAdmin);
        panell.add(botoUsuari);
        panell.add(botoEliminar);
        panell.add(Box.createHorizontalStrut(20));
        panell.add(botoActualitzar);
        panell.add(botoTancar);

        return panell;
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
            Dialogs.error(this, ex);
        }
    }

    private void convertirAAdmin() {
        try {
            Usuari usuari = obtenirUsuariSeleccionatObligatori();

            if (usuari == null) {
                return;
            }

            if (!confirmar("Segur que vols convertir aquest usuari en un administrador?")) {
                return;
            }

            serveiUsuari.ferAdmin(usuari);
            mostrarMissatge("L'usuari ara és administrador");

            actualitzarVista();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void convertirAUsuari() {
        try {
            Usuari usuari = obtenirUsuariSeleccionatObligatori();

            if (usuari == null) {
                return;
            }

            if (!confirmar("Segur que vols convertir aquest usuari en un no administrador?")) {
                return;
            }

            serveiUsuari.ferUsuari(usuari);
            mostrarMissatge("L'usuari ja no és administrador");

            actualitzarVista();
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private void eliminarUsuari() {
        try {
            Usuari usuari = obtenirUsuariSeleccionatObligatori();

            if (usuari == null) {
                return;
            }

            if (!confirmar("Segur que vols eliminar aquest usuari?")) {
                return;
            }

            serveiUsuari.eliminar(usuari);
            actualitzarVista();

            mostrarMissatge("L'usuari ara està eliminat");
        } catch (Exception ex) {
            Dialogs.error(this, ex);
        }
    }

    private Usuari obtenirUsuariSeleccionatObligatori() {
        Usuari usuari = panellGestio.getUsuariSeleccionat();

        if (usuari == null) {
            mostrarMissatge("Has de seleccionar un usuari");
            return null;
        }

        return usuari;
    }

    private void actualitzarVista() {
        carregarUsuaris();
        panellGestio.netejarSeleccio();
    }

    private boolean confirmar(String missatge) {
        return JOptionPane.showConfirmDialog(this, missatge, "Confirmació", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void mostrarMissatge(String missatge) {
        JOptionPane.showMessageDialog(this, missatge, "Informació", JOptionPane.INFORMATION_MESSAGE);
    }

}
