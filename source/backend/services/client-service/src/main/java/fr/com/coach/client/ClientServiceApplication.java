package fr.com.coach.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de client-service.
 * Placée à la racine du package fr.com.coach.client pour que Spring trouve
 * toutes les classes des sous-packages (controller, service, repository...).
 */
@SpringBootApplication
public class ClientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }
}
