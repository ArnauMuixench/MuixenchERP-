package com.projecte.classes.enums.usu;

import lombok.Getter;

@Getter
public enum Rol {
    ADMINISTRADOR("Administrador", true),
    USUARI("Usuari", false);

    private final String nomRol;
    private final boolean administrador;

    Rol(String nomRol, boolean administrador) {
        this.nomRol = nomRol;
        this.administrador = administrador;
    }

    public boolean esAdministrador() {
        return administrador;
    }

    @Override
    public String toString() {
        return getNomRol();
    }
}
