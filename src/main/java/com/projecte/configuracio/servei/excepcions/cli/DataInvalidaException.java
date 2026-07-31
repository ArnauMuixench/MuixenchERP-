package com.projecte.configuracio.servei.excepcions.cli;

public class DataInvalidaException extends IllegalArgumentException {
    public DataInvalidaException(String message) {
        super(message);
    }
}
