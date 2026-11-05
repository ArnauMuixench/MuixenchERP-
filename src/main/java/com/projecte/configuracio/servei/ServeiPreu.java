package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.configuracio.servei.excepcions.cli.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@Slf4j
public class ServeiPreu {
    private final ServeiCanviTaxa serveiCanviTaxa;

    @Value("${muixench-erp.preu.hora-base-dolars:12.00}")
    private BigDecimal preuHoraDolar;

    public ServeiPreu(ServeiCanviTaxa serveiCanviTaxa) {
        this.serveiCanviTaxa = serveiCanviTaxa;
    }

    public BigDecimal obtenirPreuPerHora(Divisa divisa) {
        validarDivisa(divisa);
        log.info("Calculant preu per hora per a la divisa: {}", divisa);

        if (divisa == Divisa.USD) {
            log.info("La divisa és USD, retornem preu base: {}", preuHoraDolar);
            return arrodonir(preuHoraDolar);
        }

        BigDecimal taxaUSD = serveiCanviTaxa.obtenirTaxa(Divisa.USD);
        BigDecimal taxaDesti = serveiCanviTaxa.obtenirTaxa(divisa);

        log.info("Taxa USD de la base de dades: {}", taxaUSD);
        log.info("Taxa {} de la base de dades: {}", divisa, taxaDesti);

        BigDecimal preuEnEuros = preuHoraDolar.divide(taxaUSD, 6, RoundingMode.HALF_UP);
        log.info("Preu en Euros (pont): {}", preuEnEuros);

        BigDecimal preuFinalSenseArrodonir = preuEnEuros.multiply(taxaDesti);
        log.info("Preu final en {}: {}", divisa, preuFinalSenseArrodonir);

        return arrodonir(preuFinalSenseArrodonir);
    }

    public BigDecimal convertir(BigDecimal quantitat, Divisa origen, Divisa desti) {
        if (quantitat == null || quantitat.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        if (origen == desti) {
            return quantitat;
        }

        BigDecimal taxaOrigen = serveiCanviTaxa.obtenirTaxa(origen);
        BigDecimal taxaDesti = serveiCanviTaxa.obtenirTaxa(desti);

        BigDecimal quantitatEnEuros = quantitat.divide(taxaOrigen, 6, RoundingMode.HALF_UP);
        BigDecimal quantitatFinal = quantitatEnEuros.multiply(taxaDesti);

        return arrodonir(quantitatFinal);
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    private void validarDivisa(Divisa divisa) {
        if (divisa == null) {
            throw new DivisaNoValidaException("Has de seleccionar una divisa");
        }
    }
}
