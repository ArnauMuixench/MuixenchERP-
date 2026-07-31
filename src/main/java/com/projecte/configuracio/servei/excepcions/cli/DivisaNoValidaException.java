package com.projecte.configuracio.servei.excepcions.cli;

public class DivisaNoValidaException extends IllegalArgumentException {
    public DivisaNoValidaException(String message) {
        super(message);
    }
}
