package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.*;
import com.projecte.configuracio.especificacions.ClientSpecification;
import com.projecte.configuracio.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.servei.excepcions.mixt.ValidacioException;
import com.projecte.configuracio.repositoris.ClientRepository;
import com.projecte.configuracio.servei.filtres.FiltreClient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/*
A FUTUR: En quant s'implementin ServeiPreu i ServeiBenefici, s'hauran d'actualitzar els imports abans
de desar.
* */

@Service
public class ServeiClient {
    private final ClientRepository clientRepository;

    public ServeiClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    //Funcionalitats a futur. Seran usades per actualitzar automàticament els preus i els beneficis.
    // private final ServeiPreu serveiPreu;
    // private final ServeiBenefici serveiBenefici;

    @Transactional
    public void desar(Client client) {
        marcarEstatEntregatSiCal(client);

        validarClient(client);
        actualitzarPrioritat(client);

        clientRepository.save(client);
    }

    @Transactional
    public void modificar(Client client) {
        validarClientNoNul(client);
        marcarEstatEntregatSiCal(client);

        validarClient(client);
        actualitzarPrioritat(client);

        clientRepository.save(client);
    }

    @Transactional
    public void eliminar(Client client) {
        validarClientNoNul(client);

        clientRepository.delete(client);
    }

    public Client obtenirPerId(int id) {
        return clientRepository.findById(id).orElseThrow(() -> new ValidacioException("Aquest client no existeix"));
    }

    public List<Client> obtenirTots() {
        return clientRepository.findAll();
    }

    public List<Client> filtrarClients(String nom, PlataformaContacte plataforma, EstatComanda estat, PrioritatComanda prioritat, Pais pais, LocalDate desDe, LocalDate finsA) {
        Specification<Client> specification = Specification
                .where(ClientSpecification.nomConte(nom))
                .and(ClientSpecification.plataformaEs(plataforma))
                .and(ClientSpecification.paisEs(pais))
                .and(ClientSpecification.dataRebuda(desDe, finsA))
                .and(ClientSpecification.dataPrevista(desDe, finsA))
                .and(ClientSpecification.dataEntrega(desDe, finsA))
                .and(ClientSpecification.estatEs(estat))
                .and(ClientSpecification.prioritatEs(prioritat));

        return clientRepository.findAll(specification);
    }

    public List<Client> cercar(String text) {

        return clientRepository.findAll();

        // return clientRepository.cercar("%" + text.trim().toLowerCase() + "%");
    }

    public List<Client> cercarClients(FiltreClient filtre) {

        Specification<Client> spec = Specification.where(null);

        if (filtre.getNom() != null && !filtre.getNom().isBlank()) {
            spec = spec.and(ClientSpecification.nomConte(filtre.getNom()));
        }

        if (filtre.getPlataforma() != null) {
            spec = spec.and(ClientSpecification.plataformaEs(filtre.getPlataforma()));
        }

        if (filtre.getServei() != null && !filtre.getServei().equals("Tots")) {
            spec = spec.and(ClientSpecification.serveiEs(filtre.getServei()));
        }

        if (filtre.getPais() != null) {
            spec = spec.and(ClientSpecification.paisEs(filtre.getPais()));
        }

        if (filtre.getDivisa() != null) {
            spec = spec.and(ClientSpecification.divisaEs(filtre.getDivisa()));
        }

        if (filtre.getEstat() != null) {
            spec = spec.and(ClientSpecification.estatEs(filtre.getEstat()));
        }

        if (filtre.getPrioritat() != null) {
            spec = spec.and(ClientSpecification.prioritatEs(filtre.getPrioritat()));
        }

        if (filtre.getDataRebudaDesDe() != null || filtre.getDataRebudaFinsA() != null) {
            spec = spec.and(ClientSpecification.dataRebuda(filtre.getDataRebudaDesDe(), filtre.getDataRebudaFinsA()));
        }

        if (filtre.getDataPrevistaDesDe() != null || filtre.getDataPrevistaFinsA() != null) {
            spec = spec.and(ClientSpecification.dataPrevista(filtre.getDataPrevistaDesDe(), filtre.getDataPrevistaFinsA()));
        }

        if (filtre.getDataEntregaDesDe() != null || filtre.getDataEntregaFinsA() != null) {
            spec = spec.and(ClientSpecification.dataEntrega(filtre.getDataEntregaDesDe(), filtre.getDataEntregaFinsA()));
        }

        return clientRepository.findAll(spec);
    }

