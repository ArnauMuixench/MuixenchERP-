package com.projecte.api.dtos;

import com.projecte.classes.enums.cli.PrioritatComanda;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class RecordatoriDTO {
    private String nomClient;
    private LocalDate dataEntrega;
    private long diesRestants;
    private PrioritatComanda prioritat;
    private String missatge;


}
