package com.projecte.configuracio.daos.servei.excepcions.cli;

public class DivisaNoValidaException extends IllegalArgumentException {
    public DivisaNoValidaException(String message) {
        super(message);
    }
}
