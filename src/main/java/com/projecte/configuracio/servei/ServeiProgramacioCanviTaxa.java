package com.projecte.configuracio.servei;

import com.projecte.configuracio.divises.ConfiguracioDivises;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ServeiProgramacioCanviTaxa {
    private final ServeiCanviTaxa serveiCanviTaxa;
    private final ConfiguracioDivises configuracio;

    public ServeiProgramacioCanviTaxa(ServeiCanviTaxa serveiCanviTaxa,
                                      ConfiguracioDivises configuracio) {
        this.serveiCanviTaxa = serveiCanviTaxa;
        this.configuracio = configuracio;
    }

    @PostConstruct
    public void actualitzarAlArrencar() {
        log.info("Arrencada del sistema. Sol·licitant actualització inicial de taxes de canvi");
        serveiCanviTaxa.actualitzarTaxes();
    }

    @Scheduled(fixedDelayString = "#{@configuracioDivises.intervalHores * 3600000}")
    public void actualitzarPeriodicament() {
        log.info("Tasca programada: Iniciant actualització periòdica de les taxes de canvi...");
        serveiCanviTaxa.actualitzarTaxes();
    }
}
