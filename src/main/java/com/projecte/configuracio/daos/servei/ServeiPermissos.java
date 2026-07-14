package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import org.springframework.stereotype.Service;

@Service
public class ServeiPermissos {
    public static boolean esAdmin() {
        Usuari usuari = ServeiSessioUsuari.obtenirUsuariActual();
        return usuari != null && usuari.getRol() == Rol.ADMINISTRADOR;
    }
}
