package com.example.voiture.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Configuration pour Consul Discovery.
 * Active uniquement avec le profil "consul".
 */
@Configuration
@Profile("consul")
public class ConsulConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${server.port}")
    private int serverPort;

    /**
     * Configuration Consul via application-consul.yml.
     * Les propriétés sont automatiquement injectées par Spring Cloud Consul.
     * 
     * Propriétés attendues dans application-consul.yml:
     * - spring.cloud.consul.host
     * - spring.cloud.consul.port
     * - spring.cloud.discovery.instance-id
     */
    @Bean
    public String consulInstanceInfo() {
        System.out.println("Configuration Consul activée pour: " + applicationName + ":" + serverPort);
        return applicationName + ":" + serverPort;
    }
}

