package com.surya.service.impl;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.surya.exception.SubscriptionException;
import com.surya.modal.PlanType;
import com.surya.modal.Subscription;
import com.surya.modal.User;
import com.surya.repository.SubscriptionRepository;
import com.surya.service.SubscriptionService;
import com.surya.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService{

    private final UserService userService;
    private final SubscriptionRepository subscriptionRepository;

    @Override
    public Subscription createSubscription(User user) {

        Subscription subscription =  new Subscription();  

        subscription.setUser(user);
        subscription.setSubscriptionStartDate(LocalDate.now());
        subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(12));    // Free At Begining
        subscription.setIsValid(true);
        subscription.setPlanType(PlanType.FREE);
        

        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription getUsersSubscription(Long userId) throws SubscriptionException {
        
        Subscription subscription = subscriptionRepository.findByUserId(userId);

        if(!isValid(subscription)) {
            subscription.setPlanType(PlanType.FREE);
            subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(12));
            subscription.setSubscriptionStartDate(LocalDate.now());
        }

        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription upgradeSubscription(Long userId, PlanType planType) {
        
        Subscription subscription = subscriptionRepository.findByUserId(userId);

        subscription.setPlanType(planType);
        subscription.setSubscriptionStartDate(LocalDate.now());

        if(planType.equals(PlanType.ANNUALLY)) {
            subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(12));
        }
        else {
            subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(1));
        }
        
        return subscriptionRepository.save(subscription);
    }

    @Override
    public boolean isValid(Subscription subscription) {

        if(subscription.getPlanType().equals(PlanType.FREE)) {
            return true;
        }

        LocalDate endDate = subscription.getSubscriptionEndDate();
        LocalDate currentDate = LocalDate.now();
        

        return endDate.isAfter(currentDate) || endDate.isEqual(currentDate);
    }

}
