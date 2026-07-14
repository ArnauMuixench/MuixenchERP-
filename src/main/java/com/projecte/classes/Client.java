package com.projecte.classes;

import com.projecte.classes.enums.cli.*;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "clients")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nomClient;

    @Enumerated(EnumType.STRING)
    private PlataformaContacte contacte;

    private String serveiSolicitat;

    @Enumerated(EnumType.STRING)
    private Divisa divisa;

    @Enumerated(EnumType.STRING)
    private Pais pais;

    @Column(nullable = false)
    private BigDecimal preuIntroduit;

    @Column(name = "preu_euros")
    private BigDecimal preuEuros;

    @Column(name = "preu_dolars")
    private BigDecimal preuUSD;

    @Column(name = "preu_pesos_mx")
    private BigDecimal preuMXN;

    private int numHoresTreballades;
    private BigDecimal preuTotalHores;

    @Column(nullable = false)
    private LocalDate dataRebuda;

    @Column(nullable = false)
    private LocalDate dataEntregaPrevista;


    private LocalDate dataEntregaFinal;

    @Enumerated(EnumType.STRING)
    private EstatComanda estat;

    @Transient
    @Enumerated(EnumType.STRING)
    private PrioritatComanda prioritat;

    public Client(String nomClient, PlataformaContacte contacte, String serveiSolicitat,
                  Divisa divisa, Pais pais, BigDecimal preuIntroduit, int numHoresTreballades, BigDecimal preuTotalHores,
                  LocalDate dataRebuda, LocalDate dataEntregaPrevista, LocalDate dataEntregaFinal, EstatComanda estat, PrioritatComanda prioritat) {
        this.nomClient = nomClient;
        this.contacte = contacte;
        this.serveiSolicitat = serveiSolicitat;
        this.divisa = divisa;
        this.pais = pais;
        this.preuIntroduit = preuIntroduit;
        this.numHoresTreballades = numHoresTreballades;
        this.preuTotalHores = preuTotalHores;
        this.dataRebuda = dataRebuda;
        this.dataEntregaPrevista = dataEntregaPrevista;
        this.dataEntregaFinal = dataEntregaFinal;
        this.estat = estat;
        this.prioritat = prioritat;
    }
}
