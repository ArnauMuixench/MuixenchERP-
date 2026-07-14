package com.projecte.configuracio.daos.servei.excepcions.cli;

public class QuantitatInvalidaException extends NumberFormatException {
    public QuantitatInvalidaException(String message) {
        super(message);
    }
}
