package com.example.iot_lab4.entity;

import java.util.List;

public class PlatosResponse {
    private List<Plato> meals;

    public List<Plato> getMeals() {
        return meals;
    }

    public void setMeals(List<Plato> meals) {
        this.meals = meals;
    }
}
