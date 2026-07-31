package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.Divisa;
import com.projecte.classes.enums.cli.Pais;
import com.projecte.classes.enums.cli.PlataformaContacte;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.gui.estadistiques.ResumEstadistiques;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ServeiEstadistiques {
    private final ServeiClient serveiClient;

    public ServeiEstadistiques(ServeiClient serveiClient) {
        this.serveiClient = serveiClient;
    }

    public ResumEstadistiques obtenirResum() {
        List<Client> clients = serveiClient.obtenirTots();

        ResumEstadistiques resum = new ResumEstadistiques();

        resum.setTotalClients(clients.size());
        resum.setProjectesAquestMes(comptarAquestMes(clients));
        resum.setTotalHores(calcularHores(clients));

        resum.setPendents(comptarPerEstat(clients, EstatComanda.PENDENT));
        resum.setEntregades(comptarPerEstat(clients, EstatComanda.ENTREGADA));
        resum.setCancelades(comptarPerEstat(clients, EstatComanda.CANCELADA));

        resum.setClientsUpwork(comptarPerPlataforma(clients, PlataformaContacte.UPWORK));
        resum.setClientsFiverr(comptarPerPlataforma(clients, PlataformaContacte.FIVERR));
        resum.setClientsWallapop(comptarPerPlataforma(clients, PlataformaContacte.WALLAPOP));

        resum.setClientsEspanya(comptarPerPais(clients, Pais.ESPANYA));
        resum.setClientsEUA(comptarPerPais(clients, Pais.EUA));
        resum.setClientsMexic(comptarPerPais(clients, Pais.MEXIC));

        resum.setIngressosTotals(calcularIngressos(clients));
        resum.setIngressosEUR(sumarDivisa(clients, Divisa.EURO));
        resum.setIngressosUSD(sumarDivisa(clients, Divisa.USD));
        resum.setIngressosMXN(sumarDivisa(clients, Divisa.MXN));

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

    private int comptarPerPais(List<Client> clients, Pais pais)  {
        int total = 0;

        for (Client client : clients) {
            if (client.getPais() == pais) {
                total++;
            }
        }

        return total;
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

        switch (divisa) {
            case EURO -> {
                for (Client client : clients) {
                    total = total.add(client.getPreuEuros());
                }
                break;
            }
            case USD -> {
                for (Client client : clients) {
                    total = total.add(client.getPreuUSD());
                }
                break;
            }
            case MXN -> {
                for (Client client : clients) {
                    total = total.add(client.getPreuMXN());
                }
                break;
            }
        }

        return total;
    }

    private BigDecimal calcularIngressos(List<Client> clients) {
        BigDecimal total = BigDecimal.ZERO;

        for (Client client : clients) {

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
