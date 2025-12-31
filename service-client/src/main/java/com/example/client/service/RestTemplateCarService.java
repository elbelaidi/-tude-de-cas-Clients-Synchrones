package main.java.com.example.client.service;

import com.example.client.model.Car;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Service utilisant RestTemplate pour appeler le Service Voiture.
 * 
 * RestTemplate est le client HTTP classique de Spring.
 * - Synchronous, bloquant
 * - Configuration simple avec @LoadBalanced pour la découverte de service
 * - Considéré comme "ancien" mais toujours fonctionnel
 */
@Service
public class RestTemplateCarService {

    private static final Logger logger = LoggerFactory.getLogger(RestTemplateCarService.class);
    
    private static final String SERVICE_URL = "http://SERVICE-VOITURE/api/cars/byClient/";

    private final RestTemplate restTemplate;

    /**
     * Constructor avec RestTemplate load-balanced.
     * @LoadBalanced permet la résolution du nom de service via Eureka/Consul.
     */
    public RestTemplateCarService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Récupérer la voiture d'un client via RestTemplate.
     * 
     * @param clientId ID du client
     * @return objet Car
     */
    public Car getCarByClient(Long clientId) {
        logger.debug("RestTemplate: appel du service voiture pour le client {}", clientId);
        
        long startTime = System.currentTimeMillis();
        
        String url = SERVICE_URL + clientId;
        Car car = restTemplate.getForObject(url, Car.class);
        
        long duration = System.currentTimeMillis() - startTime;
        logger.info("RestTemplate: réponse reçue en {}ms pour client {}", duration, clientId);
        
        return car;
    }
}

