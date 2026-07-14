package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Client;
import com.projecte.classes.recordatoris.Recordatori;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ServeiRecordatoris {
    private final ServeiClient serveiClient;

    public ServeiRecordatoris() {
        serveiClient = new ServeiClient();
    }

    public List<Recordatori> obtenirRecordatoris(int diesAvis) {
        List<Recordatori> recordatoris = new ArrayList<>();
        List<Client> clients = serveiClient.obtenirTots();

        for (Client client : clients) {
            if (client.getEstat().estaFinalitzada()) {
                continue;
            }

            Recordatori recordatori = new Recordatori(client);

            if (recordatori.necessitaRecordatori(diesAvis)) {
                recordatoris.add(recordatori);
            }
        }
        recordatoris.sort(comparadorPrioritat());

        return recordatoris;
    }

    public List<Recordatori> obtenirRecordatoris() {
        return obtenirRecordatoris(3);
    }

    public List<Recordatori> obtenirUrgents() {
        List<Recordatori> urgents = new ArrayList<>();

        return obtenirRecordatoris().stream().filter(Recordatori::esCritic).toList();
    }

    public boolean hiHaRecordatoris() {
        return !obtenirRecordatoris().isEmpty();
    }

    public int comptarRecordatoris() {
        return obtenirRecordatoris().size();
    }

    private Comparator<Recordatori> comparadorPrioritat() {
        return new Comparator<Recordatori>() {
            @Override
            public int compare(Recordatori r1, Recordatori r2) {
                int resultat = Integer.compare(r1.getPrioritat().ordre(), r2.getPrioritat().ordre());

                if (resultat != 0) {
                    return resultat;
                }
                return Long.compare(r1.getDiesRestants(), r2.getDiesRestants());
            }
        };
    }
}
