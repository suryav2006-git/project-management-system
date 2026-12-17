package com.surya.service;

import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;

@Service
public interface EmailService {

    void sendEmailWithToken(String userEmail, String link) throws MessagingException;
    
} 