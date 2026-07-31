package com.projecte.configuracio.servei;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.PrioritatComanda;
import com.projecte.configuracio.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.servei.excepcions.mixt.ValidacioException;
import com.projecte.configuracio.repositoris.ClientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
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
        validarClient(client);

        clientRepository.save(client);
    }

    @Transactional
    public void modificar(Client client) {
        validarClientNoNul(client);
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

    public List<Client> cercar(String text) {

        return clientRepository.findAll();

        // return clientRepository.cercar("%" + text.trim().toLowerCase() + "%");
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
            throw new ValidacioException("Has d'introduir el preu del servei");
        }

        if (preu.signum() < 0) {
            throw new ValidacioException("El preu introduit no pot ser negatiu");
        }
    }

    private void validarHores(Client client) {
        int hores = client.getNumHoresTreballades();

        if (!treballPerHores(client)) {
            return;
        }

        if (!estaFinalitzada(client)) {
            return;
        }

        if (client.getNumHoresTreballades() <= 0) {
            throw new ValidacioException("Has d'introduir el nombre d'hores treballades");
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
        if (estat == null) {
            return;
        }

        if (estat == EstatComanda.ENTREGADA && client.getDataEntregaFinal() == null) {
            marcarEntregat(client);
            return;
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
        if (client.getDataEntregaFinal() == null) {
            client.setDataEntregaFinal(LocalDate.now());
        }
    }

    private void actualitzarPrioritat(Client client) {
        client.setPrioritat(calcularPrioritat(client));
    }

    private PrioritatComanda calcularPrioritat(Client client) {
        if (client.getDataEntregaFinal() == null) {
            return client.getPrioritat();
        }

        //Funcionalitat parcialment implementada
        // En el futur, calcularà:
        // LLUNYANA, NORMAL, PROPERA I URGENT, a més de la ja implementada ENDARRERIDA
        if (client.getDataEntregaFinal().isAfter(client.getDataEntregaPrevista())) {
            return PrioritatComanda.ENDARRERIDA;
        }

        return PrioritatComanda.NORMAL;
    }
}
