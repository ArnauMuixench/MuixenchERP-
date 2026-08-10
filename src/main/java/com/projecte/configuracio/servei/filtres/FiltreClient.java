package com.projecte.configuracio.servei.filtres;

import com.projecte.classes.enums.cli.*;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FiltreClient {
    private String nom;
    private PlataformaContacte plataforma;
    private String servei;
    private Pais pais;
    private Divisa divisa;
    private EstatComanda estat;
    private PrioritatComanda prioritat;
    private LocalDate dataRebudaDesDe;
    private LocalDate dataRebudaFinsA;
    private LocalDate dataPrevistaDesDe;
    private LocalDate dataPrevistaFinsA;
    private LocalDate dataEntregaDesDe;
    private LocalDate dataEntregaFinsA;
}
