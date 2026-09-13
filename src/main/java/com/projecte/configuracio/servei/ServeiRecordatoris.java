package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.repositoris.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ServeiRecordatoris {
    private final ClientRepository clientRepository;

    private static final int DIES_AVIS = 3;
    private static final Comparator<Recordatori> COMPARADOR =
            Comparator.comparingInt((Recordatori r) -> r.getPrioritat().getOrdre())
                    .thenComparingLong(Recordatori::getDiesRestants);

    public ServeiRecordatoris(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Recordatori> obtenirRecordatoris(int diesAvis) {
        LocalDate dataLimit = LocalDate.now().plusDays(diesAvis);
        List<Client> clients = clientRepository.trobarEntreguesProperes(dataLimit);

        return clients.stream().map(Recordatori::new)
                .sorted(COMPARADOR)
                .toList();
    }

    public List<Recordatori> obtenirRecordatoris() {
        return obtenirRecordatoris(DIES_AVIS);
    }

    public List<Recordatori> obtenirUrgents() {

        return obtenirRecordatoris().stream().filter(Recordatori::esCritic).toList();
    }

    public boolean hiHaRecordatoris() {
        return !obtenirRecordatoris().isEmpty();
    }

    public int quantitatPendents() {
        return comptarRecordatoris();
    }

    public int comptarRecordatoris() {
        return obtenirRecordatoris().size();
    }
}
