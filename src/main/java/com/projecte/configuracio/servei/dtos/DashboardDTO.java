package com.projecte.configuracio.servei.dtos;

import com.projecte.classes.Client;

import com.projecte.classes.recordatoris.Recordatori;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class DashboardDTO {
    private long totalClients;
    private long clientsPendents;
    private long clientsEntregats;
    private long clientsCancelats;

    private BigDecimal beneficiTotal;
    private BigDecimal beneficiMensual;

    private long comandesEndarrerides;
    private long entreguesAvui;
    private long entreguesSetmana;

    private List<Client> properesEntregues;
    private List<Recordatori> recordatorisUrgents;

    private int totalRecordatoris;

    private long recordatorisPendents;
}
