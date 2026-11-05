package com.projecte.configuracio.servei.dtos;

import lombok.Getter;
import lombok.Setter;
import java.util.Map;

@Getter
@Setter
public class FreeCurrencyResponse {
    private Map<String, Double> data;
}
