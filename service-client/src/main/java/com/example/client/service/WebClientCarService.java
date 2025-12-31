package main.java.com.example.client.service;

import com.example.client.model.Car;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service utilisant WebClient pour appeler le Service Voiture.
 * 
 * WebClient est le client réactif de Spring WebFlux.
 * Dans ce lab, il est utilisé en mode synchrone avec block() 
 * pour comparer à armes égales avec RestTemplate et Feign.
 * 
 * Avantages de WebClient:
 * - API moderne et fluide
 * - Support natif de la programmation réactive
 * - Meilleure gestion de la mémoire sous forte charge
 */
@Service
public class WebClientCarService {

    private static final Logger logger = LoggerFactory.getLogger(WebClientCarService.class);
    
    private static final String SERVICE_URL = "http://SERVICE-VOITURE/api/cars/byClient/";

    private final WebClient webClient;

    /**
     * Constructor avec WebClient.Builder load-balanced.
     * @LoadBalanced permet la résolution du nom de service via Eureka/Consul.
     * 
     * @param webClientBuilder builder configuré
     */
    public WebClientCarService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(SERVICE_URL).build();
    }

    /**
     * Récupérer la voiture d'un client via WebClient (mode synchrone).
     * 
     * @param clientId ID du client
     * @return objet Car
     */
    public Car getCarByClient(Long clientId) {
        logger.debug("WebClient: appel du service voiture pour le client {}", clientId);
        
        long startTime = System.currentTimeMillis();
        
        // Utilisation de block() pour mode synchrone (comparaison équitable)
        Car car = webClient.get()
                .uri("/{clientId}", clientId)
                .retrieve()
                .bodyToMono(Car.class)
                .block();
        
        long duration = System.currentTimeMillis() - startTime;
        logger.info("WebClient: réponse reçue en {}ms pour client {}", duration, clientId);
        
        return car;
    }
}

