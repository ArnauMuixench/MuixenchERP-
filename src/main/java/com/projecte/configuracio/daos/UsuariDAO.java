package com.projecte.configuracio.daos;

import com.projecte.classes.Usuari;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class UsuariDAO {
    public void desar(Usuari usuari, Session sessio) {
        sessio.persist(usuari);
    }

    public void actualitzar(Usuari usuari, Session sessio) {
        sessio.merge(usuari);
    }

    public void eliminar(Usuari usuari, Session sessio) {

        //Si l'usuari no està gestionat per Hibernate, primer el tornem a adjuntar
        Usuari gestionat = sessio.contains(usuari) ? usuari : sessio.merge(usuari);
        sessio.remove(gestionat);
    }

    public Usuari cercaPerId(int id, Session sessio) {
        return sessio.get(Usuari.class, id);
    }

    public Usuari cercaPerNom(String nom, Session sessio) {
        String hql = "FROM Usuari WHERE nomUsuari = :nom";

        return sessio.createQuery(hql, Usuari.class).setParameter("nom", nom.toLowerCase()).uniqueResult();
    }

    public Usuari cercaPerMail(String mail, Session sessio) {
        String hql = "FROM Usuari WHERE lower(correuElectronic)=:mail";

        return sessio.createQuery(hql, Usuari.class).setParameter("mail", mail.toLowerCase()).uniqueResult();
    }

    public Usuari cercaPerToken(String token, Session sessio) {
        String hql = "FROM Usuari WHERE tokenValidacio = :token";

        return sessio.createQuery(hql, Usuari.class).setParameter("token", token).uniqueResult();
    }

    public List<Usuari> cercaPerText(String text, Session sessio) {
        if (text == null || text.isBlank()) {
            return List.of();
        }

        String hql = """
                FROM Usuari usuari
                WHERE lower(usuari.nomUsuari) LIKE :text
                OR lower(usuari.correuElectronic) LIKE :text
                OR lower(str(usuari.rol)) LIKE :text
                """;

        Query<Usuari> consulta = sessio.createQuery(hql, Usuari.class);

        String filtre = "%" + text.trim().toLowerCase() + "%";

        consulta.setParameter("text", filtre);

        return consulta.list();
    }

    public List<Usuari> obtenirTots(Session sessio) {
        String hql = "FROM Usuari ORDER BY id ASC";

        Query<Usuari> consulta = sessio.createQuery(hql, Usuari.class);

        return consulta.list();
    }
}
