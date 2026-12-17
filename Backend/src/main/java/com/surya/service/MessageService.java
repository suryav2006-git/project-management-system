package com.surya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.surya.exception.ChatException;
import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Message;

@Service
public interface MessageService {

    Message sendMessage(
        Long senderId, Long chatId, String content
    ) throws UserException, IssueException, ProjectException, ChatException;

    List<Message> getMessagesByProjectId(Long projectId) throws ProjectException, ChatException;  


}
