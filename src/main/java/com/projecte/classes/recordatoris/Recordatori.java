package com.projecte.classes.recordatoris;

import com.projecte.classes.Client;

import com.projecte.classes.enums.cli.PrioritatComanda;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

//Classe que simbolitza cada recordatori d'entrega d'un projecte

@NoArgsConstructor
@Getter
@Setter
public class Recordatori {
    private Client client;
    private LocalDate dataEntrega;
    private long diesRestants;
    private PrioritatComanda prioritat;

    public Recordatori(Client client) {
        this.client = client;
        this.dataEntrega = client.getDataEntregaPrevista();
        this.diesRestants = ChronoUnit.DAYS.between(LocalDate.now(), dataEntrega);
        this.prioritat = calcularPrioritat();
    }

    private PrioritatComanda calcularPrioritat() {
        if (diesRestants < 0) {
            return PrioritatComanda.ENDARRERIDA;
        }

        if (diesRestants <= 1) {
            return PrioritatComanda.URGENT;
        }

        if (diesRestants <= 3) {
            return PrioritatComanda.PROPERA;
        }

        if (diesRestants <= 7) {
            return PrioritatComanda.NORMAL;
        }

        return PrioritatComanda.LLUNYANA;
    }

    public String getMissatge() {
        switch (prioritat) {
            case ENDARRERIDA:
                return "Comanda endarrerida per " + Math.abs(diesRestants) + " dies";
            case URGENT:
                if (diesRestants == 0) {
                    return "L'entrega de la comanda és avui";
                }

                return "La data d'entrega de la comanda és demà";
            case PROPERA:
                return "Queden " + diesRestants + " dies per entregar la comanda";
            default:
                return "Entrega prevista d'aquí " + diesRestants + " dies";
        }
    }

    public boolean esLlunyana() {return prioritat == PrioritatComanda.LLUNYANA;}

    public boolean esNormal() {
        return prioritat == PrioritatComanda.NORMAL;
    }

    public boolean esPropera() {
        return prioritat == PrioritatComanda.PROPERA;
    }

    public boolean esUrgent() {
        return prioritat == PrioritatComanda.URGENT;
    }

    public boolean esEndarrerit() {
        return prioritat == PrioritatComanda.ENDARRERIDA;
    }

    public boolean necessitaRecordatori(int diesAvis) {
        return esEndarrerit() || esUrgent() || diesRestants <= diesAvis;
    }

    public boolean esCritic() {
        return esUrgent() || esEndarrerit();
    }
}
