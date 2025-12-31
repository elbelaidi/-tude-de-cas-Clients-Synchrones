package main.java.com.example.client.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Configuration pour Eureka Discovery (Service Client).
 * Active uniquement avec le profil "eureka".
 */
@Configuration
@Profile("eureka")
public class EurekaClientConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    /**
     * Configuration automatique via application-eureka.yml.
     * Spring Cloud Netflix gère l'enregistrement automatiquement.
     */
    @Bean
    public String eurekaInstanceInfo() {
        System.out.println("Configuration Eureka Client activée pour: " + applicationName);
        return applicationName;
    }
}

