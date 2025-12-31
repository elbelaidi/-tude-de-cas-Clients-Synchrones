package com.example.voiture.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Configuration pour Eureka Discovery.
 * Active uniquement avec le profil "eureka".
 */
@Configuration
@Profile("eureka")
public class EurekaConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    /**
     * Configuration Eureka via application-eureka.yml.
     * Les propriétés sont automatiquement injectées par Spring Cloud.
     * 
     * Propriétés attendues dans application-eureka.yml:
     * - eureka.client.service-url.defaultZone
     * - eureka.instance.instance-id
     * - eureka.instance.hostname
     */
    @Bean
    public String eurekaInstanceId() {
        // L'enregistrement Eureka est automatique avec spring-cloud-starter-netflix-eureka-client
        // Il suffit de configurer les propriétés dans application-eureka.yml
        System.out.println("Configuration Eureka activée pour: " + applicationName);
        return applicationName;
    }
}

