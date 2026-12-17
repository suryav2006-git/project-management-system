package com.surya.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.surya.exception.ChatException;
import com.surya.modal.Chat;
import com.surya.repository.ChatRepository;
import com.surya.service.ChatService;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Override
    public Chat createChat(Chat chat) throws ChatException {
        return chatRepository.save(chat);
    }

    
}
