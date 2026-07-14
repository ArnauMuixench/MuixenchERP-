package com.projecte.configuracio.hivernacle;

import com.projecte.classes.Client;
import com.projecte.classes.Usuari;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class FactoriaSessions {
    private static final SessionFactory FACTORIA;

    static {
        try {
            FACTORIA = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Client.class).addAnnotatedClass(Usuari.class).buildSessionFactory();
        } catch (Exception ex) {
            throw new ExceptionInInitializerError("No s'ha pogut inicialitzar Hibernate: " + ex.getMessage());
        }
    }

    private FactoriaSessions() {}

    public static SessionFactory getFactoria() {
        return FACTORIA;
    }

    public static void tancar() {
        FACTORIA.close();
    }
}
