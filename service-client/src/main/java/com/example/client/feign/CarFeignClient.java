package main.java.com.example.client.feign;

import com.example.client.model.Car;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Interface Feign Client pour appeler le Service Voiture.
 * 
 * Feign est un client HTTP déclaratif qui simplifie les appels HTTP.
 * Pas besoin de construire manuellement les URLs ou de gérer la serialization.
 * 
 * Avec @LoadBalanced, Feign utilise Eureka/Consul pour la découverte de service.
 * Le nom "SERVICE-VOITURE" doit correspondre à spring.application.name du service voiture.
 */
@FeignClient(name = "SERVICE-VOITURE")
public interface CarFeignClient {

    /**
     * Récupérer la voiture d'un client par son ID.
     * 
     * @param clientId ID du client
     * @return objet Car
     */
    @GetMapping("/api/cars/byClient/{clientId}")
    Car getCarByClient(@PathVariable("clientId") Long clientId);
}

