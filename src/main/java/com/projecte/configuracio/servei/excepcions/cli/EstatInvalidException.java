package com.projecte.configuracio.servei.excepcions.cli;

public class EstatInvalidException extends IllegalArgumentException {
    public EstatInvalidException(String message) {
        super(message);
    }
}
