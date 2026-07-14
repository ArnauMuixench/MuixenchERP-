package com.projecte.configuracio.daos;

import com.projecte.classes.Client;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDAO {
    public void desar(Client client, Session sessio) {
        sessio.persist(client);
    }

    public void modificar(Client client, Session sessio) {
        sessio.merge(client);
    }

    public void eliminar(Client client, Session sessio) {
        Client gestionat = sessio.contains(client) ? client : sessio.merge(client);
        sessio.remove(gestionat);
    }

    public Client cercaPerId(int id, Session sessio) {
        return sessio.get(Client.class, id);
    }

    public List<Client> cercaPerText(String text, Session sessio) {
        if (text == null || text.isBlank()) {
            return List.of();
        }

        String hql = """
                FROM Client client
                WHERE lower(client.nomClient) LIKE :text
                OR lower(cast(client.contacte as String)) LIKE :text
                OR lower(client.serveiSolicitat) LIKE :text
                OR lower(cast(client.divisa as String)) LIKE :text
                OR lower(cast(client.pais as String)) LIKE :text
                OR str(client.preuIntroduit) LIKE :text
                OR str(client.numHoresTreballades) LIKE :text
                OR str(client.preuTotalHores) LIKE :text
                OR cast(client.dataRebuda as String) LIKE :text
                OR cast(client.dataEntregaPrevista as String) LIKE :text
                OR cast(client.dataEntregaFinal as String) LIKE :text
                OR lower(cast(client.estat as String)) LIKE :text
                """;

        Query<Client> consulta = sessio.createQuery(hql, Client.class);

        String filtre = "%" + text.trim().toLowerCase() + "%";

        consulta.setParameter(
                "text",
                "%" + filtre + "%"
        );

        return consulta.list();
    }

    public List<Client> obtenirTots(Session sessio) {
        String hql = "FROM Client ORDER BY id ASC";

        return sessio.createQuery(hql, Client.class).list();
    }
}
