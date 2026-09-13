package com.projecte;

import com.formdev.flatlaf.FlatLightLaf;
import com.projecte.gui.util.Navegador;
import com.projecte.configuracio.divises.ConfiguracioDivises;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.swing.*;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties(ConfiguracioDivises.class)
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
