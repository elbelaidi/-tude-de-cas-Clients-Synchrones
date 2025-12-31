package com.example.voiture.controller;

import com.example.voiture.model.Car;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Contrôleur REST pour l'API des voitures.
 * Endpoint principal : récupérer la voiture d'un client.
 */
@RestController
@RequestMapping("/api/cars")
public class CarController {

    private static final Logger logger = LoggerFactory.getLogger(CarController.class);
    
    private final Random random = new Random();

    // Base de données simulée en mémoire
    private static final Map<Long, Car> CAR_DATABASE = new HashMap<>();

    static {
        // Initialisation des données de test
        for (long i = 1; i <= 100; i++) {
            CAR_DATABASE.put(i, new Car(
                i,
                getRandomMarque((int) i),
                getRandomModele((int) i),
                i
            ));
        }
    }

    private static String getRandomMarque(int index) {
        String[] marques = {"Toyota", "Peugeot", "Renault", "Citroën", "Volkswagen", 
                           "Ford", "BMW", "Mercedes", "Audi", "Tesla"};
        return marques[index % marques.length];
    }

    private static String getRandomModele(int index) {
        String[] modeles = {"Yaris", "208", "Clio", "C3", "Golf", 
                           "Focus", "Serie 3", "Classe A", "A4", "Model 3"};
        return modeles[index % modeles.length];
    }

    @Value("${app.delay-ms:0}")
    private int delayMs;

    /**
     * Récupérer la voiture d'un client par son ID.
     * 
     * @param clientId ID du client
     * @return JSON de la voiture
     */
    @GetMapping("/byClient/{clientId}")
    public Car getCarByClient(@PathVariable Long clientId) {
        logger.info("Récupération de la voiture pour le client {}", clientId);
        
        // Simuler un temps de traitement (optionnel mais utile pour les tests)
        if (delayMs > 0) {
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        Car car = CAR_DATABASE.getOrDefault(clientId, 
            new Car(clientId, "Toyota", "Yaris", clientId));
        
        logger.info("Voiture retournée : {}", car);
        return car;
    }

    /**
     * Endpoint de santé (health check).
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "service-voiture");
        return status;
    }

    /**
     * Endpoint avec latence variable pour tests avancés.
     */
    @GetMapping("/byClient/{clientId}/variable-latency")
    public Car getCarWithVariableLatency(@PathVariable Long clientId) {
        // Latence variable entre 10ms et 100ms
        int variableDelay = 10 + random.nextInt(90);
        try {
            Thread.sleep(variableDelay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return CAR_DATABASE.getOrDefault(clientId, 
            new Car(clientId, "Toyota", "Yaris", clientId));
    }
}

