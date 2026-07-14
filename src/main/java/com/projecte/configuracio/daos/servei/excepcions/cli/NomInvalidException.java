package com.projecte.configuracio.daos.servei.excepcions.cli;

public class NomInvalidException extends IllegalArgumentException {
    public NomInvalidException(String message) {
        super(message);
    }
}
