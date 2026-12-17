package com.surya.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.surya.service.EmailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService  {


    @Autowired
    private JavaMailSender javaMailSender;


    @Override
    public void sendEmailWithToken(String userEmail, String link) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");

        String subject = "Join Project Team Invitation";
        String text = "Click The Link To Join The Project Team"+ link;

        helper.setSubject(subject);
        helper.setText(text,true );
        helper.setTo(userEmail);

        try {
            
            javaMailSender.send(mimeMessage);

        } catch (MailSendException e) {
            throw new MailSendException("Failed To Send Email") ;
        }

    }

}
