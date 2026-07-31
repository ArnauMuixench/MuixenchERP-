package com.projecte.configuracio.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import org.springframework.stereotype.Service;

@Service
public class ServeiPermissos {
    private final ServeiSessioUsuari serveiSessioUsuari;

    public ServeiPermissos(ServeiSessioUsuari serveiSessioUsuari) {
        this.serveiSessioUsuari = serveiSessioUsuari;
    }

    public boolean esAdmin() {
        Usuari usuari = serveiSessioUsuari.obtenirUsuariActual();
        return usuari != null && usuari.getRol() == Rol.ADMINISTRADOR;
    }
}
