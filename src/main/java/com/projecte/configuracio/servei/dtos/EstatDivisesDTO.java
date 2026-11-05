package com.projecte.configuracio.servei.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class EstatDivisesDTO {
    private boolean esOnline;
    private String textEstat;
    private String toolTip;
}
