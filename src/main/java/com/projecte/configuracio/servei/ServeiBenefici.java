package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.configuracio.servei.dtos.BeneficiDTO;
import com.projecte.configuracio.servei.excepcions.cli.ClientNulException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@Slf4j
public class ServeiBenefici {
    private final ServeiPreu serveiPreu;

    @Value("${muixench.cost.hora-base:5.30}")
    private BigDecimal costHoraBase;

    public ServeiBenefici(ServeiPreu serveiPreu) {
        this.serveiPreu = serveiPreu;
    }

    public void aplicarBeneficisAlClient(Client client) {
        System.out.println("DEBUG: Iniciant càlcul per a: " + client.getNomClient());
        System.out.println("DEBUG: Preu rellevant: " + client.obtenirPreuRellevant());
        System.out.println("DEBUG: País seleccionat: " + client.getPais());
        System.out.println("DEBUG: Plataforma seleccionada: " + client.getContacte());

        if (client.getPais() != null) {
            System.out.println("DEBUG: Valor de l'IVA a l'Enum: " + client.getPais().getIva());
        }

        if (client.getContacte() != null) {
            System.out.println("DEBUG: Valor de la comissió a l'Enum: " + client.getContacte().getComissio());
        }

        BeneficiDTO beneficis = calcularBeneficiProjecte(client);

        client.setBaseImposable(beneficis.ingressosBruts());
        client.setComissioImport(beneficis.comissionsPlataforma());
        client.setBeneficiBrut(beneficis.beneficiBrut());
        client.setIvaImport(beneficis.ivaImport());
        client.setBeneficiNet(beneficis.beneficiNet());

        log.debug("Beneficis aplicats a {}: Brut={}, Comissió={}, Benefici brut={}, IVA={}, Net={}",
                client.getNomClient(), client.getBaseImposable(), client.getComissioImport(),
                client.getBeneficiBrut(), client.getIvaImport(), client.getBeneficiNet());
    }

    public BeneficiDTO calcularBeneficiProjecte(Client client) {
        validarClient(client);

        BigDecimal ingressosBruts = client.obtenirPreuRellevant();
        if (ingressosBruts == null) ingressosBruts = BigDecimal.ZERO;

        BigDecimal comissions = calcularComissions(client, ingressosBruts);
        BigDecimal beneficiBrut = ingressosBruts.subtract(comissions);
        BigDecimal impostos = calcularImpostos(client, ingressosBruts);
        BigDecimal beneficiNet = beneficiBrut.subtract(impostos);

        return new BeneficiDTO(
                arrodonir(ingressosBruts),
                arrodonir(comissions),
                arrodonir(beneficiBrut),
                arrodonir(impostos),
                arrodonir(beneficiNet)
        );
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
