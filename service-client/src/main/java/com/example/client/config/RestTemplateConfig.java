package main.java.com.example.client.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration pour RestTemplate avec support LoadBalancing.
 * 
 * @LoadBalanced active la résolution des noms de services via Eureka/Consul.
 * Cela permet d'utiliser "http://SERVICE-VOITURE/..." au lieu d'URLs codées en dur.
 */
@Configuration
public class RestTemplateConfig {

    /**
     * Crée un RestTemplate avec annotation @LoadBalanced.
     * Ce RestTemplate peut résoudre les noms logiques des services enregistrés.
     * 
     * @return RestTemplate configuré pour la découverte de services
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

