package com.projecte.configuracio.servei.excepcions.cli;

public class ServeiInvalidException extends IllegalArgumentException {
    public ServeiInvalidException(String message) {
        super(message);
    }
}
