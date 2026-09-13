package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.Client;
import com.projecte.configuracio.servei.excepcions.cli.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

@Service
public class ServeiPreu {

    @Value("${muixench-erp.preu-hora-base-euros:10.52}")
    private BigDecimal preuHoraEuro;

    //=====================================================================
    // 1. PREU PER HORA
    // =====================================================================

    /**
     * Retorna el preu per hora en la divisa especificada.
     * Exemple: si el preu base és 10.52 € i la divisa és USD, retorna 12.31 $
     */
    public BigDecimal obtenirPreuPerHora(Divisa divisa) {
        validarDivisa(divisa);
        return arrodonir(preuHoraEuro.multiply(divisa.getTaxaCanviEuro()));
    }

    // =====================================================================
    // 2. PREU TOTAL D'HORES
    // =====================================================================

    /**
     * Calcula el preu total per hores treballades en una divisa concreta.
     * Exemple: 10 hores × 12.31 $/h = 123.10 $
     */
    public BigDecimal calcularPreuTotalHores(int hores, Divisa divisa) {
        validarHores(hores);
        return arrodonir(obtenirPreuPerHora(divisa).multiply(BigDecimal.valueOf(hores)));
    }

    // =====================================================================
    // 3. CONVERSIONS ENTRE DIVISES
    // =====================================================================

    /**
     * Converteix una quantitat d'una divisa origen a una divisa destí.
     * Exemple: convertir 100 € a USD → 117 $
     */
    public BigDecimal convertir(BigDecimal quantitat, Divisa origen, Divisa desti) {
        validarQuantitat(quantitat);
        validarDivisa(origen);
        validarDivisa(desti);

        BigDecimal euros = convertirAEuros(quantitat, origen);
        return convertirDesDeEuros(euros, desti);
    }

    /**
     * Converteix una quantitat a TOTES les divises disponibles.
     * Retorna un Map on la clau és la divisa i el valor és la quantitat convertida.
     */
    public Map<Divisa, BigDecimal> ferConversions(BigDecimal quantitat, Divisa origen) {
        validarQuantitat(quantitat);
        validarDivisa(origen);

        Map<Divisa, BigDecimal> conversions = new EnumMap<>(Divisa.class);
        for (Divisa d : Divisa.values()) {
            conversions.put(d, convertir(quantitat, origen, d));
        }
        return conversions;
    }

    // =====================================================================
    // 4. CONVERSIONS PER A UN CLIENT (SENSE MODIFICAR L'ENTITAT)
    // =====================================================================

    /**
     * Calcula les conversions de divisa per a un client, utilitzant el seu preu rellevant.
     *
     * IMPORTANT: Aquest mètode NO modifica l'entitat. Només calcula i retorna les conversions.
     *
     * Exemple:
     * - Si és Upwork amb 10 hores → converteix el preuTotalHores
     * - Si és Fiverr amb preu 150 € → converteix el preuIntroduit
     */
    public Map<Divisa, BigDecimal> calcularConversionsPerClient(Client client) {
        validarDadesClient(client);

        BigDecimal preuRellevant = client.obtenirPreuRellevant();
        Divisa divisa = client.getDivisa();

        if (preuRellevant == null || preuRellevant.signum() == 0) {
            return Map.of(); // Retorna un map buit si no hi ha preu
        }

        return ferConversions(preuRellevant, divisa);
    }

    // =====================================================================
    // 5. MÈTODES AUXILIARS PRIVATS
    // =====================================================================

    private BigDecimal convertirAEuros(BigDecimal quantitat, Divisa origen) {
        return quantitat.divide(origen.getTaxaCanviEuro(), 6, RoundingMode.HALF_UP);
    }

    private BigDecimal convertirDesDeEuros(BigDecimal quantitat, Divisa desti) {
        return arrodonir(quantitat.multiply(desti.getTaxaCanviEuro()));
    }

    private BigDecimal arrodonir(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    // =====================================================================
    // 6. VALIDACIONS
    // =====================================================================

    private void validarDadesClient(Client client) {
        if (client == null) {
            throw new ClientNulException("El client no pot ser nul");
        }
        if (client.getContacte() == null) {
            throw new PlataformaNulaException("El client no té plataforma assignada");
        }
        if (client.getDivisa() == null) {
            throw new DivisaNoValidaException("El client no té divisa assignada");
        }
    }

    private void validarDivisa(Divisa divisa) {
        if (divisa == null) {
            throw new DivisaNoValidaException("Has de seleccionar una divisa");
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

    public record ResultatCalculPreu(BigDecimal preuTotal, BigDecimal preuHoraAplicat) {

    }

    public ResultatCalculPreu calcularPreuUpwork(int hores, Divisa divisa) {
        validarHores(hores);
        validarDivisa(divisa);

        BigDecimal preuHoraDivisa = obtenirPreuPerHora(divisa);
        BigDecimal preuTotal = calcularPreuTotalHores(hores, divisa);

        return new ResultatCalculPreu(preuTotal, preuHoraDivisa);
    }
}
