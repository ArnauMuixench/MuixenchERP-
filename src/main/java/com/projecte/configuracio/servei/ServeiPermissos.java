package com.projecte.configuracio.servei;

import com.projecte.classes.enums.usu.Rol;
import org.springframework.stereotype.Service;

@Service
public class ServeiPermissos {
    private final ServeiSessioUsuari serveiSessioUsuari;

    public ServeiPermissos(ServeiSessioUsuari serveiSessioUsuari) {
        this.serveiSessioUsuari = serveiSessioUsuari;
    }

    public boolean esAdmin() {
        return serveiSessioUsuari.teRol(Rol.ADMINISTRADOR);
    }

    public boolean potGestionarUsuaris() {
        return esAdmin();
    }
}
