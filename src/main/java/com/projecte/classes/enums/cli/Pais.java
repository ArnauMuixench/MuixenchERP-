package com.projecte.classes.enums.cli;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Pais {
    ESPANYA("Espanya",new BigDecimal("0.21")),
    FRANÇA("França", new BigDecimal("0.20")),
    ALEMANYA("Alemanya", new BigDecimal("0.19")),
    AUSTRIA("Àustria", new BigDecimal("0.20")),
    ITALIA("Itàlia", new BigDecimal("0.22")),
    LETONIA("Letònia", new BigDecimal("0.21")),
    LITUANIA("Lituània", new BigDecimal("0.21")),
    LUXEMBURG("Luxemburg", new BigDecimal("0.17")),
    MALTA("Malta", new BigDecimal("0.18")),
    HOLANDA("Holanda/Països Baixos", new BigDecimal("0.21")),
    PORTUGAL("Portugal", new BigDecimal("0.23")),
    ESTONIA("Estònia", new BigDecimal("0.22")),
    FINLANDIA("Finlàndia", new BigDecimal("0.255")),
    GRECIA("Grècia", new BigDecimal("0.24")),
    IRLANDA("Irlanda", new BigDecimal("0.23")),
    ESLOVAQUIA("Eslovàquia", new BigDecimal("0.20")),
    ESLOVENIA("Eslovènia", new BigDecimal("0.22")),
    BELGICA("Bèlgica", new BigDecimal("0.21")),
    XIPRE("Xipre", new BigDecimal("0.19")),
    CROACIA("Croàcia", new BigDecimal("0.25")),

    //Unió Europea (Fora de la zona euro)
    BULGARIA("Bulgària", new BigDecimal("0.20")), //Lev búlgar
    ROMANIA("Romania", new BigDecimal("0.19")), //Leu romanès
    SUECIA("Suècia", new BigDecimal("0.25")), //Corona sueca
    DINAMARCA("Dinamarca", new BigDecimal("0.25")), //Corona danesa
    POLONIA("Polónia", new BigDecimal("0.25")), //Zloty
    REPUBLICA_TXECA("República Txeca", new BigDecimal("0.21")), //Corona txeca
    HONGRIA("Hongria", new BigDecimal("0.27")), //Flòrint hongarès

    //No UE, però dins de la zona euro
    ANDORRA("Andorra", new BigDecimal("0.045")),
    SAN_MARINO("San Marino", new BigDecimal("0.17")),
    MONACO("Mònaco", new BigDecimal("0.20")),
    KOSOVO("Kosovo", new BigDecimal("0.18")),
    MONTENEGRO("Montenegro", new BigDecimal("0.21")),

    //No UE i fora de la zona Euro
    SUISSA("Suïssa", new BigDecimal("0.21")), //Franc suís
    LIECHENSTEIN("Liechenstein", new BigDecimal("0.081")), //Franc suís
    SERBIA("Sèrbia", new BigDecimal("0.20")), //Dinar serbi
    ALBANIA("Albània", new BigDecimal("0.20")), //Lek albanès
    GRAN_BRETANYA("Regne Unit", new BigDecimal("0.20")), //LLiura esterlina
    NORUEGA("Noruega", new BigDecimal("0.25")), //Corona noruega
    ISLANDIA("Islàndia", new BigDecimal("0.24")), //Corona islandesa

    //Amèrica
    MEXIC("Mèxic",new BigDecimal("0.16")), //Pes mexicà
    EUA("Estats Units",BigDecimal.ZERO), //Dòlar estatunidenc
    EQUADOR("Equador", new BigDecimal("0.15")), //Dòlar estatunidenc
    EL_SALVADOR("El Salvador", new BigDecimal("0.13")), //Dòlar estatunidenc
    PANAMA("Panamà", new BigDecimal("0.07")), //Dòlar estatunidenc i balboa panameny
    CANADA("Canadà", new BigDecimal("0.21")), //Dòlar canadenc
    ARGENTINA("Argentina", new BigDecimal("0.21")), //Pes argentí
    COLOMBIA("Colòmbia", new BigDecimal("0.19")), //Pes colombià

    //Orient Mitjà i Àsia
    JAPO("Japó", new BigDecimal("0.10")),
    KUWAIT("Kuwait", BigDecimal.ZERO);

    private final String nomPais;
    private final BigDecimal iva;

    Pais(String nom, BigDecimal iva) {
        this.nomPais = nom;
        this.iva = iva;
    }

    @Override
    public String toString() {
        return getNomPais();
    }
}
