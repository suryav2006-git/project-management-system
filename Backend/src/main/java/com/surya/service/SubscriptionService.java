package com.surya.service;

import org.springframework.stereotype.Service;

import com.surya.exception.SubscriptionException;
import com.surya.modal.PlanType;
import com.surya.modal.Subscription;
import com.surya.modal.User;

@Service
public interface SubscriptionService {

    Subscription createSubscription(User user);


    Subscription getUsersSubscription(Long userId) throws SubscriptionException;


    Subscription upgradeSubscription(Long userId, PlanType planType);

    boolean isValid(Subscription subscription);


}
