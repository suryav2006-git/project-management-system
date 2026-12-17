package com.surya.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.surya.exception.ChatException;
import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Chat;
import com.surya.modal.Message;
import com.surya.modal.User;
import com.surya.repository.MessageRepository;
import com.surya.repository.UserRepository;
import com.surya.service.MessageService;
import com.surya.service.ProjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ProjectService projectService;


    @Override
    public Message sendMessage(Long senderId, Long projectId, String content)
            throws UserException, IssueException, ProjectException, ChatException {

        User sender = userRepository.findById(senderId)
                            .orElseThrow(
                                () -> new UserException("User Not Found With ID : "+ senderId)
                            );
        
        Chat chat = projectService.getProjectById(projectId).getChat();

        Message message = new Message();

        message.setChat(chat);
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());
        message.setSender(sender);

        Message savedMessage = messageRepository.save(message);

        chat.getMessages().add(savedMessage);

        return savedMessage;
    }

    @Override
    public List<Message> getMessagesByProjectId(Long projectId) throws ProjectException, ChatException {
        
        Chat chat = projectService.getChatByProjectId(projectId);

        List<Message> findByChatIdOrderByCreatedAtAsc = messageRepository.findByChatIdOrderByCreatedAtAsc(chat.getId());

        return findByChatIdOrderByCreatedAtAsc;
    }




}
