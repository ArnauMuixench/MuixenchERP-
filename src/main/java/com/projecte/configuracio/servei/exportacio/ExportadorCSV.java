package com.projecte.configuracio.servei.exportacio;

import com.projecte.configuracio.servei.dtos.ClientExportacioDTO;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
public class ExportadorCSV implements Exportador {
    @Override
    public void exportar(Object dades, File fitxer) throws IOException {
        if (!(dades instanceof List<?> llista)) {
            throw new IllegalArgumentException("Les dades han de ser una llista de ClientExportacioDTO");
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(
                        "ID",
                        "Nom client",
                        "Contacte",
                        "Servei",
                        "Divisa",
                        "País",
                        "Preu introduit",
                        "Preu euros",
                        "Preu USD",
                        "Preu MXN",
                        "Hores treballades",
                        "Preu total hores",
                        "Data rebuda",
                        "Data entrega prevista",
                        "Data entrega final",
                        "Estat"
                ).build();

        try (
                FileWriter escriptor = new FileWriter(fitxer, StandardCharsets.UTF_8);
                CSVPrinter csv = new CSVPrinter(escriptor, format)
        ){
            for (Object dada : llista) {
                if (!(dada instanceof ClientExportacioDTO client)) {
                    throw new IllegalArgumentException("La llista conté dades que no son ClientExportacioDTO");
                }

                csv.printRecord(
                        client.getId(),
                        client.getNomClient(),
                        client.getContacte(),
                        client.getServeiSolicitat(),
                        client.getDivisa(),
                        client.getPais(),
                        client.getPreuIntroduit(),
                        client.getPreuEuros(),
                        client.getPreuUSD(),
                        client.getPreuMXN(),
                        client.getNumHoresTreballades(),
                        client.getPreuTotalHores(),
                        client.getDataRebuda(),
                        client.getDataEntregaPrevista(),
                        client.getDataEntregaFinal(),
                        client.getEstat()
                );
            }
        }
    }
}
