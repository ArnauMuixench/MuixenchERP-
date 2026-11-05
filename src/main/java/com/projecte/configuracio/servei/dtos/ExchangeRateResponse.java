package com.projecte.configuracio.servei.dtos;

import lombok.Getter;
import lombok.Setter;
import java.util.Map;

@Getter
@Setter
public class ExchangeRateResponse {
    private String base;
    private String date;
    private Map<String, Double> rates;
}
