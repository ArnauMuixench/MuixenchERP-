package com.projecte.gui.tema.components.basics;

import com.toedter.calendar.JDateChooser;

import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;

public class DateChooserUI {
    public static JDateChooser crear() {
        JDateChooser escollidor = new JDateChooser();
        escollidor.setDateFormatString("yyyy-MM-dd");

        return escollidor;
    }

    public static JDateChooser crear(String placeholder) {
        JDateChooser escollidor = crear();

        return escollidor;
    }

    public static void afegirListener(Runnable accio, JDateChooser... selectors) {
        for (JDateChooser selector : selectors) {
            selector.addPropertyChangeListener("date", evt -> accio.run());
        }
    }

    public static LocalDate obtenirData(JDateChooser escollidor) {
        if (escollidor == null || escollidor.getDate() == null) {
            return null;
        }

        return escollidor.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static void establirData(JDateChooser escollidor, LocalDate data) {
        if (escollidor == null) {
            return;
        }

        escollidor.setDate(
                data == null
                ? null
                : Date.valueOf(data)
        );
    }

    public static void netejar(JDateChooser... escollidors) {
        for (JDateChooser escollidor : escollidors) {
            if (escollidor != null) {
                escollidor.setDate(null);
            }
        }
    }

    public static void afegirEscoltador(JDateChooser escollidor, Runnable accio) {
        escollidor.addPropertyChangeListener("date", evt -> accio.run());
    }
}
