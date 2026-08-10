package com.projecte.gui.tema.components.basics;

import com.projecte.configuracio.servei.excepcions.cli.QuantitatInvalidaException;
import com.projecte.gui.tema.PlaceHolderTextField;
import com.projecte.gui.tema.apis.ColorsUI;
import com.projecte.gui.tema.apis.FontsUI;
import com.projecte.gui.tema.listeners.EscoltadorDocumentsUI;
import org.springframework.cglib.core.Local;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;
import java.math.BigDecimal;
import java.time.LocalDate;

public final class CampTextUI {
    private static final int MIDA_COLUMNES = 10;

    private CampTextUI() {}

    public static void configurarLectura(JTextField camp) {
        camp.setEditable(false);
        camp.setFocusable(false);
        camp.setBorder(null);
        camp.setOpaque(false);
    }

    public static JTextField crear() {
        JTextField camp = new JTextField();
        configurar(camp);

        return camp;
    }

    public static void configurar(JTextField camp) {
        camp.setFont(FontsUI.NORMAL);
        camp.setBorder(new EmptyBorder(6, 10, 6, 10));
        camp.setBackground(ColorsUI.FONS);
        camp.setForeground(ColorsUI.TEXT_FOSC);
        camp.setCaretColor(ColorsUI.PRIMARI);
    }

    public static void configurarCamp(JTextField camp, boolean actiu) {
        camp.setEditable(actiu);
        camp.setFocusable(actiu);
    }

    public static PlaceHolderTextField crear(int columnes, String placeholder) {
        PlaceHolderTextField camp = new PlaceHolderTextField(columnes, placeholder);
        configurar(camp);

        return camp;
    }

    public static PlaceHolderTextField crearNomClient() {
        return crear(MIDA_COLUMNES, "Escriu aquí el nom");
    }

    public static PlaceHolderTextField crearPreu()  {
        return crear(MIDA_COLUMNES, "Escriu el preu");
    }

    public static PlaceHolderTextField crearCalculat(String placeholder) {
        PlaceHolderTextField camp = crear(MIDA_COLUMNES, placeholder);

        camp.setEditable(false);
        camp.setFocusable(false);
        camp.setBorder(null);
        camp.setBackground(null);

        return camp;
    }

    public static PlaceHolderTextField crearHores() {
        return crear(MIDA_COLUMNES, "Escriu el Nº d'hores");
    }

    public static PlaceHolderTextField crearData() {
        return crear(MIDA_COLUMNES, "AAAA-MM-DD");
    }

    public static void netejar(JTextField... camps) {
        for (JTextField camp : camps) {
            camp.setText("");
        }
    }

    public static String obtenirText(JTextComponent camp) {
        if (camp == null) {
            return "";
        }

        return camp.getText().trim();
    }

    public static BigDecimal obtenirBigDecimal(JTextField camp) {
        return new BigDecimal(obtenirText(camp));
    }

    public static int obtenirInteger(JTextField camp) {
        return Integer.parseInt(obtenirText(camp));
    }

    public static LocalDate obtenirData(JTextField camp) {
        String text = obtenirText(camp);

        if (text.isBlank()) {
            return null;
        }

        return LocalDate.parse(text);
    }

    public static void netejar(JTextComponent... camps) {
        for (JTextComponent camp : camps) {
            if (camp != null) {
                camp.setText("");
            }
        }
    }

    public static void habilitar(boolean habilitat, JTextField... camps) {
        for (JTextField camp : camps) {
            camp.setEnabled(habilitat);
        }
    }

    public static void establirValor(JTextField camp, String valor) {
        camp.setText(valor == null ? "" : valor);
    }

    public static void establirValor(JTextField camp, BigDecimal valor) {
        camp.setText(valor == null ? "" : valor.toString());
    }

    public static void establirValor(JTextField camp, Integer valor) {
        camp.setText(valor == null ? "" : valor.toString());
    }

    public static void establirValor(JTextField camp, LocalDate valor) {
        camp.setText(valor == null ? "" : valor.toString());
    }
}
