package com.projecte.classes;

import com.projecte.classes.enums.cli.Divisa;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "taxes_canvi")
public class TaxaCanvi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Divisa divisa;

    @Column(nullable = false, precision = 10, scale = 6)
    private BigDecimal taxaCanvi;

    @Column(nullable = false)
    private LocalDateTime dataActualitzacio;

    public TaxaCanvi(Divisa divisa, BigDecimal taxaCanvi, LocalDateTime dataActualitzacio) {
        this.divisa = divisa;
        this.taxaCanvi = taxaCanvi;
        this.dataActualitzacio = dataActualitzacio;
    }
}
