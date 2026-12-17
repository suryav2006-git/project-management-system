package com.surya.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.surya.modal.Subscription;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {


    Subscription findByUserId(Long userId);


}
