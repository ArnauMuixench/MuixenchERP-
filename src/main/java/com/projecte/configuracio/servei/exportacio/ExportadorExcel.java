package com.projecte.configuracio.servei.exportacio;

import com.projecte.configuracio.servei.dtos.ClientExportacioDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExportadorExcel implements Exportador {
    @Override
    public void exportar(Object dades, File fitxer) throws IOException {
        if (!(dades instanceof List<?> llista)) {
            throw new IllegalArgumentException("Les dades han de ser una llista de ClientExportacioDTO");
        }

        try (Workbook workbook = new XSSFWorkbook()){
            Sheet fulla = workbook.createSheet("Clients");

            CellStyle estilCapsalera = workbook.createCellStyle();
            Font fontCapsalera = workbook.createFont();
            fontCapsalera.setBold(true);
            estilCapsalera.setFont(fontCapsalera);

            String[] capsaleres = {
                    "ID",
                    "Nom client",
                    "Contacte",
                    "Servei",
                    "Divisa",
                    "País",
                    "Preu introduït",
                    "Preu euros",
                    "Preu USD",
                    "Preu MXN",
                    "Hores treballades",
                    "Preu total per hores",
                    "Data rebuda",
                    "Data entrega prevista",
                    "Data entrega final",
                    "Estat"
            };

            Row filaCapsalera = fulla.createRow(0);

            for (int i = 0; i < capsaleres.length; i++) {
                Cell cela = filaCapsalera.createCell(i);
                cela.setCellValue(capsaleres[i]);
                cela.setCellStyle(estilCapsalera);
            }

            int numeroFila = 1;

            for (Object dada : llista) {
                if (!(dada instanceof ClientExportacioDTO client)) {
                    throw new IllegalArgumentException("La llista conté dades que no son de ClientExportacioDTO");
                }

                Row fila = fulla.createRow(numeroFila++);

                fila.createCell(0).setCellValue(client.getId());
                posarText(fila.createCell(1), client.getNomClient());
                posarText(fila.createCell(2), client.getContacte());
                posarText(fila.createCell(3), client.getServeiSolicitat());
                posarText(fila.createCell(4), client.getDivisa());
                posarText(fila.createCell(5), client.getPais());

                posarNumero(fila.createCell(6), client.getPreuIntroduit());
                posarNumero(fila.createCell(7), client.getPreuEuros());      // NOU
                posarNumero(fila.createCell(8), client.getPreuUSD());        // NOU
                posarNumero(fila.createCell(9), client.getPreuMXN());        // NOU

                posarNumero(fila.createCell(10), client.getNumHoresTreballades());
                posarNumero(fila.createCell(11), client.getPreuTotalHores());

                posarText(fila.createCell(12), client.getDataRebuda());
                posarText(fila.createCell(13), client.getDataEntregaPrevista());
                posarText(fila.createCell(14), client.getDataEntregaFinal());
                posarText(fila.createCell(15), client.getEstat());

            }

            for (int i = 0; i < capsaleres.length; i++) {
                fulla.autoSizeColumn(i);
            }

            try (FileOutputStream sortida = new FileOutputStream(fitxer)){
                workbook.write(sortida);
            }
        }
    }

    private void posarNumero(Cell cela, Number valor) {
        if (valor != null) {
            cela.setCellValue(valor.doubleValue());
        }
    }

    private void posarText(Cell cela, Object valor) {
        if (valor != null) {
            cela.setCellValue(valor.toString());
        }
    }
}
