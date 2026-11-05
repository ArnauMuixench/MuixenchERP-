package com.projecte.configuracio.servei.dtos;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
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
    private long totalClients;
    private long projectesAquestMes;
    private long horesTotals;

    private long comandesPendents;
    private long comandesEntregades;
    private long comandesCancelades;

    private Map<Divisa, BigDecimal> beneficiBrutPerDivisa;
    private Map<Divisa, BigDecimal> impostosPerDivisa;
    private Map<Divisa, BigDecimal> beneficiNetPerDivisa;

    private BigDecimal beneficiBrutTotalEuros;
    private BigDecimal impostosTotalEuros;
    private BigDecimal beneficiNetTotalEuros;

    private Map<Divisa, BigDecimal> comissionsPerDivisa;
    private BigDecimal totalComissionsEuros;

    private Map<Divisa, BigDecimal> ingressosPerDivisa;

    private BigDecimal ingressosTotalsEuros;

    private Map<Pais, Long> clientsPerPais;
    private Map<PlataformaContacte, Long> clientsPerPlataforma;
}
