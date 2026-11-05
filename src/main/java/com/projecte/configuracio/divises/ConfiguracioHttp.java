package com.projecte.configuracio.divises;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ConfiguracioHttp {
    @Bean
    public RestTemplate restTemplate(ConfiguracioDivises configuracio) {
        SimpleClientHttpRequestFactory factoria = new SimpleClientHttpRequestFactory();

        factoria.setConnectTimeout(configuracio.getTimeoutSegons() * 1000);

        factoria.setReadTimeout(configuracio.getTimeoutSegons()*1000);

        return new RestTemplate(factoria);
    }
}
