package com.projecte.configuracio.servei.excepcions.cli;

public class PaisNoValidException extends IllegalArgumentException {
    public PaisNoValidException(String message) {
        super(message);
    }
}
