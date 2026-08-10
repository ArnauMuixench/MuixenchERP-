package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.servei.excepcions.cli.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

@Service
public class ServeiPreu {

    private static final BigDecimal PREU_HORA_EURO = new BigDecimal("10.52");

    public BigDecimal obtenirPreuPerHora(Divisa divisa) {
        validarDivisa(divisa);

        return arrodonir(PREU_HORA_EURO.multiply(divisa.getTaxaCanviEuro()));

    }

    public BigDecimal calcularPreuTotalHores(int hores, Divisa div) {
        validarHores(hores);

        return arrodonir(obtenirPreuPerHora(div).multiply(BigDecimal.valueOf(hores)));
    }

    public BigDecimal convertir(BigDecimal quantitat, Divisa origen, Divisa desti) {
        validarQuantitat(quantitat);
        validarDivisa(origen);
        validarDivisa(desti);

        BigDecimal euros = convertirAEuros(quantitat, origen);

        return convertirDesDeEuros(euros, desti);
    }

    private BigDecimal convertirAEuros(BigDecimal quantitat, Divisa origen) {
        return quantitat.divide(origen.getTaxaCanviEuro(), 6, RoundingMode.HALF_UP);
    }

    private BigDecimal convertirDesDeEuros(BigDecimal quantitat, Divisa desti) {
        return arrodonir(quantitat.multiply(desti.getTaxaCanviEuro()));
    }

    public BigDecimal calcularPreu(Client client) {
        validarDadesClient(client);

        if (treballaPerHores(client)) {
            BigDecimal preu =  calcularPreuTotalHores(
                    client.getNumHoresTreballades(),
                    client.getDivisa()
            );
            client.setPreuTotalHores(preu);

            return preu;
        }

        return client.getPreuIntroduit();
    }

    public Map<Divisa, BigDecimal> ferConversions(BigDecimal quantitat, Divisa origen) {
        validarQuantitat(quantitat);
        validarDivisa(origen);

        Map<Divisa, BigDecimal> conversions = new EnumMap<>(Divisa.class);

        for (Divisa d : Divisa.values()) {
            conversions.put(d, convertir(quantitat, origen, d));
        }

        return conversions;
    }

    public Map<Divisa, BigDecimal> ferConversions(Client client) {
        validarDadesClient(client);

        return ferConversions(calcularPreu(client), client.getDivisa());
    }

    public boolean treballaPerHores(Client client) {
        validarDadesClient(client);

        return client.getContacte().isTreballPerHores();
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    private void validarClient(Client client) {
        if (client == null) {
            throw new ClientNulException("El client no pot ser nul");
        }
    }

    private void validarDadesClient(Client client) {
        validarClient(client);
        validarPlataforma(client.getContacte());
        validarDivisa(client.getDivisa());
    }

    private void validarDivisa(Divisa divisa) {
        if (divisa == null) {
            throw new DivisaNoValidaException("Has de seleccionar una divisa");
        }
    }

    private void validarPlataforma(PlataformaContacte plataforma) {
        if (plataforma == null) {
            throw new PlataformaNulaException("Has de seleccionar una plataforma");
        }
    }

    private void validarQuantitat(BigDecimal quantitat) {
        if (quantitat == null) {
            throw new QuantitatInvalidaException("La quantitat no pot ser nul·la");
        }

        if (quantitat.compareTo(BigDecimal.ZERO) < 0) {
            throw new QuantitatInvalidaException("La quantitat no pot ser negativa");
        }
    }

    private void validarHores(int hores) {
        if (hores < 0) {
            throw new NumHoresNoValidException("El número d'hores treballades no pot ser negatiu");
        }
    }
}
