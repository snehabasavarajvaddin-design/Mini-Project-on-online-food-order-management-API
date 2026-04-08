package com.example.food.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String placeOrder(int foodId) {
        return "Order placed successfully for Food ID: " + foodId;
    }
}