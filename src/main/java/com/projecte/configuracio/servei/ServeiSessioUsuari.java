package com.projecte.configuracio.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import org.springframework.stereotype.Service;

@Service
public class ServeiSessioUsuari {
    private Usuari usuariActual;

    public void iniciarSessio(Usuari usuari) {
        this.usuariActual = usuari;
    }

    public Usuari obtenirUsuariActual() {
        return usuariActual;
    }

    public boolean esAdmin() {
        return teRol(Rol.ADMINISTRADOR);
    }

    public boolean esUsuari() {
        return teRol(Rol.USUARI);
    }

    public boolean teRol(Rol rol) {
        return obtenirRol() == rol;
    }

    public void tancarSessio() {
        usuariActual = null;
    }

    public Rol obtenirRol() {
        return hiHaSessio() ? usuariActual.getRol() : null;
    }

    public String obtenirNomUsuari() {
        return hiHaSessio() ? usuariActual.getNomUsuari() : "";
    }

    public boolean hiHaSessio() {
        return usuariActual != null;
    }
}
