package com.projecte.configuracio.servei.dtos;

import com.projecte.classes.Client;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.configuracio.servei.ServeiPreu;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Getter
public class ClientExportacioDTO {
    private final int id;
    private final String nomClient;
    private final String contacte;
    private final String serveiSolicitat;

    private final String divisa;
    private final String pais;

    private final BigDecimal preuIntroduit;
    private final BigDecimal preuTotalHores;

    private final BigDecimal preuEuros;
    private final BigDecimal preuUSD;
    private final BigDecimal preuMXN;

    private final int numHoresTreballades;

    private final LocalDate dataRebuda;
    private final LocalDate dataEntregaPrevista;
    private final LocalDate dataEntregaFinal;

    private final String estat;


    public ClientExportacioDTO(Client client, ServeiPreu serveiPreu) {
        this.id = client.getId();
        this.nomClient = client.getNomClient();

        this.contacte = client.getContacte() != null
                ? client.getContacte().name()
                : null;

        this.serveiSolicitat = client.getServeiSolicitat();

        this.divisa = client.getDivisa() != null
                ? client.getDivisa().name()
                : null;

        this.pais = client.getPais() != null
                ? client.getPais().name()
                : null;

        this.preuIntroduit = client.getPreuIntroduit();

        this.numHoresTreballades = client.getNumHoresTreballades();
        this.preuTotalHores = client.getPreuTotalHores();

        this.dataRebuda = client.getDataRebuda();
        this.dataEntregaPrevista = client.getDataEntregaPrevista();
        this.dataEntregaFinal = client.getDataEntregaFinal();

        this.estat = client.getEstat() != null
                ? client.getEstat().name()
                : null;

        BigDecimal preuBase = client.obtenirPreuRellevant();
        Divisa divisaOriginal = client.getDivisa();

        if (preuBase != null && preuBase.signum() > 0 && divisaOriginal != null) {
            Map<Divisa, BigDecimal> conversions = serveiPreu.ferConversions(preuBase, divisaOriginal);

            this.preuEuros = conversions.getOrDefault(Divisa.EURO, BigDecimal.ZERO);
            this.preuUSD = conversions.getOrDefault(Divisa.USD, BigDecimal.ZERO);
            this.preuMXN = conversions.getOrDefault(Divisa.MXN, BigDecimal.ZERO);
        } else {
            this.preuEuros = BigDecimal.ZERO;
            this.preuUSD = BigDecimal.ZERO;
            this.preuMXN = BigDecimal.ZERO;
        }
    }
}
