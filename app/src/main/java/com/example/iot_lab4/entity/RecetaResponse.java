package com.example.iot_lab4.entity;

import java.util.List;

public class RecetaResponse {
    private List<Receta> meals;

    public List<Receta> getMeals() {
        return meals;
    }

    public void setMeals(List<Receta> meals) {
        this.meals = meals;
    }
}
