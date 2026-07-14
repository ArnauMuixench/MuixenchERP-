package com.projecte.gui.estadistiques;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ResumEstadistiques {
    private int totalClients;
    private int projectesAquestMes;
    private int totalHores;

    private int pendents;
    private int entregades;
    private int cancelades;

    private int clientsUpwork;
    private int clientsFiverr;
    private int clientsWallapop;

    private int clientsEspanya;
    private int clientsEUA;
    private int clientsMexic;

    private BigDecimal ingressosTotals;
    private BigDecimal ingressosEUR;
    private BigDecimal ingressosUSD;
    private BigDecimal ingressosMXN;

    public ResumEstadistiques() {
        ingressosTotals = BigDecimal.ZERO;
        ingressosEUR = BigDecimal.ZERO;
        ingressosUSD = BigDecimal.ZERO;
        ingressosMXN = BigDecimal.ZERO;
    }
}
