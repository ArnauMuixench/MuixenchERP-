package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.configuracio.divises.ConfiguracioDivises;
import com.projecte.configuracio.servei.dtos.ExchangeRateResponse;
import com.projecte.configuracio.servei.dtos.FreeCurrencyResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ServeiDivisesExternes {
    private final ConfiguracioDivises configuracio;
    private final RestTemplate plantilla;

    @Value("${muixench-erp.divises.freecurrency-api-key:TEST}")
    private String apiKey;

    public ServeiDivisesExternes(ConfiguracioDivises configuracio, RestTemplate plantilla) {
        this.configuracio = configuracio;
        this.plantilla = plantilla;
    }

    public Map<Divisa, BigDecimal> obtenirTaxesExternes() {
        Map<Divisa, BigDecimal> taxes = new EnumMap<>(Divisa.class);
        String clau = configuracio.getApiKey();

        boolean clauValida = clau != null && !clau.isBlank() &&
                !clau.equals("LA_TEVA_CLAU_DE_FREECURRENCYAPI") &&
                !clau.equals("TEST");

        if (clauValida) {
            try {
                String url = "https://api.freecurrencyapi.com/v1/latest?apikey={apiKey}&base_currency={baseCurrency}";
                HttpHeaders capçals = new HttpHeaders();
                capçals.set("User-Agent", "Mozilla/5.0");
                capçals.set("Accept", "application/json");
                HttpEntity<Void> solicitud = new HttpEntity<>(capçals);

                ResponseEntity<FreeCurrencyResponse> resposta = plantilla.exchange(
                        url, HttpMethod.GET, solicitud, FreeCurrencyResponse.class, clau, configuracio.getDivisaBase()
                );

                if (resposta.getBody() != null && resposta.getBody().getData() != null) {
                    Map<String, Double> dadesApi = resposta.getBody().getData();
                    taxes.put(Divisa.EURO, BigDecimal.ONE);
                    for (Divisa divisa : Divisa.values()) {
                        if (divisa == Divisa.EURO) continue;
                        Double taxaApi = dadesApi.get(divisa.name());
                        if (taxaApi != null) {
                            taxes.put(divisa, BigDecimal.valueOf(taxaApi).setScale(6, RoundingMode.HALF_UP));
                        }
                    }
                    log.info("ÈXIT! Taxes obtingudes de FreeCurrencyAPI. Total: {}", taxes.size());
                }
            } catch (Exception ex) {
                log.warn("Error amb FreeCurrencyAPI: {}. Es provarà l'alternativa...", ex.getMessage());
            }
        } else {
            log.info("Clau API no configurada o és la de prova. Saltant directament a l'API alternativa gratuïta...");
        }

        List<Divisa> divisesFaltants = Arrays.stream(Divisa.values())
                .filter(d -> !taxes.containsKey(d))
                .toList();

        if (!divisesFaltants.isEmpty()) {
            log.info("Falten {} divises. Consultant ExchangeRate-API (gratuïta)...", divisesFaltants.size());
            try {
                String urlAlternativa = "https://api.exchangerate-api.com/v4/latest/EUR";
                ResponseEntity<ExchangeRateResponse> respostaAlt = plantilla.exchange(
                        urlAlternativa, HttpMethod.GET, null, ExchangeRateResponse.class
                );

                if (respostaAlt.getBody() != null && respostaAlt.getBody().getRates() != null) {
                    Map<String, Double> rates = respostaAlt.getBody().getRates();
                    int afegides = 0;

                    for (Map.Entry<String, Double> entrada : rates.entrySet()) {
                        try {
                            Divisa divisa = Divisa.valueOf(entrada.getKey());
                            if (!taxes.containsKey(divisa)) {
                                taxes.put(divisa, BigDecimal.valueOf(entrada.getValue()).setScale(6, RoundingMode.HALF_UP));
                                afegides++;
                            }
                        } catch (IllegalArgumentException e) {

                        }
                    }
                    log.info("✅ {} divises obtingudes de l'API alternativa.", afegides);
                }
            } catch (Exception e) {
                log.error("Error també amb ExchangeRate-API: {}", e.getMessage());
            }
        }

        log.info("Procés de consulta extern finalitzat. {} divises obtingudes en total.", taxes.size());

        return taxes;
    }
}