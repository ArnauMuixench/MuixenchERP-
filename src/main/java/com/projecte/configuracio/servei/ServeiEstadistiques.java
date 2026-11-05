package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.configuracio.repositoris.ClientRepository;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
import org.apache.poi.poifs.crypt.EncryptionInfo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class ServeiEstadistiques {
    private final ClientRepository clientRepository;
    private final ServeiCanviTaxa serveiCanviTaxa;

    public ServeiEstadistiques(ClientRepository clientRepository, ServeiCanviTaxa serveiCanviTaxa) {
        this.clientRepository = clientRepository;
        this.serveiCanviTaxa = serveiCanviTaxa;
    }

    public EstadistiquesDTO obtenirResum() {
        LocalDate avui = LocalDate.now();
        LocalDate iniciMes = avui.withDayOfMonth(1);
        LocalDate fiMes = avui.withDayOfMonth(avui.lengthOfMonth());

        long comandesPendents = clientRepository.countByEstat(EstatComanda.PENDENT);
        long comandesEntregades = clientRepository.countByEstat(EstatComanda.ENTREGADA);
        long comandesCancelades = clientRepository.countByEstat(EstatComanda.CANCELADA);
        long totalClients = comandesPendents + comandesEntregades + comandesCancelades;

        List<Object[]> resultats = clientRepository.sumarIngressosAgrupatsPerDivisa();
        Map<Divisa, BigDecimal> ingressosPerDivisa = new EnumMap<>(Divisa.class);
        BigDecimal totalGlobalEuros = BigDecimal.ZERO;

        for (Object[] fila : resultats) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal totalEnAquestaDivisa = (BigDecimal) fila[1];

            if (divisa != null && totalEnAquestaDivisa.compareTo(BigDecimal.ZERO) > 0) {
                ingressosPerDivisa.put(divisa, totalEnAquestaDivisa);

                BigDecimal taxa = serveiCanviTaxa.obtenirTaxa(divisa);
                BigDecimal totalConvertitAEuros = totalEnAquestaDivisa.divide(taxa, 2, RoundingMode.HALF_UP);

                totalGlobalEuros = totalGlobalEuros.add(totalConvertitAEuros);
            }
        }

        Map<Pais, Long> clientsPerPais = new EnumMap<>(Pais.class);
        List<Object[]> resultatsPais = clientRepository.comptarClientsPerPais();

        for (Object[] fila : resultatsPais) {
            Pais pais = (Pais) fila[0];
            Long quantitat = (Long) fila[1];

            if (pais != null) {
                clientsPerPais.put(pais, quantitat);
            }
        }

        Map<PlataformaContacte, Long> clientsPerPlataforma = new EnumMap<>(PlataformaContacte.class);
        List<Object[]> resultatsPlataforma = clientRepository.comptarClientsPerPlataforma();

        for (Object[] fila : resultatsPlataforma) {
            PlataformaContacte plataforma = (PlataformaContacte) fila[0];
            Long quantitat = (Long) fila[1];

            if (plataforma != null) {
                clientsPerPlataforma.put(plataforma, quantitat);
            }
        }

        Integer hores = clientRepository.sumarHoresTotals();
        Long projectesMes = clientRepository.comptarProjectesEntreDates(iniciMes, fiMes);

        Map<Divisa, BigDecimal> brutPerDivisa = new EnumMap<>(Divisa.class);
        Map<Divisa, BigDecimal> impostosPerDivisa = new EnumMap<>(Divisa.class);
        Map<Divisa, BigDecimal> netPerDivisa = new EnumMap<>(Divisa.class);

        BigDecimal brutTotalEuros = BigDecimal.ZERO;
        BigDecimal impostosTotalEuros = BigDecimal.ZERO;
        BigDecimal netTotalEuros = BigDecimal.ZERO;

        for (Object[] fila : clientRepository.sumarBeneficiBrutPerDivisa()) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal valor = (BigDecimal) fila[1];
            brutPerDivisa.put(divisa, valor);
            brutTotalEuros = brutTotalEuros.add(valor.divide(serveiCanviTaxa.obtenirTaxa(divisa), 2, RoundingMode.HALF_UP));
        }

        for (Object[] fila : clientRepository.sumarImpostosPerDivisa()) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal valor = (BigDecimal) fila[1];
            impostosPerDivisa.put(divisa, valor);
            impostosTotalEuros = impostosTotalEuros.add(valor.divide(serveiCanviTaxa.obtenirTaxa(divisa), 2, RoundingMode.HALF_UP));
        }

        for (Object[] fila : clientRepository.sumarBeneficiNetPerDivisa()) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal valor = (BigDecimal) fila[1];
            netPerDivisa.put(divisa, valor);
            netTotalEuros = netTotalEuros.add(valor.divide(serveiCanviTaxa.obtenirTaxa(divisa), 2, RoundingMode.HALF_UP));
        }

        Map<Divisa, BigDecimal> comissionsPerDivisa = new EnumMap<>(Divisa.class);
        BigDecimal comissionsTotalEuros = BigDecimal.ZERO;

        for (Object[] fila : clientRepository.sumarComissionsPerDivisa()) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal valor = (BigDecimal) fila[1];
            comissionsPerDivisa.put(divisa, valor);
            comissionsTotalEuros = comissionsTotalEuros.add(valor.divide(serveiCanviTaxa.obtenirTaxa(divisa), 2, RoundingMode.HALF_UP));
        }

        return EstadistiquesDTO.builder()
                .totalClients(totalClients)
                .projectesAquestMes(projectesMes)
                .horesTotals(hores)
                .comandesPendents(comandesPendents)
                .comandesEntregades(comandesEntregades)
                .comandesCancelades(comandesCancelades)
                .ingressosPerDivisa(ingressosPerDivisa)
                .ingressosTotalsEuros(totalGlobalEuros)
                .clientsPerPais(clientsPerPais)
                .clientsPerPlataforma(clientsPerPlataforma)
                .beneficiBrutPerDivisa(brutPerDivisa)
                .impostosPerDivisa(impostosPerDivisa)
                .beneficiNetPerDivisa(netPerDivisa)
                .beneficiBrutTotalEuros(brutTotalEuros)
                .impostosTotalEuros(impostosTotalEuros)
                .beneficiNetTotalEuros(netTotalEuros)
                .comissionsPerDivisa(comissionsPerDivisa)
                .totalComissionsEuros(comissionsTotalEuros)
                .build();
    }
}
