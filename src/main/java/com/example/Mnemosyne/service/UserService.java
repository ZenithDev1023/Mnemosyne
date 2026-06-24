package com.example.Mnemosyne.service;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
}
