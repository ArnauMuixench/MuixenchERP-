package com.projecte.configuracio.servei.dtos;

import com.projecte.classes.enums.cli.Pais;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.Map;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadistiquesDTO {
    private BigDecimal ingressosTotalsEuros;
    private BigDecimal ingressosTotalsUSD;
    private BigDecimal ingressosTotalsMXN;

    private BigDecimal beneficiBrutEuros;
    private BigDecimal beneficiBrutUSD;
    private BigDecimal beneficiBrutMXN;

    private BigDecimal beneficiNetEuros;
    private BigDecimal beneficiNetUSD;
    private BigDecimal beneficiNetMXN;

    // private BigDecimal totalComissions;
    // private BigDecimal totalImpostos;

    private BigDecimal totalFacturat;

    private long totalClients;
    private long projectesAquestMes;
    private int horesTotals;

    private long clientsWallapop;
    private long clientsFiverr;
    private long clientsUpwork;

    private long clientsEspanya;
    private long clientsEUA;
    private long clientsMexic;

    private Map<Pais, Long> clientsPerPais;

    private long comandesPendents;
    private long comandesEntregades;
    private long comandesCancelades;

    // private BigDecimal preuMitjaHora;

    // private Map<String, Long> serveis;
}
