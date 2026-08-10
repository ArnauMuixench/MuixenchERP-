package com.projecte.gui.tema.listeners;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public final class EscoltadorDocumentsUI {
    private EscoltadorDocumentsUI() {}

    public static DocumentListener crear(Runnable accio) {
        return new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                accio.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                accio.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                accio.run();
            }
        };
    }
}
