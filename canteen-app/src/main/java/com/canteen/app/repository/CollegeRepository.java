package com.canteen.app.repository;

import com.canteen.app.model.College;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CollegeRepository extends JpaRepository<College, Long> {

    // Case-insensitive check to prevent duplicate colleges
    Optional<College> findByNameIgnoreCase(String name);

    // Check duplicate name on creation
    boolean existsByNameIgnoreCase(String name);
}