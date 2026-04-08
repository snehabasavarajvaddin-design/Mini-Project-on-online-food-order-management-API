package com.example.food.service;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final String USERNAME = "Sneha";
    private final String PASSWORD = "1234";

    public String login(String username, String password) {
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            return "Login Successful";
        }
        return "Invalid Credentials";
    }
}