package fr.com.coach.user.service;

import org.springframework.stereotype.Service;

import fr.com.coach.user.repository.UserRepository;
import fr.com.coach.user.entity.*;

@Service 
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String email, String firstName, String lastName, Role role) {
        User newUser = User.builder()
                .email(email)
                .firstName(firstName)
                .lastName(lastName)
                .role(role)
                .status(UserStatus.INVITED) // pas encore de mot de passe : il est invité
                .build();

        return userRepository.save(newUser);
    }

}
