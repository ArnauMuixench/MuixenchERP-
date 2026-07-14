package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import org.springframework.stereotype.Service;

@Service
public class ServeiSessioUsuari {
    private static Usuari usuariActual;

    private ServeiSessioUsuari() {}

    public static void iniciarSessio(Usuari usuari) {
        usuariActual = usuari;
    }

    public static Usuari obtenirUsuariActual() {
        return usuariActual;
    }

    public static boolean esAdmin() {
        return hiHaSessio() && usuariActual.getRol() == Rol.ADMINISTRADOR;
    }

    public static boolean esUsuari() {return hiHaSessio() && usuariActual.getRol() == Rol.USUARI;}

    public static void tancarSessio() {
        if (!hiHaSessio()) {
            return;
        }
        usuariActual = null;
    }

    public static Rol obtenirRol() {
        if (!hiHaSessio()){
            return null;
        }

        return usuariActual.getRol();
    }

    public static String obtenirNomUsuari() {
        if (!hiHaSessio()) {
            return "";
        }

        return usuariActual.getNomUsuari();
    }

    public static boolean hiHaSessio() {
        return usuariActual != null;
    }
}
