package main.java.com.example.client.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Configuration pour Consul Discovery (Service Client).
 * Active uniquement avec le profil "consul".
 */
@Configuration
@Profile("consul")
public class ConsulClientConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${server.port}")
    private int serverPort;

    /**
     * Configuration automatique via application-consul.yml.
     * Spring Cloud Consul gère l'enregistrement automatiquement.
     */
    @Bean
    public String consulInstanceInfo() {
        System.out.println("Configuration Consul Client activée pour: " + applicationName + ":" + serverPort);
        return applicationName + ":" + serverPort;
    }
}

