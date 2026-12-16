package com.surya.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.surya.modal.Chat;

public interface ChatRepository extends JpaRepository<Chat, Long>{

    

}
