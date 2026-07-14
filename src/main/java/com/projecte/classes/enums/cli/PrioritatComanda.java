package com.projecte.classes.enums.cli;

public enum PrioritatComanda {
    LLUNYANA(4),
    NORMAL(3),
    PROPERA(2),
    URGENT(1),
    ENDARRERIDA(0);

    private final int ordre;

    PrioritatComanda(int ordre) {
        this.ordre = ordre;
    }

    public int ordre() {
        return ordre;
    }

    public boolean esUrgent() {
        return this == URGENT || this == ENDARRERIDA;
    }

    public boolean necessitaAvis() {
        return this != LLUNYANA;
    }

    @Override
    public String toString() {
        return switch (this) {
            case LLUNYANA -> "Entrega llunyana";
            case NORMAL -> "Entrega normal";
            case PROPERA -> "Entrega propera";
            case URGENT -> "Entrega urgent";
            case ENDARRERIDA -> "Entrega endarrerida";
        };
    }
}
