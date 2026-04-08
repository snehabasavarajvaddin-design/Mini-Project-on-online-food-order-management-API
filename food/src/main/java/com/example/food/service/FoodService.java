package com.example.food.service;

import com.example.food.model.Food;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FoodService {

    private List<Food> foodList = new ArrayList<>();

    public FoodService() {
        foodList.add(new Food(1, "Pizza", 200));
        foodList.add(new Food(2, "Burger", 120));
        foodList.add(new Food(3, "Pasta", 150));
    }

    public List<Food> getAllFoods() {
        return foodList;
    }

    public Food getFoodById(int id) {
        for (Food food : foodList) {
            if (food.getId() == id) {
                return food;
            }
        }
        return null;
    }
}