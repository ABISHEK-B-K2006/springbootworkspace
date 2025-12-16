package com.abishek.learn.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.abishek.learn.model.User;
import com.abishek.learn.repository.UserRepository;
import com.abishek.learn.service.UserService;

public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {

        return userRepository.save(user);
      

    }

    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
       
    }

    @Override
    public User updateUserById(int id, User user) {
       Optional<User> existingUser = userRepository.findById(id);
       if(existingUser.isPresent())
       {
        User isUser= existingUser.get();
       }
    }

    @Override
    public void deleteUserById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteUserById'");
    }
      
    
}
