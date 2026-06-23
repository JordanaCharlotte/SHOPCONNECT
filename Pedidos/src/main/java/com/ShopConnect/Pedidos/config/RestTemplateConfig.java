package com.ShopConnect.Pedidos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// Configuracion de RestTemplate para la comunicacion entre microservicios.
@Configuration
public class RestTemplateConfig {

    // Define un bean de RestTemplate que se inyectara donde sea necesario.
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}