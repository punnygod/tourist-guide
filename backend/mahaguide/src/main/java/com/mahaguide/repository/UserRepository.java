package com.mahaguide.repository;

import com.mahaguide.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Use email as the unique identifier now
    Optional<User> findByEmail(String email);

    // To check if a user already exists (useful for signup validation)
    boolean existsByEmail(String email);
}
