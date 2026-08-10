package com.projecte.configuracio.especificacions;

import com.projecte.classes.Client;
import com.projecte.classes.enums.cli.*;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClientSpecification {
    private ClientSpecification() {
    }

    public static Specification<Client> nomConte(String nom) {
        return (root, query, cb) -> {

            if (nom == null || nom.isBlank()) {
                return cb.conjunction();
            }

            return cb.like(
                    cb.lower(root.get("nomClient")),
                    "%" + nom.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Client> plataformaEs(PlataformaContacte plataforma) {
        return (root, query, cb) -> {

            if (plataforma == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("contacte"), plataforma);
        };
    }

    public static Specification<Client> serveiEs(String servei) {
        return (root, query, cb) -> {
            if (servei == null || servei.equals("Tots")) {
                return cb.conjunction();
            }

            return cb.equal(root.get("serveiSolicitat"), servei);
        };
    }

    public static Specification<Client> estatEs(EstatComanda estat) {
        return (root, query, cb) -> {

            if (estat == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("estat"), estat);
        };
    }

    public static Specification<Client> paisEs(Pais pais) {
        return (root, query, cb) -> {

            if (pais == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("pais"), pais);
        };
    }

    public static Specification<Client> divisaEs(Divisa divisa) {
        return (root, query, cb) -> {
            if (divisa == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("divisa"), divisa);
        };
    }

    public static Specification<Client> prioritatEs(PrioritatComanda prioritat) {
        return (root, query, cb) -> {

            if (prioritat == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("prioritatComanda"), prioritat);
        };
    }

    public static Specification<Client> dataRebuda(LocalDate desDe, LocalDate finsA) {
        return (root, query, cb) -> {
            if (desDe != null && finsA != null) {
                return cb.between(root.get("dataRebuda"), desDe, finsA);
            }

            if (desDe != null) {
                return cb.greaterThanOrEqualTo(root.get("dataRebuda"), desDe);
            }

            if (finsA != null) {
                return cb.lessThanOrEqualTo(root.get("dataRebuda"), finsA);
            }

            return cb.conjunction();
        };
    }

    public static Specification<Client> dataPrevista(LocalDate desDe, LocalDate finsA) {
        return (root, query, cb) -> {
            if (desDe != null && finsA != null) {
                return cb.between(root.get("dataEntregaPrevista"), desDe, finsA);
            }

            if (desDe != null) {
                return cb.greaterThanOrEqualTo(root.get("dataEntregaPrevista"), desDe);
            }

            if (finsA != null) {
                return cb.lessThanOrEqualTo(root.get("dataEntregaPrevista"), finsA);
            }

            return cb.conjunction();
        };
    }

    public static Specification<Client> dataEntrega(LocalDate desDe, LocalDate finsA) {
        return (root, query, cb) -> {
            if (desDe != null && finsA != null) {
                return cb.between(root.get("dataEntregaFinal"), desDe, finsA);
            }

            if (desDe != null) {
                return cb.greaterThanOrEqualTo(root.get("dataEntregaFinal"), desDe);
            }

            if (finsA != null) {
                return cb.lessThanOrEqualTo(root.get("dataEntregaFinal"), desDe);
            }

            return cb.conjunction();
        };
    }

}
