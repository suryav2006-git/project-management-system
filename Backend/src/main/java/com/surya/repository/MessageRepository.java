package com.surya.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.surya.modal.Message;


@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {


    List<Message> findByChatIdOrderByCreatedAtAsc(Long chatId);


}
