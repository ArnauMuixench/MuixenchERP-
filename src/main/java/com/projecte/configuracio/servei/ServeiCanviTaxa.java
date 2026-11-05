package com.projecte.configuracio.servei;

import com.projecte.classes.TaxaCanvi;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.configuracio.divises.ConfiguracioDivises;
import com.projecte.configuracio.repositoris.TaxaCanviRepository;

import com.projecte.configuracio.servei.dtos.EstatDivisesDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
public class ServeiCanviTaxa {
    private final TaxaCanviRepository taxaCanviRepository;
    private final ServeiDivisesExternes serveiDivisesExternes;
    private final ConfiguracioDivises configuracio;

    public ServeiCanviTaxa(TaxaCanviRepository taxaCanviRepository,
                           ServeiDivisesExternes serveiDivisesExternes,
                           ConfiguracioDivises configuracio) {
        this.taxaCanviRepository = taxaCanviRepository;
        this.serveiDivisesExternes = serveiDivisesExternes;
        this.configuracio = configuracio;
    }

    public BigDecimal obtenirTaxa(Divisa divisa) {
        Optional<TaxaCanvi> taxaBD = obtenirTaxaRecentDeBD(divisa);

        if (taxaBD.isPresent()) {
            return taxaBD.get().getTaxaCanvi();
        }

        log.info("No hi ha taxes recents a la base de dades per a {}. Actualizant...", divisa);
        boolean actualitzacioExitosa = actualitzarTaxes();

        if (actualitzacioExitosa) {
            return obtenirTaxaRecentDeBD(divisa).map(TaxaCanvi::getTaxaCanvi).orElse(BigDecimal.ONE);
        }

        log.error("CRÍTIC: No s'ha pogut obtenir la taxa per a {} ni de la base de dades ni de les APIs. S'utilitzarà 1.0 com a valor neutre de seguretat", divisa);
        return BigDecimal.ONE;
    }

    @Transactional
    public boolean actualitzarTaxes() {
        log.info("Iniciant actualització de taxes de canvi...");

        Map<Divisa, BigDecimal> taxesNoves = serveiDivisesExternes.obtenirTaxesExternes();

        if (taxesNoves.isEmpty()) {
            log.error("No s'han pogut obtenir les taxes de l'API externa. Es mantenen les anteriors");
            return false;
        }

        LocalDateTime ara = LocalDateTime.now();
        int actualitzades = 0;
        int noves = 0;

        for (Map.Entry<Divisa, BigDecimal> entrada : taxesNoves.entrySet()) {
            Divisa divisa = entrada.getKey();
            BigDecimal taxa = entrada.getValue();

            Optional<TaxaCanvi> existent = taxaCanviRepository.findFirstByDivisaOrderByDataActualitzacioDesc(divisa);

            if (existent.isPresent()) {
                TaxaCanvi taxaCanvi = existent.get();
                taxaCanvi.setTaxaCanvi(taxa);
                taxaCanvi.setDataActualitzacio(ara);
                taxaCanviRepository.save(taxaCanvi);
                actualitzades++;
            } else {
                TaxaCanvi novaTaxa = new TaxaCanvi(divisa, taxa, ara);
                taxaCanviRepository.save(novaTaxa);
                noves++;
            }
        }

        log.info("Actualització completada. {} actualitzades {} de noves", actualitzades, noves);
        return true;
    }

    private Optional<TaxaCanvi> obtenirTaxaRecentDeBD(Divisa divisa) {
        Optional<TaxaCanvi> ultimaTaxa = taxaCanviRepository.findFirstByDivisaOrderByDataActualitzacioDesc(divisa);

        if (ultimaTaxa.isEmpty()) {
            return Optional.empty();
        }

        LocalDateTime faQuant = LocalDateTime.now().minusHours(configuracio.getIntervalHores());

        if (ultimaTaxa.get().getDataActualitzacio().isAfter(faQuant)) {
            return ultimaTaxa;
        }

        log.debug("La taxa de la base de dades per a {} és massa vella ({}). Cal actualitzar.",
                divisa, ultimaTaxa.get().getDataActualitzacio());

        return Optional.empty();
    }

    public EstatDivisesDTO obtenirEstatActual() {
        Optional<TaxaCanvi> ultimaTaxa = taxaCanviRepository.findFirstByDivisaOrderByDataActualitzacioDesc(Divisa.EURO);

        if (ultimaTaxa.isEmpty()) {
            return new EstatDivisesDTO(false, "Mode offline", "No hi ha taxes desades. S'estan fent servir les taxes estàtiques de l'aplicació");
        }

        LocalDateTime faQuant = LocalDateTime.now().minusHours(configuracio.getIntervalHores());
        boolean esRecent = ultimaTaxa.get().getDataActualitzacio().isAfter(faQuant);

        if (esRecent) {
            long minuts = Duration.between(ultimaTaxa.get().getDataActualitzacio(), LocalDateTime.now()).toMinutes();

            String text = minuts < 60 ? "Actualitzat fa " + minuts + " min": "Actualitzat fa " + (minuts / 60) + "h";

            return new EstatDivisesDTO(true, text, "Taxes obtingudes de FreeCurrencyAPI");
        } else {
            return new EstatDivisesDTO(false, "Taxes desactualitzades", "No s'ha pogut connectar amb l'API recentment. S'estan fent servir les últimes dades desdes o les estàtiques");
        }
    }

    public String forçarActualitzacioManual() {
        log.info("Actualització manual de taxes sol·licitades per l'usuari");
        boolean exit = actualitzarTaxes();

        if (exit) {
            return "Taxes actualitzades correctament des de l'API";
        } else {
            return "Error: No s'ha pogut connectar amb l'API. S'han mantingut les últimes dades desades o les estàtiques";
        }
    }
}
