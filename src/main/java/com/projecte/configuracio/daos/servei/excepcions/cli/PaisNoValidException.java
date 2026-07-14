package com.projecte.configuracio.daos.servei.excepcions.cli;

public class PaisNoValidException extends IllegalArgumentException {
    public PaisNoValidException(String message) {
        super(message);
    }
}
