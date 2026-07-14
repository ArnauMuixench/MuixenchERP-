package com.projecte.configuracio.daos.servei;

import com.projecte.classes.enums.cli.PlataformaContacte;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServeisPerPlataforma {
    public static List<String> obtenirServeis(PlataformaContacte plat) {
        return switch (plat) {
            case FIVERR -> List.of(
                    "Ajuda projectes Java",
                    "Explicació codi Java",
                    "Ajuda amb Excel"
            );

            case UPWORK -> List.of(
                    "Disseny ERP Personalitzat",
                    "Disseny web",
                    "Disseny de logo"
            );

            case WALLAPOP -> List.of(
                    "Ajuda Excel",
                    "Suport informàtic remot"
            );
        };
    }
}
