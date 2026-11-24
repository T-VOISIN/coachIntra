package fr.com.coach.user.repository;

import fr.com.coach.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès à la table users.
 * JpaRepository<User, Long> : entité gérée = User, type de son id = Long.
 * Spring Data génère l'implémentation au démarrage : save(), findById(), findAll(), deleteById()...
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring déduit la requête du nom de la méthode :
    // SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);
}
