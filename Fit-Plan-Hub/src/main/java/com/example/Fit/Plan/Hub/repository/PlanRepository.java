package com.example.Fit.Plan.Hub.repository;

import com.example.Fit.Plan.Hub.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Long> {
}