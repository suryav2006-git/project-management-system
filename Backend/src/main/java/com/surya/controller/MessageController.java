package com.surya.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surya.exception.ChatException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Chat;
import com.surya.modal.Message;
import com.surya.request.CreateMessageRequest;
import com.surya.service.MessageService;
import com.surya.service.ProjectService;
import com.surya.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;
    private final UserService userService;
    private final ProjectService projectService;


    @PostMapping("/send")
    public ResponseEntity<Message> sendMessage(
        @RequestBody CreateMessageRequest request
    ) throws ChatException, UserException {

        userService.findUserById(request.getSenderId());

        Chat chat = projectService.getProjectById(request.getProjectId()).getChat();

        if(chat == null) {
            throw new ChatException("Chat Not Found");
        }

        Message sentMessage = messageService.sendMessage(
            request.getSenderId(), request.getProjectId(), request.getContent());


        return new ResponseEntity<>(sentMessage, HttpStatus.OK);
    }


    @GetMapping("/chat/{projectId}")
    public ResponseEntity<List<Message>> getMessagesByProjectId(
        @PathVariable Long projectId
    ) throws ProjectException, ChatException {

        List<Message> messages = messageService.getMessagesByProjectId(projectId); 

        return new ResponseEntity<>(messages, HttpStatus.OK);
    } 





}
