package com.projecte.configuracio.daos.servei;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.Properties;

@Service
public class CorreuServei {
    private static final String EMAIL = System.getenv("EMAIL_APP");
    private static final String PASSWORD = System.getenv("EMAIL_PASS");

    public void enviarToken(String destinatari, String token) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session sessio = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL, PASSWORD);
            }
        });

        try {
            Message msg = new MimeMessage(sessio);
            msg.setFrom(new InternetAddress(EMAIL, "muixenchERPHibernate"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatari));
            msg.setSubject("Verificació del teu compte");

            msg.setText(
                    "Hola!\n\n" +
                            "Gràcies per registrar_te.\n\n" +
                            "El teu token de verificació és:\n\n" +
                            token +
                            "\n\n" +
                            "Copia'l i enganxa'l a la finestra de verificació"
            );

            Transport.send(msg);
        } catch (MessagingException | UnsupportedEncodingException ex) {
            System.err.println("Error al enviar el mail: " + ex.getMessage());
            System.err.println();
            System.err.println("=====TOKEN DE VERIFICACIÓ=====");
            System.err.println();
            System.err.println("==============================");
            System.err.println();
        }
    }
}