    public long comptarEntreguesAvui() {
        LocalDate avui = LocalDate.now();

        return clientRepository.countByDataEntregaPrevistaAndEstat(avui, EstatComanda.PENDENT);
    }

    public long comptarEntreguesSetmana() {
        LocalDate avui = LocalDate.now();
        LocalDate iniciSetmana = avui.with(DayOfWeek.MONDAY);
        LocalDate finalSetmana = avui.with(DayOfWeek.SUNDAY);

        return clientRepository.countByDataEntregaPrevistaBetweenAndEstat(iniciSetmana, finalSetmana, EstatComanda.PENDENT);
    }

    public long comptarComandesEntregadesTard() {
        return clientRepository.countEntregadesTard(EstatComanda.ENTREGADA);
    }

    public long comptarEntreguesEndarrerides() {
        long pendentsEndarrerides =
                clientRepository.countByDataEntregaPrevistaBeforeAndEstat(LocalDate.now(), EstatComanda.PENDENT);

        long entregadesTard = comptarComandesEntregadesTard();

        return pendentsEndarrerides + entregadesTard;
    }

    public List<Client> obtenirProperesEntregues() {
        LocalDate avui = LocalDate.now();

        List<Client> clients = clientRepository
                .findTop5ByDataEntregaPrevistaGreaterThanEqualAndEstatNotOrderByDataEntregaPrevistaAsc(avui, EstatComanda.ENTREGADA);

        clients.forEach(this::actualitzarPrioritat);

        return clients;
    }

    private void validarClient(Client client) {
        validarDadesBasiques(client);
        validarDadesEconomiques(client);
        validarDadesTemporals(client);
    }

    private void validarDadesBasiques(Client client) {
        validarNom(client);
        validarPlataforma(client);
        validarServei(client);
        validarDivisa(client);
        validarEstat(client);
    }

    private void validarDadesEconomiques(Client client) {
        validarPreu(client);
        validarHores(client);
    }

    private void validarDadesTemporals(Client client) {
        validarDates(client);
    }

    private void validarNom(Client client) {
        if (client.getNomClient() == null || client.getNomClient().isBlank()) {
            throw new ValidacioException("El nom del client és obligatori");
        }
    }

    private void validarPlataforma(Client client) {
        if (client.getContacte() == null) {
            throw new ValidacioException("Has de seleccionar la plataforma per la que el client ha contactat");
        }
    }

    private void validarServei(Client client) {
        if (client.getServeiSolicitat() == null || client.getServeiSolicitat().isBlank()) {
            throw new ValidacioException("Has d'indicar el servei que ha sol·licitat el client");
        }
    }

    private void validarDivisa(Client client) {
        if (client.getDivisa() == null) {
            throw new ValidacioException("Has de seleccionar la divisa amb la que treballes");
        }
    }

    private void validarPreu(Client client) {
        if (treballPerHores(client)) {
            return;
        }

        BigDecimal preu = client.getPreuIntroduit();

        if (preu == null) {
            if (client.getEstat() == EstatComanda.CANCELADA) {
                return;
            }

            throw new ValidacioException("Has d'introduir el preu del servei");
        }

        if (preu.signum() < 0) {
            throw new ValidacioException("El preu introduit no pot ser negatiu");
        }
    }

    private void validarHores(Client client) {
        if (!treballPerHores(client)) {
            return;
        }

        if (client.getDataEntregaFinal() == null) {
            return;
        }

        if (client.getNumHoresTreballades() <= 0) {
            throw new ValidacioException(
                    "Has d'introduir el nombre d'hores treballades per a una comanda d'Upwork entregada"
            );
        }
    }

