package fr.com.coach.billing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de billing-service.
 * Placée à la racine du package fr.com.coach.billing pour que Spring trouve
 * toutes les classes des sous-packages (controller, service, repository...).
 */
@SpringBootApplication
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }
}
