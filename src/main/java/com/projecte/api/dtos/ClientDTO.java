package com.projecte.api.dtos;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ClientDTO {
    private int id;
    private String nomClient;
    private PlataformaContacte contacte;
    private String serveiSolicitat;
    private Divisa divisa;
    private Pais pais;
    private BigDecimal preuIntroduit;
    private int numHoresTreballades;
    private BigDecimal preuTotalHores;
    private LocalDate dataRebuda;
    private LocalDate dataEntregaPrevista;
    private LocalDate dataEntregaFinal;
    private EstatComanda estat;

    private BigDecimal baseImposable;
    private BigDecimal comissioImport;
    private BigDecimal beneficiBrut;
    private BigDecimal ivaImport;
    private BigDecimal beneficiNet;

    private BigDecimal ivaPercentatge;
    private BigDecimal comissioPercentatge;
}
