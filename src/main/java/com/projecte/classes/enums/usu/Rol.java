package com.projecte.classes.enums.usu;

public enum Rol {
    ADMINISTRADOR(true),
    USUARI(false);

    private final boolean administrador;

    Rol(boolean administrador) {
        this.administrador = administrador;
    }

    public boolean esAdministrador() {
        return administrador;
    }

    @Override
    public String toString() {
        return switch (this) {
            case ADMINISTRADOR -> "Administrador";
            case USUARI -> "Usuari";
        };
    }
}
