package main.java.com.example.client.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient.Builder;

/**
 * Configuration pour WebClient avec support LoadBalancing.
 * 
 * @LoadBalanced active la résolution des noms de services via Eureka/Consul.
 * WebClient.Builder est utilisé pour créer des instances de WebClient.
 */
@Configuration
public class WebClientConfig {

    /**
     * Crée un WebClient.Builder avec annotation @LoadBalanced.
     * Ce builder peut résoudre les noms logiques des services enregistrés.
     * 
     * @return WebClient.Builder configuré pour la découverte de services
     */
    @Bean
    @LoadBalanced
    public Builder webClientBuilder() {
        return WebClient.builder();
    }
}

