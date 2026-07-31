package com.projecte;

import com.formdev.flatlaf.FlatLightLaf;
import com.projecte.gui.util.Navegador;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.*;

@SpringBootApplication
public class App {
    public static void main(String[] args) {

        SpringApplication app = new SpringApplication(App.class);
        app.setHeadless(false);
        ConfigurableApplicationContext context = app.run(args);

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(new FlatLightLaf());
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            Navegador navegador = context.getBean(Navegador.class);

            navegador.obrirLogin();
        });
    }
}
