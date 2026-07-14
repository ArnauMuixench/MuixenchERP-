package com.projecte;

import com.projecte.gui.login.FinestraLogin;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        iniciarAplicacio();
    }

    public static void iniciarAplicacio() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new FinestraLogin());
    }
}
