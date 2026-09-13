package com.projecte.configuracio.servei.excepcions.usu;

public class TokenInvalidException extends IllegalArgumentException {
    public TokenInvalidException(String message) {
        super(message);
    }
}
