package fr.com.coach.user.service;

import org.springframework.stereotype.Service;

import fr.com.coach.user.repository.UserRepository;

@Service 
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String email, String firstName, String lastName, Role role) {
        User newUser = 
    }   

}
