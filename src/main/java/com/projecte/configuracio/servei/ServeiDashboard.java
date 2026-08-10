package com.projecte.configuracio.servei;

import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.configuracio.repositoris.ClientRepository;
import com.projecte.configuracio.servei.dtos.DashboardDTO;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class ServeiDashboard {
    private final ClientRepository clientRepository;
    private final ServeiRecordatoris serveiRecordatoris;
    private final ServeiClient serveiClient;

    public ServeiDashboard(ClientRepository clientRepository, ServeiRecordatoris serveiRecordatoris, ServeiClient serveiClient) {
        this.clientRepository = clientRepository;
        this.serveiRecordatoris = serveiRecordatoris;
        this.serveiClient = serveiClient;
    }

    private void carregarResumClients(DashboardDTO dashboard) {
        dashboard.setTotalClients(clientRepository.count());
        dashboard.setClientsPendents(clientRepository.countByEstat(EstatComanda.PENDENT));
        dashboard.setClientsEntregats(clientRepository.countByEstat(EstatComanda.ENTREGADA));
        dashboard.setClientsCancelats(clientRepository.countByEstat(EstatComanda.CANCELADA));
    }

    //Implementació a la versió 1.3
    private void carregarBeneficis(DashboardDTO dashboard) {

    }

    private void carregarRecordatoris(DashboardDTO dashboard) {
        dashboard.setRecordatorisUrgents(serveiRecordatoris.obtenirUrgents());
        dashboard.setTotalRecordatoris(serveiRecordatoris.comptarRecordatoris());
        dashboard.setRecordatorisPendents(serveiRecordatoris.quantitatPendents());
    }

    private void carregarEntregues(DashboardDTO dashboard) {
        dashboard.setEntreguesAvui(serveiClient.comptarEntreguesAvui());
        dashboard.setEntreguesSetmana(serveiClient.comptarEntreguesSetmana());
        dashboard.setProperesEntregues(serveiClient.obtenirProperesEntregues());
    }

    private void carrregarComandesEndarrerides(DashboardDTO dashboard) {
        dashboard.setComandesEndarrerides(
                serveiClient.comptarEntreguesEndarrerides()
        );
    }

    public DashboardDTO carregarDashboard() {
        DashboardDTO dto = DashboardDTO.builder().build();

        carregarResumClients(dto);
        carregarBeneficis(dto);
        carregarEntregues(dto);
        carregarRecordatoris(dto);
        carrregarComandesEndarrerides(dto);

        return dto;
    }
}
