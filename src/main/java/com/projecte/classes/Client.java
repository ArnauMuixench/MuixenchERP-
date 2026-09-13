package com.projecte.classes;

import com.projecte.classes.enums.cli.*;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

//Classe entitat que simbolitza cada client amb la seva comanda

@NoArgsConstructor
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

@Entity
@Table(name = "clients")
public class Client {
    //Informació bàsica del client
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private int id;

    @Column(nullable = false)
    @ToString.Include
    private String nomClient;

    @Enumerated(EnumType.STRING)
    @ToString.Include
    private PlataformaContacte contacte;

    private String serveiSolicitat;

    //Dades econòmiques
    @Enumerated(EnumType.STRING)
    private Divisa divisa;

    @Enumerated(EnumType.STRING)
    @ToString.Include
    private Pais pais;

    @Column(nullable = false)
    private BigDecimal preuIntroduit;

    private int numHoresTreballades;

    private BigDecimal preuTotalHores;

    private BigDecimal preuHoraAplicat;

    //Dades relacionades amb les dates
    @Column(nullable = false)
    private LocalDate dataRebuda;

    @Column(nullable = false)
    private LocalDate dataEntregaPrevista;

    private LocalDate dataEntregaFinal;

    //Estat i prioritat de la comanda del client
    @Enumerated(EnumType.STRING)
    @ToString.Include
    private EstatComanda estat;

    @Transient
    @Enumerated(EnumType.STRING)
    private PrioritatComanda prioritat;

    public Client(String nomClient, PlataformaContacte contacte, String serveiSolicitat,
                  Divisa divisa, Pais pais, BigDecimal preuIntroduit, int numHoresTreballades, BigDecimal preuTotalHores,
                  LocalDate dataRebuda, LocalDate dataEntregaPrevista, LocalDate dataEntregaFinal, EstatComanda estat) {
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
    }

    public BigDecimal obtenirPreuRellevant() {
        if (contacte == PlataformaContacte.UPWORK) {
            return preuTotalHores != null
                    ? preuTotalHores
                    : BigDecimal.ZERO;
        }

        return preuIntroduit != null
                ? preuIntroduit
                : BigDecimal.ZERO;
    }
}
