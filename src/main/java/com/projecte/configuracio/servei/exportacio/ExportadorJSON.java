package com.projecte.configuracio.servei.exportacio;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
public class ExportadorJSON implements Exportador {
    private final ObjectMapper objectMapper;

    public ExportadorJSON() {
        objectMapper = new ObjectMapper();

        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.findAndRegisterModules();
    }

    @Override
    public void exportar(Object dades, File fitxer) throws IOException {
        objectMapper.writeValue(fitxer, dades);
    }
}
