package main.java.com.example.client.controller;

import com.example.client.model.Car;
import com.example.client.service.FeignCarService;
import com.example.client.service.RestTemplateCarService;
import com.example.client.service.WebClientCarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur REST du Service Client.
 * Expose 3 endpoints pour tester chaque méthode d'appel HTTP.
 * 
 * Chaque endpoint appelle le Service Voiture via une méthode différente
 * et renvoie la réponse reçue.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);

    private final RestTemplateCarService restTemplateCarService;
    private final FeignCarService feignCarService;
    private final WebClientCarService webClientCarService;

    public ClientController(
            RestTemplateCarService restTemplateCarService,
            FeignCarService feignCarService,
            WebClientCarService webClientCarService) {
        this.restTemplateCarService = restTemplateCarService;
        this.feignCarService = feignCarService;
        this.webClientCarService = webClientCarService;
    }

    /**
     * Endpoint de santé (health check).
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "service-client");
        return status;
    }

    /**
     * Appel du Service Voiture via RestTemplate.
     * 
     * @param id ID du client
     * @return objet Car
     */
    @GetMapping("/{id}/car/rest")
    public Car getCarByRestTemplate(@PathVariable Long id) {
        logger.info("REST endpoint appelé pour client {}", id);
        return restTemplateCarService.getCarByClient(id);
    }

    /**
     * Appel du Service Voiture via Feign Client.
     * 
     * @param id ID du client
     * @return objet Car
     */
    @GetMapping("/{id}/car/feign")
    public Car getCarByFeign(@PathVariable Long id) {
        logger.info("FEIGN endpoint appelé pour client {}", id);
        return feignCarService.getCarByClient(id);
    }

    /**
     * Appel du Service Voiture via WebClient.
     * 
     * @param id ID du client
     * @return objet Car
     */
    @GetMapping("/{id}/car/webclient")
    public Car getCarByWebClient(@PathVariable Long id) {
        logger.info("WEBCLIENT endpoint appelé pour client {}", id);
        return webClientCarService.getCarByClient(id);
    }
}

