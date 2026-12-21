package com.lauracercas.moviecards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import java.util.TimeZone;

/**
 * Autor: Laura Cercas Ramos
 * Proyecto: TFM Integración Continua con GitHub Actions
 * Fecha: 04/06/2024
 */
@SpringBootApplication
public class MovieCardsApplication {

    public static void main(String[] args) {
        // Fechas en UTC en cualquier servidor, igual que el servicio de Azure,
        // para que no se desplacen un día al enviarlas al servicio
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(MovieCardsApplication.class, args);
    }

    @Bean
    public RestTemplate template() {
        return new RestTemplate();
    }

}
