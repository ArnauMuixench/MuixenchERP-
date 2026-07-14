package com.projecte.configuracio.daos.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.configuracio.daos.servei.excepcions.cli.DivisaNoValidaException;
import com.projecte.configuracio.daos.servei.excepcions.cli.NumHoresNoValidException;
import com.projecte.configuracio.daos.servei.excepcions.cli.PlataformaNulaException;
import com.projecte.configuracio.daos.servei.excepcions.cli.QuantitatInvalidaException;
import com.projecte.configuracio.daos.servei.excepcions.usu.UsuariNulException;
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

        return arrodonir(PREU_HORA_EURO.multiply(divisa.getTaxaEuro()));

    }

    public BigDecimal calcularPreuTotalHores(int hores, Divisa div) {
        validarHores(hores);

        return arrodonir(obtenirPreuPerHora(div).multiply(BigDecimal.valueOf(hores)));
    }

    public BigDecimal convertir(BigDecimal quantitat, Divisa origen, Divisa desti) {
        validarQuantitat(quantitat);
        validarDivisa(origen);
        validarDivisa(desti);

        BigDecimal valorEuro = quantitat.divide(origen.getTaxaEuro(), 6, RoundingMode.HALF_UP);
        BigDecimal resultat = valorEuro.multiply(desti.getTaxaEuro());

        return arrodonir(resultat);
    }

    public BigDecimal calcularPreu(Client client) {
        validarClient(client);

        if (treballaPerHores(client)) {
            return calcularPreuTotalHores(
                    client.getNumHoresTreballades(),
                    client.getDivisa()
            );
        }

        return client.getPreuIntroduit();
    }

    public Map<Divisa, BigDecimal> ferConversions(BigDecimal quantitat, Divisa origen) {
        validarQuantitat(quantitat);
        validarDivisa(origen);

        Map<Divisa, BigDecimal> conversions = new EnumMap<>(Divisa.class);

        conversions.put(Divisa.EURO, convertir(quantitat, origen, Divisa.EURO));
        conversions.put(Divisa.USD, convertir(quantitat, origen, Divisa.USD));
        conversions.put(Divisa.MXN, convertir(quantitat, origen, Divisa.MXN));


        return conversions;
    }

    public Map<Divisa, BigDecimal> ferConversions(Client client) {
        validarClient(client);

        return ferConversions(calcularPreu(client), client.getDivisa());
    }

    public boolean treballaPerHores(Client client) {
        validarClient(client);

        return client.getContacte().treballPerHores();
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    private void validarClient(Client client) {
        if (client == null) {
            throw new UsuariNulException("El client no pot ser nul");
        }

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
    }

    private void validarHores(int hores) {
        if (hores < 0) {
            throw new NumHoresNoValidException("El número d'hores treballades no pot ser negatiu");
        }
    }
}
