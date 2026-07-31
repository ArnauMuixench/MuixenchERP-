package com.projecte.gui.util;

import java.util.regex.Pattern;

public final class Validacions {
    private Validacions() {}

    private static final Pattern PATRO_NOM_USUARI = Pattern.compile("^[A-Za-zÀ-ÿ0-9_.-]+(?: [A-Za-zÀ-ÿ0-9_.-]+)*$");
    private static final Pattern PATRO_CORREU = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static boolean nomUsuariValid(String nom) {
        return nom != null && PATRO_NOM_USUARI.matcher(nom.trim()).matches();
    }

    public static boolean correuValid(String correu) {
        return correu != null && PATRO_CORREU.matcher(correu.trim()).matches();
    }
}