    private void validarDates(Client client) {
        LocalDate rebuda = client.getDataRebuda();
        LocalDate prevista = client.getDataEntregaPrevista();
        LocalDate finalitzada = client.getDataEntregaFinal();

        if (rebuda == null) {
            throw new ValidacioException("Has d'introduir la data en la que s'ha rebut el projecte");
        }

        if (prevista == null) {
            throw new ValidacioException("Has d'introduir la data prevista d'entrega del projecte");
        }

        if (prevista.isBefore(rebuda)) {
            throw new ValidacioException("La data d'entrega prevista no pot ser anterior a la de rebuda");
        }

        if (finalitzada != null && finalitzada.isBefore(rebuda)) {
            throw new ValidacioException("La data d'entrega no pot ser anterior a la data en la que es va rebre la comanda");
        }
    }

    private void validarEstat(Client client) {
        if (client.getEstat() == null) {
            throw new ValidacioException("Has de seleccionar l'estat de la comanda");
        }
    }

    public void marcarEntregat(Client client) {
        assignarDataEntregaFinalSiCal(client);

        modificar(client);
    }

    public void marcarEstatEntregatSiCal(Client client) {
        LocalDate entrega = client.getDataEntregaFinal();
        EstatComanda estat = client.getEstat();

        if (entrega != null && estat != EstatComanda.ENTREGADA) {
            client.setEstat(EstatComanda.ENTREGADA);
        }
    }

    public void assignarEntregat(Client client) {
        marcarEstatEntregatSiCal(client);

        modificar(client);
    }

    //Pendents d'implementar (cancelarComanda, marcarPendent i canviarEstat)
    public void cancelarComanda(Client client) {
        client.setEstat(EstatComanda.CANCELADA);

        modificar(client);
    }

    public void marcarPendent(Client client) {
        client.setEstat(EstatComanda.PENDENT);

        modificar(client);
    }

    public void canviarEstat(Client client, EstatComanda estat) {
        validarClientNoNul(client);

        canviarAFinalitzada(client, estat);

        client.setEstat(estat);

        modificar(client);
    }

    private void canviarAFinalitzada(Client client, EstatComanda estat) {
        LocalDate entrega = client.getDataEntregaFinal();

        if (estat == null) {
            return;
        }

        if (estat == EstatComanda.ENTREGADA && entrega == null) {
            marcarEntregat(client);
            return;
        }

        if (entrega != null && !(estat == EstatComanda.ENTREGADA)) {
            assignarEntregat(client);
        }
    }

    private void validarClientNoNul(Client client) {
        if (client == null) {
            throw new NoSeleccionatException("El client ha de contenir dades");
        }
    }

    private boolean treballPerHores(Client client) {
        return client.getContacte().isTreballPerHores();
    }

    private boolean estaFinalitzada(Client client) {
        return client.getEstat().estaFinalitzada();
    }

    private void assignarDataEntregaFinalSiCal(Client client) {
        if (client.getDataEntregaFinal() == null && client.getEstat() == EstatComanda.ENTREGADA) {
            client.setDataEntregaFinal(LocalDate.now());
        }
    }

    private void actualitzarPrioritat(Client client) {
        client.setPrioritat(calcularPrioritat(client));
    }

    private PrioritatComanda calcularPrioritat(Client client) {
        LocalDate prevista = client.getDataEntregaPrevista();

        if (prevista == null) {
            return null;
        }

        if (client.getDataEntregaFinal() != null) {
            if (client.getDataEntregaFinal().isAfter(prevista)) {
                return PrioritatComanda.ENDARRERIDA;
            }

            return PrioritatComanda.NORMAL;
        }

        LocalDate avui = LocalDate.now();

        if (prevista.isBefore(avui)) {
            return PrioritatComanda.ENDARRERIDA;
        }

        long diesRestants = ChronoUnit.DAYS.between(avui, prevista);

        if (diesRestants <= 1) {
            return PrioritatComanda.URGENT;
        }

        if (diesRestants <= 3) {
            return PrioritatComanda.PROPERA;
        }

        if (diesRestants <= 7) {
            return PrioritatComanda.NORMAL;
        }

        return PrioritatComanda.LLUNYANA;
    }
}
