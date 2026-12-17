package com.surya.service.impl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.surya.exception.InvitationException;
import com.surya.modal.Invitation;
import com.surya.repository.InvitationRepository;
import com.surya.service.EmailService;
import com.surya.service.InvitationService;

import jakarta.mail.MessagingException;


@Service
public class InvitationServiceImpl implements InvitationService {

    @Autowired
    private InvitationRepository invitationRepository;

    @Autowired
    private EmailService emailService;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Override
    public void sendInvitation(String email, Long projectId) throws MessagingException {
       
        String invitationToken = UUID.randomUUID().toString();

        Invitation invitation = new Invitation();

        invitation.setEmail(email);
        invitation.setProjectId(projectId);
        invitation.setToken(invitationToken);

        invitationRepository.save(invitation);

        // Send Email
        String invitationLink = frontendUrl + "/accept_invitation?token=" + invitationToken;
        emailService.sendEmailWithToken(email, invitationLink);
        
    }


    @Override
    public Invitation acceptInvitation(String token, Long userId) throws InvitationException {

        Invitation invitation = invitationRepository.findByToken(token);
        
        if(invitation == null) {
            throw new InvitationException("Invalid Invitation Token");
        }

        return invitation;
    }

    @Override
    public String getTokenByUserMail(String userEmail) {

        Invitation invitation = invitationRepository.findByEmail(userEmail);

        
        return invitation.getToken();
    }

    @Override
    public void deleteToken(String token) throws InvitationException {
        Invitation invitation = invitationRepository.findByToken(token);

        if (invitation == null) {
            throw new InvitationException("Invitation Not Found With Token : "+token);
        }

        invitationRepository.delete(invitation);
    }

}
