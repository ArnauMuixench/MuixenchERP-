package com.projecte.configuracio.servei.excepcions.cli;

public class ClientNulException extends IllegalArgumentException {
    public ClientNulException(String message) {
        super(message);
    }
}
