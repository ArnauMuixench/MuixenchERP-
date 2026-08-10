package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.recordatoris.Recordatori;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ServeiRecordatoris {
    private final ServeiClient serveiClient;

    private static final int DIES_AVIS = 3;
    private static final Comparator<Recordatori> COMPARADOR =
            Comparator.comparingInt((Recordatori r) -> r.getPrioritat().getOrdre())
                    .thenComparingLong(Recordatori::getDiesRestants);

    public ServeiRecordatoris(ServeiClient serveiClient) {
        this.serveiClient = serveiClient;
    }

    public List<Recordatori> obtenirRecordatoris(int diesAvis) {
        List<Recordatori> recordatoris = new ArrayList<>();
        List<Client> clients = serveiClient.obtenirTots();

        for (Client client : clients) {
            if (!necessitaRecordatori(client, diesAvis)) {
                continue;
            }

            recordatoris.add(new Recordatori(client));
        }
        recordatoris.sort(COMPARADOR);

        return recordatoris;
    }

    private boolean necessitaRecordatori(Client client, int diesAvis) {
        if (client.getEstat().estaFinalitzada()) {
            return false;
        }

        return new Recordatori(client).necessitaRecordatori(diesAvis);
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
