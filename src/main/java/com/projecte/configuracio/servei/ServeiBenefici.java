package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.configuracio.servei.excepcions.cli.ClientNulException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ServeiBenefici {
    private final ServeiPreu serveiPreu;
    private static final BigDecimal COST_HORA = new BigDecimal("5.30");

    public ServeiBenefici(ServeiPreu serveiPreu) {
        this.serveiPreu = serveiPreu;
    }

    //Funcionalitats de calcularBenefici (S'usaran en un futur amb dit mètode)
    public BigDecimal calcularCost(Client client) {
        validarClient(client);

        if (!serveiPreu.treballaPerHores(client)) {
            return BigDecimal.ZERO;
        }

        return arrodonir(COST_HORA.multiply(BigDecimal.valueOf(client.getNumHoresTreballades())));
    }

    public BigDecimal calcularImpostos(Client client) {
        validarClient(client);

        BigDecimal preu = serveiPreu.calcularPreu(client);

        return arrodonir(preu.multiply(client.getPais().getIva()));
    }

    public BigDecimal calcularDespeses(Client client) {
        validarClient(client);

        BigDecimal preu = serveiPreu.calcularPreu(client);
        return arrodonir(preu.multiply(client.getContacte().getComissio()));
    }

    //Funcionalitat encara no implementada.
    //S'usarà en la interfície en un futur per calcular estadístiques i informes econòmics.
    public BigDecimal calcularBenefici(Client client) {
        validarClient(client);

        BigDecimal ingressos = serveiPreu.calcularPreu(client);
        BigDecimal cost = calcularCost(client);
        BigDecimal impostos = calcularImpostos(client);
        BigDecimal despeses = calcularDespeses(client);

        BigDecimal benefici = ingressos.subtract(cost).subtract(impostos).subtract(despeses);

        return arrodonir(benefici);
    }

    private void validarClient(Client client) {
        if (client == null) {
            throw new ClientNulException("El client no pot ser nul");
        }
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
