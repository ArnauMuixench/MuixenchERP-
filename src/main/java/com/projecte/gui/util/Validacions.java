package com.projecte.gui.util;

import java.util.regex.Pattern;

public final class Validacions {
    private Validacions() {}

    private static final Pattern PATRO_NOM_USUARI = Pattern.compile("^[A-Za-zÀ-ÿ0-9_.-]{3,30}$");
    private static final Pattern PATRO_CORREU = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static boolean nomUsuariInvalid(String nom) {
        return PATRO_NOM_USUARI.matcher(nom).matches();
    }

    public static boolean correuInvalid(String correu) {
        return PATRO_CORREU.matcher(correu).matches();
    }
}
