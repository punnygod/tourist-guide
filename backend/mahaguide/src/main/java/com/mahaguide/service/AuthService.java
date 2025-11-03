package com.mahaguide.service;

import com.mahaguide.model.User;
import com.mahaguide.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder bCrypt;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
        this.bCrypt = new BCryptPasswordEncoder();
    }

    public boolean verifyCredentials(String email, String rawPassword) {
        return userRepo.findByEmail(email)
                .map(user -> bCrypt.matches(rawPassword, user.getPasswordHash()))
                .orElse(false);
    }

    public Optional<User> findByEmail(String email) {
        return userRepo.findByEmail(email);
    }

    public User registerUser(String name, String email, String rawPassword) {
        if (userRepo.existsByEmail(email)) {
            throw new RuntimeException("Email already in use");
        }

        String hashedPassword = bCrypt.encode(rawPassword);
        User newUser = new User(name, email, hashedPassword);
        return userRepo.save(newUser);
    }
}
