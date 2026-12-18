package com.surya.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.surya.exception.SubscriptionException;
import com.surya.exception.UserException;
import com.surya.modal.PlanType;
import com.surya.modal.Subscription;
import com.surya.modal.User;
import com.surya.service.SubscriptionService;
import com.surya.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    private final UserService userService;


    @GetMapping("/user")
    public ResponseEntity<Subscription> getUserSubscription(
        @RequestHeader("Authorization") String jwt
    ) throws UserException, SubscriptionException {

        User user = userService.findUserProfileByJwt(jwt);

        Subscription subscription = subscriptionService.getUsersSubscription(user.getId());

        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }


    @PatchMapping("/upgrade")
    public ResponseEntity<Subscription> upgradeSubscription(
        @RequestHeader("Authorization") String jwt,
        @RequestParam PlanType planType
    ) throws UserException, SubscriptionException  {

        User user = userService.findUserProfileByJwt(jwt);

        Subscription subscription = subscriptionService.upgradeSubscription(user.getId(), planType);

        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }


    





}
