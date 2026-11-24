package fr.com.coach.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de notification-service.
 * Placée à la racine du package fr.com.coach.notification pour que Spring trouve
 * toutes les classes des sous-packages (controller, service, repository...).
 */
@SpringBootApplication
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }
}
