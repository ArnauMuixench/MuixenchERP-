package com.projecte.api;

import com.projecte.configuracio.servei.ServeiExportacions;
import com.projecte.configuracio.servei.exportacio.Exportador;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/export")
public class ControladorExportacio {
    private final ServeiExportacions serveiExportacions;

    public ControladorExportacio(ServeiExportacions serveiExportacions) {
        this.serveiExportacions = serveiExportacions;
    }

    @GetMapping("/csv")
    public ResponseEntity<byte[]> exportarTotCSV() throws Exception {
        File tempFitxer = File.createTempFile("export_clienta_", ".csv");
        try {
            serveiExportacions.exportarTotsClientsCSV(tempFitxer);
            return crearResposta(tempFitxer, "csv", MediaType.parseMediaType("text/csv"));
        } finally {
            if (tempFitxer.exists()) tempFitxer.delete();
        }
    }

    @GetMapping("/excel")
    public ResponseEntity<byte[]> exportarTotExcel() throws Exception {
        File tempFitxer = File.createTempFile("export_clients_", ".xlsx");
        try {
            serveiExportacions.exportarTotsClientsExcel(tempFitxer);
            return crearResposta(tempFitxer, "xlsx", MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        } finally {
            if (tempFitxer.exists()) tempFitxer.delete();
        }
    }

    @GetMapping("/json")
    public ResponseEntity<byte[]> exportarTotJSON() throws Exception {
        File tempFitxer = File.createTempFile("export_clients_", ".json");
        try {
            serveiExportacions.exportarTotsClientsJSON(tempFitxer);
            return crearResposta(tempFitxer, "json", MediaType.APPLICATION_JSON);
        } finally {
            if (tempFitxer.exists()) tempFitxer.delete();
        }
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> exportarTotPDF() throws Exception {
        File tempFitxer = File.createTempFile("export_clients_", ".pdf");
        try {
            serveiExportacions.exportarTotsClientsPDF(tempFitxer);
            return crearResposta(tempFitxer, "pdf", MediaType.APPLICATION_PDF);
        } finally {
            if (tempFitxer.exists()) tempFitxer.delete();
        }
    }

    private ResponseEntity<byte[]> crearResposta(File fitxer, String extensio, MediaType mediaType) throws Exception {
        byte[] contingut = Files.readAllBytes(fitxer.toPath());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(mediaType);

        String nomFitxer = "clients_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "." + extensio;
        headers.setContentDisposition(ContentDisposition.builder("attachment").filename(nomFitxer).build());

        return ResponseEntity.ok().headers(headers).body(contingut);
    }
}