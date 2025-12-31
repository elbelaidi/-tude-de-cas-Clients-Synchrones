package main.java.com.example.client.service;

import com.example.client.feign.CarFeignClient;
import com.example.client.model.Car;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service utilisant Feign Client pour appeler le Service Voiture.
 * 
 * Feign est un client déclaratif qui réduit fortement le code :
 * - Pas de build d'URL manuel
 * - Pas de logique HTTP bas niveau
 * - Code très lisible et maintenable
 */
@Service
public class FeignCarService {

    private static final Logger logger = LoggerFactory.getLogger(FeignCarService.class);
    
    private final CarFeignClient carFeignClient;

    /**
     * Constructor avec injection du Feign Client.
     * Le FeignClient est créé automatiquement par Spring Cloud.
     * 
     * @param carFeignClient interface Feign déclarative
     */
    public FeignCarService(CarFeignClient carFeignClient) {
        this.carFeignClient = carFeignClient;
    }

    /**
     * Récupérer la voiture d'un client via Feign.
     * 
     * @param clientId ID du client
     * @return objet Car
     */
    public Car getCarByClient(Long clientId) {
        logger.debug("Feign: appel du service voiture pour le client {}", clientId);
        
        long startTime = System.currentTimeMillis();
        
        Car car = carFeignClient.getCarByClient(clientId);
        
        long duration = System.currentTimeMillis() - startTime;
        logger.info("Feign: réponse reçue en {}ms pour client {}", duration, clientId);
        
        return car;
    }
}

