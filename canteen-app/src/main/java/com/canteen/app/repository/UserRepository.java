package com.canteen.app.repository;

import com.canteen.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Used for login authentication
    Optional<User> findByEmail(String email);

    // Check duplicate email on registration
    boolean existsByEmail(String email);
}