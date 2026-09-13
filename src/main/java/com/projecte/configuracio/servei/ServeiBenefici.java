package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.configuracio.servei.dtos.BeneficiDTO;
import com.projecte.configuracio.servei.excepcions.cli.ClientNulException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ServeiBenefici {
    private final ServeiPreu serveiPreu;

    @Value("${muixench.cost.hora-base:5.30}")
    private BigDecimal costHoraBase;

    public ServeiBenefici(ServeiPreu serveiPreu) {
        this.serveiPreu = serveiPreu;
    }

    public BeneficiDTO calcularBeneficiProjecte(Client client) {
        validarClient(client);

        BigDecimal ingressosBruts = client.obtenirPreuRellevant();
        BigDecimal costosOperatius = calcularCostosOperatius(client);
        BigDecimal comissions = calcularComissions(client, ingressosBruts);
        BigDecimal impostos = calcularImpostos(client, ingressosBruts);

        BigDecimal beneficiNet = ingressosBruts.subtract(costosOperatius).subtract(comissions).subtract(impostos);

        return new BeneficiDTO(
                arrodonir(ingressosBruts),
                arrodonir(costosOperatius),
                arrodonir(comissions),
                arrodonir(impostos),
                arrodonir(beneficiNet)
        );
    }

    private BigDecimal calcularCostosOperatius(Client client) {
        if (!client.getContacte().isTreballPerHores()) {
            return BigDecimal.ZERO;
        }

        int hores = client.getNumHoresTreballades();
        return costHoraBase.multiply(BigDecimal.valueOf(hores));
    }

    private BigDecimal calcularComissions(Client client, BigDecimal ingressos) {
        BigDecimal taxaComissio = client.getContacte().getComissio();
        return ingressos.multiply(taxaComissio);
    }

    private BigDecimal calcularImpostos(Client client, BigDecimal ingressos) {
        if (client.getPais() == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal taxaIva = client.getPais().getIva();
        return ingressos.multiply(taxaIva);
    }

    private void validarClient(Client client) {
        if (client == null) {
            throw new ClientNulException("El client no pot ser nul per a calcular els beneficis");
        }

        if (client.getContacte() == null) {
            throw new ClientNulException("El client ha de tenir una plataforma assignada");
        }
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        if (valor == null) {
            return BigDecimal.ZERO;
        }

        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
