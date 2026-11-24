package fr.com.coach.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Une adresse postale. Ce n'est pas une table : avec @Embeddable,
 * ses champs deviennent des colonnes de la table de l'entité qui l'utilise.
 */
@Embeddable
public class Address {

    private String street;

    @Column(name = "zip_code")
    private String zipCode;

    private String city;
}
