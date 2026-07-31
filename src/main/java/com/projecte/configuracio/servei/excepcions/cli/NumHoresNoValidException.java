package com.projecte.configuracio.servei.excepcions.cli;

public class NumHoresNoValidException extends IllegalArgumentException {
    public NumHoresNoValidException(String message) {
        super(message);
    }
}
