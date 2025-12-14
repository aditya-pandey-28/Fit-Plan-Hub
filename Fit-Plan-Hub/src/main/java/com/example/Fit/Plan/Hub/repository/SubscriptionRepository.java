package com.example.Fit.Plan.Hub.repository;

import com.example.Fit.Plan.Hub.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    boolean existsByUserIdAndPlanId(Long userId, Long planId);
}