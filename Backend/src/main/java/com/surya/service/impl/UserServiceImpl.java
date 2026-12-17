package com.surya.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.surya.config.JwtProvider;
import com.surya.exception.UserException;
import com.surya.modal.User;
import com.surya.repository.UserRepository;
import com.surya.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public User findUserProfileByJwt(String jwt) throws UserException {

        String email = JwtProvider.getEmailFromToken(jwt);

        return findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws UserException {

        User user = userRepository.findByEmail(email);

        if(user == null) {
            throw new UserException("User Not Found With Email : "+ email);
        }

        
        return user;
    }

    @Override
    public User findUserById(Long userId) throws UserException {
        
        Optional<User> optionalUser = userRepository.findById(userId);
        
        if(optionalUser.isEmpty()) {
            throw new UserException("User Not Found With User ID : "+ userId);
        }
 
        return optionalUser.get();
    }

    @Override
    public User updateUsersProjectSize(User user, int number) {
        
        user.setProjectSize(user.getProjectSize() + number);

        return userRepository.save(user);
    }

}
