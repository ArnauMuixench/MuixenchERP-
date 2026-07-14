package com.projecte.configuracio.daos.servei.excepcions.usu;

public class UsuariNulException extends IllegalArgumentException {
    public UsuariNulException(String message) {
        super(message);
    }
}
