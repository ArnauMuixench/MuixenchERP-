package com.projecte.configuracio.servei.excepcions.cli;

public class NomInvalidException extends IllegalArgumentException {
    public NomInvalidException(String message) {
        super(message);
    }
}
