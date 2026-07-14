package com.projecte.configuracio.daos.servei.excepcions.cli;

public class ServeiInvalidException extends IllegalArgumentException {
    public ServeiInvalidException(String message) {
        super(message);
    }
}
