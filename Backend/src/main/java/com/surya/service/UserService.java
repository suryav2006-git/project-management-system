package com.surya.service;

import com.surya.modal.User;

public interface UserService {

    User findUserProfileByJwt(String jwt) throws Exception;

    User findUserByEmail(String email) throws Exception;

    User findUserById(Long userId) throws Exception;


    User updateUsersProjectSize(User user, int number);  // Increase / Decrease Project Size
    
} 
