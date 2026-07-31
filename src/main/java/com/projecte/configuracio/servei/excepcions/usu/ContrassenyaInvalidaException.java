package com.projecte.configuracio.servei.excepcions.usu;

public class ContrassenyaInvalidaException extends RuntimeException {
    public ContrassenyaInvalidaException(String message) {
        super(message);
    }
}
