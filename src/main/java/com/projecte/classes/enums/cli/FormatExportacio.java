package com.projecte.classes.enums.cli;

import lombok.Getter;

@Getter
public enum FormatExportacio {
    JSON("JSON", ".json"),
    CSV("CSV", ".csv"),
    EXCEL("Excel / LibreOffice Calc", ".xlsx"),
    PDF("PDF", ".pdf");

    private final String nom;
    private final String extensio;

    FormatExportacio(String nom, String extensio) {
        this.nom = nom;
        this.extensio = extensio;
    }

    @Override
    public String toString() {
        return nom;
    }
}
