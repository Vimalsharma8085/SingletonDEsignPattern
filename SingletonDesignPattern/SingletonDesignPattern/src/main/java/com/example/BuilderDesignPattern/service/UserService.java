package com.example.BuilderDesignPattern.service;

import com.example.BuilderDesignPattern.exception.UserNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    public String getUserById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("User ID must be positive");
        } else if (id != 1) {
            throw new UserNotFoundException("User not found with ID: " + id);
        }
        return "User with ID " + id;
    }
}
