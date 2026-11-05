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

    @Column(name = "benefici_brut", precision = 10, scale = 2)
    private BigDecimal beneficiBrut = BigDecimal.ZERO;

    @Column(nullable = false)
    private LocalDate dataRebuda;

    @Column(nullable = false)
    private LocalDate dataEntregaPrevista;

    private LocalDate dataEntregaFinal;

    @Enumerated(EnumType.STRING)
    @ToString.Include
    private EstatComanda estat;

    @Transient
    @Enumerated(EnumType.STRING)
    private PrioritatComanda prioritat;

    @Column(name = "base_imposable")
    private BigDecimal baseImposable;

    @Column(name = "iva_import")
    private BigDecimal ivaImport;

    @Column(name = "comissio_import")
    private BigDecimal comissioImport;

    @Column(name = "benefici_net")
    private BigDecimal beneficiNet;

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
