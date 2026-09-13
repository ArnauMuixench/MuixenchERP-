package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.configuracio.repositoris.ClientRepository;
import com.projecte.configuracio.servei.dtos.ClientExportacioDTO;
import com.projecte.configuracio.servei.exportacio.ExportadorCSV;
import com.projecte.configuracio.servei.exportacio.ExportadorJSON;
import com.projecte.configuracio.servei.exportacio.ExportadorExcel;
import com.projecte.configuracio.servei.exportacio.ExportadorPDF;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.io.File;

@Service
public class ServeiExportacions {
    private final ClientRepository clientRepository;
    private final ServeiPreu serveiPreu;
    private final ExportadorJSON exportadorJSON;
    private final ExportadorCSV exportadorCSV;
    private final ExportadorExcel exportadorExcel;
    private final ExportadorPDF exportadorPDF;

    public ServeiExportacions(ClientRepository clientRepository, ServeiPreu serveiPreu, ExportadorJSON exportadorJSON, ExportadorCSV exportadorCSV, ExportadorExcel exportadorExcel, ExportadorPDF exportadorPDF) {
        this.clientRepository = clientRepository;
        this.serveiPreu = serveiPreu;
        this.exportadorJSON = exportadorJSON;
        this.exportadorCSV = exportadorCSV;
        this.exportadorExcel = exportadorExcel;
        this.exportadorPDF = exportadorPDF;
    }

    public void exportarTotsClientsJSON(File fitxer) throws IOException {
        exportarClientsJSON(clientRepository.findAll(), fitxer);
    }

    public void exportarTotsClientsCSV(File fitxer) throws IOException {
        exportarClientsCSV(clientRepository.findAll(), fitxer);
    }

    public void exportarTotsClientsExcel(File fitxer) throws IOException {
        exportarClientsExcel(clientRepository.findAll(), fitxer);
    }

    public void exportarTotsClientsPDF(File fitxer) throws IOException {
        exportarClientsPDF(clientRepository.findAll(), fitxer);
    }

    public void exportarClientsJSON(List<Client> clients, File fitxer) throws IOException {
        exportadorJSON.exportar(convertirADTO(clients), fitxer);
    }

    public void exportarClientsCSV(List<Client> clients, File fitxer) throws IOException {
        exportadorCSV.exportar(convertirADTO(clients), fitxer);
    }

    public void exportarClientsExcel(List<Client> clients, File fitxer) throws IOException {
        exportadorExcel.exportar(convertirADTO(clients), fitxer);
    }

    public void exportarClientsPDF(List<Client> clients, File fitxer) throws IOException {
        exportadorPDF.exportar(convertirADTO(clients), fitxer);
    }

    private List<ClientExportacioDTO> convertirADTO(List<Client> clients) {
        return clients.stream().map(client -> new ClientExportacioDTO(client, serveiPreu)).toList();
    }
}
