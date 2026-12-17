package com.surya.service;

import com.surya.exception.UserException;
import com.surya.modal.User;

public interface UserService {

    User findUserProfileByJwt(String jwt) throws UserException;

    User findUserByEmail(String email) throws UserException;

    User findUserById(Long userId) throws UserException;


    User updateUsersProjectSize(User user, int number);  // Increase / Decrease Project Size
    
} 
