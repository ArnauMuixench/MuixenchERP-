package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.EstatComanda;
import com.projecte.classes.enums.cli.PrioritatComanda;
import com.projecte.configuracio.daos.ClientDAO;
import com.projecte.configuracio.daos.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.daos.servei.excepcions.usu.ValidacioException;
import com.projecte.configuracio.hivernacle.FactoriaSessions;
import org.hibernate.Session;
import org.hibernate.Transaction;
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
    private final ClientDAO dao = new ClientDAO();

    //Funcionalitats a futur. Seran usades per actualitzar automàticament els preus i els beneficis.
    // private final ServeiPreu serveiPreu = new ServeiPreu();
    // private final ServeiBenefici serveiBenefici = new ServeiBenefici();

    public void desar(Client client) {
        validarClient(client);

        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                actualitzarPrioritat(client);

                dao.desar(client, sessio);

                tx.commit();
            } catch (Exception ex) {
                tx.rollback();

                throw ex;
            }
        }
    }

    public void modificar(Client client) {
        validarExistencia(client);
        validarClient(client);

        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                actualitzarPrioritat(client);

                dao.modificar(client, sessio);

                tx.commit();
            } catch (Exception ex) {
                tx.rollback();
                throw ex;
            }
        }
    }

    public void eliminar(Client client) {
        validarExistencia(client);

        try (Session sessio = novaSessio()) {
            Transaction tx = sessio.beginTransaction();

            try {
                dao.eliminar(client, sessio);

                tx.commit();
            } catch (Exception ex) {
                tx.rollback();
                throw ex;
            }
        }
    }

    public Client obtenirPerId(int id) {
        try (Session sessio = novaSessio()){
            return dao.cercaPerId(id, sessio);
        }
    }

    public List<Client> obtenirTots() {
        try (Session sessio = novaSessio()) {
            return dao.obtenirTots(sessio);
        }
    }

    public List<Client> cercar(String text) {
        try (Session sessio = novaSessio()) {
            if (text == null || text.isBlank()) {
                return dao.obtenirTots(sessio);
            }

            return dao.cercaPerText(text, sessio);
        }
    }

    private void validarClient(Client client) {
        validarNom(client);
        validarPlataforma(client);
        validarServei(client);
        validarDivisa(client);
        validarEstat(client);
        validarDates(client);
        validarPreu(client);
        validarHores(client);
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
        if (client.getContacte().treballPerHores()) {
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

        if (!client.getContacte().treballPerHores()) {
            return;
        }

        if (!client.getEstat().estaFinalitzada()) {
            return;
        }

        if (client.getContacte().treballPerHores() && hores <= 0) {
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
        client.setEstat(EstatComanda.ENTREGADA);

        if (client.getDataEntregaFinal() == null) {
            client.setDataEntregaFinal(LocalDate.now());
        }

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
        validarExistencia(client);

        if (estat == null) {
            return;
        }

        if (estat == EstatComanda.ENTREGADA && client.getDataEntregaFinal() == null) {
            marcarEntregat(client);
            return;
        }

        client.setEstat(estat);

        modificar(client);
    }

    private void validarExistencia(Client client) {
        if (client == null) {
            throw new NoSeleccionatException("El client ha de contenir dades");
        }
    }

    private void actualitzarPrioritat(Client client) {
        if (client.getDataEntregaFinal() == null) {
            return;
        }

        //Funcionalitat parcialment implementada
        // En el futur, calcularà:
        // LLUNYANA, NORMAL, PROPERA I URGENT, a més de la ja implementada ENDARRERIDA
        if (client.getDataEntregaFinal().isAfter(client.getDataEntregaPrevista())) {
            client.setPrioritat(PrioritatComanda.ENDARRERIDA);
        }
    }

    private Session novaSessio() {
        return FactoriaSessions.getFactoria().openSession();
    }
}
