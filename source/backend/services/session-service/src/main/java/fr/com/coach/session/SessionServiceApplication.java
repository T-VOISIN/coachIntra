package fr.com.coach.session;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de session-service.
 * Placée à la racine du package fr.com.coach.session pour que Spring trouve
 * toutes les classes des sous-packages (controller, service, repository...).
 */
@SpringBootApplication
public class SessionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SessionServiceApplication.class, args);
    }
}
