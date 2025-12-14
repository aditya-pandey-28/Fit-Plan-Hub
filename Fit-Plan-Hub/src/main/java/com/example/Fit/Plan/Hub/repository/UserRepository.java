package com.example.Fit.Plan.Hub.repository;

import com.example.Fit.Plan.Hub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}