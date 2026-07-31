package com.projecte.configuracio.servei.excepcions.usu;

public class UsuariNulException extends IllegalArgumentException {
    public UsuariNulException(String message) {
        super(message);
    }
}
