package com.bhuvanesh.job_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhuvanesh.job_tracker.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
