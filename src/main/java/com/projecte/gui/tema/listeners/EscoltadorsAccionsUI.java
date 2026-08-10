package com.projecte.gui.tema.listeners;

import javax.swing.*;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionListener;

public final class EscoltadorsAccionsUI {
    private EscoltadorsAccionsUI() {}

    public static ActionListener crear(Runnable accio) {
        return e -> accio.run();
    }

    public static void afegir(AbstractButton boto, Runnable accio) {
        boto.addActionListener(crear(accio));
    }

    public static void afegir(JComboBox<?> combo, Runnable accio) {
        combo.addActionListener(crear(accio));
    }

    public static void afegir(Runnable accio, JTextField... camps) {
        DocumentListener listener = EscoltadorDocumentsUI.crear(accio);

        for (JTextField camp : camps) {
            camp.getDocument().addDocumentListener(listener);
        }
    }

    public static void afegir(JTextField camp, Runnable accio) {
        camp.addActionListener(crear(accio));
    }
}
