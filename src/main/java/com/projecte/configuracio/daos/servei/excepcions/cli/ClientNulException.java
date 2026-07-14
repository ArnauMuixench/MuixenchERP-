package com.projecte.configuracio.daos.servei.excepcions.cli;

public class ClientNulException extends IllegalArgumentException {
    public ClientNulException(String message) {
        super(message);
    }
}
