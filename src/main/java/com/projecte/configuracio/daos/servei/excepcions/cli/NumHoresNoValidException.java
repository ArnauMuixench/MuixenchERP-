package com.projecte.configuracio.daos.servei.excepcions.cli;

public class NumHoresNoValidException extends IllegalArgumentException {
    public NumHoresNoValidException(String message) {
        super(message);
    }
}
