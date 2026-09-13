package com.projecte.configuracio.divises;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "muixench-erp.divises")
@Getter
@Setter
public class ConfiguracioDivises {
    private String apiKey;
    private int intervalHores = 4;
    private int tomeoutSegons = 10;
    private String divisaBase = "EUR";
}
