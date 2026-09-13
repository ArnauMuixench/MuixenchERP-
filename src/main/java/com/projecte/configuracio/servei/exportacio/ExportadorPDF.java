package com.projecte.configuracio.servei.exportacio;

import com.projecte.configuracio.servei.dtos.ClientExportacioDTO;
import org.openpdf.text.*;
import org.openpdf.text.pdf.*;

import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExportadorPDF implements Exportador {
    @Override
    public void exportar(Object dades, File fitxer) throws IOException {
        if (!(dades instanceof List<?> llista)) {
            throw new IllegalArgumentException("Les dades han de ser una llista de ClientExportacioDTO");
        }

        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream(fitxer));

            document.open();;

            Font fontTitol = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);

            Paragraph titol = new Paragraph("Muixench ERP - Clients", fontTitol);

            titol.setAlignment(Element.ALIGN_CENTER);
            document.add(titol);

            document.add(Chunk.NEWLINE);

            PdfPTable taula = new PdfPTable(16);

            taula.setWidthPercentage(100);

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
                    "Hores",
                    "Preu total hores",
                    "Data rebuda",
                    "Entrega prevista",
                    "Entrega final",
                    "Estat"
            };

            Font fontCapsalera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8);

            for (String capsalera : capsaleres) {
                PdfPCell cela = new PdfPCell(new Phrase(capsalera, fontCapsalera));
                cela.setHorizontalAlignment(Element.ALIGN_CENTER);

                taula.addCell(cela);
            }

            Font fontDades = FontFactory.getFont(FontFactory.HELVETICA, 7);

            for (Object dada : llista) {
                if (!(dada instanceof ClientExportacioDTO client)) {
                    throw new IllegalArgumentException("La llista conté dades que no son de ClientExportacioDTO");
                }

                afegirCela(taula, client.getId(), fontDades);
                afegirCela(taula, client.getNomClient(), fontDades);
                afegirCela(taula, client.getContacte(), fontDades);
                afegirCela(taula, client.getServeiSolicitat(), fontDades);
                afegirCela(taula, client.getDivisa(), fontDades);
                afegirCela(taula, client.getPais(), fontDades);

                afegirCela(taula, client.getPreuIntroduit(), fontDades);
                afegirCela(taula, client.getPreuEuros(), fontDades);
                afegirCela(taula, client.getPreuUSD(), fontDades);
                afegirCela(taula, client.getPreuMXN(), fontDades);

                afegirCela(taula, client.getNumHoresTreballades(), fontDades);
                afegirCela(taula, client.getPreuTotalHores(), fontDades);

                afegirCela(taula, client.getDataRebuda(), fontDades);
                afegirCela(taula, client.getDataEntregaPrevista(), fontDades);
                afegirCela(taula, client.getDataEntregaFinal(), fontDades);
                afegirCela(taula, client.getEstat(), fontDades);

            }

            document.add(taula);
        } finally {
            document.close();
        }
    }

    private void afegirCela(PdfPTable taula, Object valor, Font font) {
        String text = valor != null
                ? valor.toString()
                : "";

        PdfPCell cela = new PdfPCell(new Phrase(text, font));

        taula.addCell(cela);
    }
}
