package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.configuracio.servei.dtos.EstadistiquesDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class ServeiEstadistiques {
    private final ServeiClient serveiClient;

    public ServeiEstadistiques(ServeiClient serveiClient) {
        this.serveiClient = serveiClient;
    }

    public EstadistiquesDTO obtenirResum() {
        List<Client> clients = serveiClient.obtenirTots();

        EstadistiquesDTO resum = new EstadistiquesDTO();

        resum.setTotalClients(clients.size());
        resum.setProjectesAquestMes(comptarAquestMes(clients));
        resum.setHoresTotals(calcularHores(clients));

        resum.setClientsPerPais(comptarClientsPerPais(clients));

        resum.setComandesPendents(comptarPerEstat(clients, EstatComanda.PENDENT));
        resum.setComandesEntregades(comptarPerEstat(clients, EstatComanda.ENTREGADA));
        resum.setComandesCancelades(comptarPerEstat(clients, EstatComanda.CANCELADA));

        Map<Pais, Long> clientsPerPais = comptarClientsPerPais(clients);
        resum.setClientsEspanya(clientsPerPais.getOrDefault(Pais.ESPANYA, 0L).intValue());
        resum.setClientsEUA(clientsPerPais.getOrDefault(Pais.EUA, 0L).intValue());
        resum.setClientsMexic(clientsPerPais.getOrDefault(Pais.MEXIC, 0L).intValue());

        resum.setIngressosTotalsEuros(sumarDivisa(clients, Divisa.EURO));
        resum.setIngressosTotalsUSD(sumarDivisa(clients, Divisa.USD));
        resum.setIngressosTotalsMXN(sumarDivisa(clients, Divisa.MXN));

        resum.setClientsUpwork(comptarPerPlataforma(clients, PlataformaContacte.UPWORK));
        resum.setClientsFiverr(comptarPerPlataforma(clients, PlataformaContacte.FIVERR));
        resum.setClientsWallapop(comptarPerPlataforma(clients, PlataformaContacte.WALLAPOP));

        resum.setIngressosTotalsEuros(calcularIngressos(clients));

        return resum;
    }

    private int comptarPerEstat(List<Client> clients, EstatComanda estat) {
        int total = 0;

        for (Client client : clients) {
            if (client.getEstat() == estat) {
                total++;
            }
        }

        return total;
    }

    private Map<Pais, Long> comptarClientsPerPais(List<Client> clients)  {
        Map<Pais, Long> resultat = new EnumMap<>(Pais.class);

        for (Client client : clients) {
            Pais pais = client.getPais();

            if (pais == null) {
                continue;
            }

            resultat.merge(pais, 1L, Long::sum);
        }

        return resultat;
    }

    private int comptarPerPlataforma(List<Client> clients, PlataformaContacte plataforma) {
        int total = 0;

        for (Client client : clients) {
            if (client.getContacte() == plataforma) {
                total++;
            }
        }

        return total;
    }

    private int comptarAquestMes(List<Client> clients) {
        int total = 0;

        LocalDate avui = LocalDate.now();

        for (Client client : clients) {
            if (client.getDataRebuda() == null) {
                continue;
            }

            if (client.getDataRebuda().getMonth() == avui.getMonth() && client.getDataRebuda().getYear() == avui.getYear()) {
                total++;
            }
        }

        return total;
    }

    private BigDecimal sumarDivisa(List<Client> clients, Divisa divisa) {
        BigDecimal total = BigDecimal.ZERO;

        for (Client client : clients) {
            BigDecimal preu = switch (divisa) {
                case EURO -> client.getPreuEuros();
                case USD -> client.getPreuUSD();
                case MXN -> client.getPreuMXN();
            };

            if (preu != null) {
                total = total.add(preu);
            }
        }

        return total;
    }

    private BigDecimal calcularIngressos(List<Client> clients) {
        BigDecimal total = BigDecimal.ZERO;

        for (Client client : clients) {
            if (client.getPreuEuros() == null) {
                continue;
            }

            total = total.add(client.getPreuEuros());
        }

        return total;
    }

    private int calcularHores(List<Client> clients) {
        int total = 0;

        for (Client client : clients) {

            total += client.getNumHoresTreballades();
        }

        return total;
    }
}
