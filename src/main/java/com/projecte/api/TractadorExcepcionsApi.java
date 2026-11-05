package com.projecte.api;

import com.projecte.configuracio.servei.excepcions.mixt.ValidacioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class TractadorExcepcionsApi {
    @ExceptionHandler(ValidacioException.class)
    public ResponseEntity<Map<String, String>> gestionarValidacio(ValidacioException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("Error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> gestionarErrorGeneral(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("Error", "Error intern del servidor: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
