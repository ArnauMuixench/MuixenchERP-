package com.projecte.classes.enums.cli;

import lombok.Getter;

@Getter
public enum PrioritatComanda {
    LLUNYANA("Entrega llunyana", 4),
    NORMAL("Entrega normal", 3),
    PROPERA("Entrega propera", 2),
    URGENT("Entrega urgent", 1),
    ENDARRERIDA("Entrega endarrerida", 0);

    private final String tipusPrioritat;
    private final int ordre;

    PrioritatComanda(String tipusPrioritat, int ordre) {
        this.tipusPrioritat = tipusPrioritat;
        this.ordre = ordre;
    }

    public boolean esUrgent() {
        return this == URGENT || this == ENDARRERIDA;
    }

    public boolean necessitaAvis() {
        return this != LLUNYANA;
    }

    @Override
    public String toString() {
        return getTipusPrioritat();
    }
}
