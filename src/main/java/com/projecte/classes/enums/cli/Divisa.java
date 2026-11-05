package com.projecte.classes.enums.cli;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Divisa {

    //Divises registrades al sistema
    EURO("Euro","€"),
    USD("Dòlar estatunidenc","$"),
    MXN("Pes mexicà","MX$"),
    GBP("Lliura esterlina", "£"),
    JPY("Ien japonès", "¥"),
    CHF("Franc suís", "CHF"),
    CAD("Dòlar canadenc", "CA$"),
    ARS("Pes argentí", "ARS$"),
    COP("Pes colombià", "COL$"),
    KWD("Dinar kuwaití", "د.ك "),
    NOK("Corona noruega", "kr"),
    DKK("Corona danesa", "kr"),
    SEK("Corona sueca", "kr"),
    CZK("Corona txeca", "kr"),
    ISK("Corona islandesa", "kr"),
    PAB("Balboa panameny", "B/."),
    BGN("Lev búlgar", "лв"),
    HUF("Flòrint hongarès", "Ft"),
    RON("Leu romanès", "lei"),
    PLN("Zloty polonès", "zł"),
    RSD("Dinar serbi", "дин."),
    ALL("Lek albanès", "L");

    private final String nomMoneda;
    private final String simbol;

    Divisa(String nomMoneda, String simbol) {
        this.nomMoneda = nomMoneda;
        this.simbol = simbol;
    }

    @Override
    public String toString() {
        return getNomMoneda();
    }
}
