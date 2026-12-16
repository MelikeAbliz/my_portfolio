package com.melike.qa.spring_boot_qa_automation.service;

import com.melike.qa.spring_boot_qa_automation.entity.User;
import com.melike.qa.spring_boot_qa_automation.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }
}