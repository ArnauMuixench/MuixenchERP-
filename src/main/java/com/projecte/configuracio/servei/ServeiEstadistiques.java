package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.configuracio.repositoris.ClientRepository;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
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

    public ServeiEstadistiques(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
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

        BigDecimal totalGlobalEuros = BigDecimal.ZERO;
        for (Object[] fila : resultats) {
            Divisa divisa = (Divisa) fila[0];
            BigDecimal totalEnAquestaDivisa = (BigDecimal) fila[1];

            if (divisa != null && totalEnAquestaDivisa.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal totalConvertitAEuros = totalEnAquestaDivisa
                        .divide(divisa.getTaxaCanviEuro(), 2, RoundingMode.HALF_UP);

                totalGlobalEuros = totalGlobalEuros.add(totalConvertitAEuros);
            }
        }

        BigDecimal totalGlobalUSD = totalGlobalEuros
                .multiply(Divisa.USD.getTaxaCanviEuro())
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalGlobalMXN = totalGlobalEuros
                .multiply(Divisa.MXN.getTaxaCanviEuro())
                .setScale(2, RoundingMode.HALF_UP);

        Integer hores = clientRepository.sumarHoresTotals();

        long projectesMes = clientRepository.comptarProjectesEntreDates(iniciMes, fiMes);

        long upwork = clientRepository.comptarPerPlataforma(PlataformaContacte.UPWORK);
        long fiverr = clientRepository.comptarPerPlataforma(PlataformaContacte.FIVERR);
        long wallapop = clientRepository.comptarPerPlataforma(PlataformaContacte.WALLAPOP);

        long espanya = clientRepository.comptarPerPais(Pais.ESPANYA);
        long eua = clientRepository.comptarPerPais(Pais.EUA);
        long mexic = clientRepository.comptarPerPais(Pais.MEXIC);

        Map<Pais, Long> clientsPerPais = new EnumMap<>(Pais.class);
        clientsPerPais.put(Pais.ESPANYA, espanya);
        clientsPerPais.put(Pais.EUA, eua);
        clientsPerPais.put(Pais.MEXIC, mexic);

        return EstadistiquesDTO.builder()
                .totalClients(totalClients)
                .projectesAquestMes(projectesMes)
                .horesTotals(hores)
                .clientsEspanya(espanya)
                .clientsEUA(eua)
                .clientsMexic(mexic)
                .comandesPendents(comandesPendents)
                .comandesEntregades(comandesEntregades)
                .comandesCancelades(comandesCancelades)
                .clientsUpwork(upwork)
                .clientsFiverr(fiverr)
                .clientsWallapop(wallapop)
                .ingressosTotalsEuros(totalGlobalEuros)
                .ingressosTotalsUSD(totalGlobalUSD)
                .ingressosTotalsMXN(totalGlobalMXN)
                .build();
    }
}
