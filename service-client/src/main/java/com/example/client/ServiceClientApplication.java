package main.java.com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Application principale du Service Client.
 * Ce microservice consomme l'API Voiture avec 3 clients HTTP différents.
 * 
 * @EnableFeignClients active la prise en charge des clients Feign déclaratifs.
 */
@SpringBootApplication
@EnableFeignClients
public class ServiceClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceClientApplication.class, args);
    }
}

