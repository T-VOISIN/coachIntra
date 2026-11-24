package fr.com.coach.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@AllArgsConstructor 
@NoArgsConstructor 
@Builder
@Entity
@Table(name = "users") // "user" est un mot réservé dans plusieurs bases de données
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL génère l'id (AUTO_INCREMENT)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    // Mot de passe chiffré (BCrypt), jamais en clair.
    // Nullable : un coach invité n'a pas encore choisi son mot de passe.
    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated(EnumType.STRING) // stocke "ADMIN" / "COACH" en texte, pas 0 / 1
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;
}
