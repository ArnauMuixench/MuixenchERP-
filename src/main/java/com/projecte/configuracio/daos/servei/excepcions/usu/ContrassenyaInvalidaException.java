package com.projecte.configuracio.daos.servei.excepcions.usu;

public class ContrassenyaInvalidaException extends RuntimeException {
    public ContrassenyaInvalidaException(String message) {
        super(message);
    }
}
