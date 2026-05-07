package com.example.iot_lab4.retrofitHelpers;

import com.example.iot_lab4.entity.CategoriasResponse;
import com.example.iot_lab4.entity.PlatosResponse;
import com.example.iot_lab4.entity.RecetaResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MealDBService {
    @GET("categories.php")
    Call<CategoriasResponse> getCategories();

    @GET("filter.php")
    Call<PlatosResponse> getMealsByCategory(@Query("c") String category);

    @GET("filter.php")
    Call<PlatosResponse> getMealsByIngredient(@Query("i") String ingredient);

    @GET("lookup.php")
    Call<RecetaResponse> getMealById(@Query("i") String mealId);

    @GET("random.php")
    Call<RecetaResponse> getRandomMeal();
}
