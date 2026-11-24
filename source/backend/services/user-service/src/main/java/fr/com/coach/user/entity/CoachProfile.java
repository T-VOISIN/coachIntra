package fr.com.coach.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * Les informations professionnelles d'un coach, nécessaires pour facturer.
 * Rempli par le coach après avoir accepté son invitation.
 */
@Entity
@Table(name = "coach_profile")
public class CoachProfile {

    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(length = 14)
    private String siret;

    @Column(length = 34)
    private String iban;

    @Embedded
    private Address address;

    @Column(name = "hourly_rate", precision = 10, scale = 2)
    private BigDecimal hourlyRate;
}
