package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;

public class ServeiPermissos {
    public static boolean esAdmin() {
        Usuari usuari = ServeiSessioUsuari.obtenirUsuariActual();
        return usuari != null && usuari.getRol() == Rol.ADMINISTRADOR;
    }
}
