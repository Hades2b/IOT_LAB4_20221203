package com.example.iot_lab4.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.iot_lab4.R;
import com.example.iot_lab4.entity.Receta;
import com.example.iot_lab4.entity.RecetaResponse;
import com.example.iot_lab4.retrofitHelpers.MealDBService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RecetasFragment extends Fragment {

    private EditText etMealId;
    private ImageButton btnBuscarReceta;
    
    private TextView tvNombrePlato;
    private TextView tvCategoriaArea;
    private TextView tvIngredientes;
    private TextView tvInstrucciones;

    private String mealIdArg = "";
    private MealDBService mealDBService;

    public RecetasFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_recetas, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            mealIdArg = getArguments().getString("mealId", "");
        }

        etMealId = view.findViewById(R.id.etMealId);
        btnBuscarReceta = view.findViewById(R.id.btnBuscarReceta);
        
        tvNombrePlato = view.findViewById(R.id.tvNombrePlato);
        tvCategoriaArea = view.findViewById(R.id.tvCategoriaArea);
        tvIngredientes = view.findViewById(R.id.tvIngredientes);
        tvInstrucciones = view.findViewById(R.id.tvInstrucciones);

        createRetrofitService();

        if (!mealIdArg.isEmpty()) {
            etMealId.setText(mealIdArg);
            buscarReceta(mealIdArg);
        }

        btnBuscarReceta.setOnClickListener(v -> {
            String id = etMealId.getText().toString();
            if (!id.isEmpty()) {
                buscarReceta(id);
            }
        });
    }

    private void createRetrofitService() {
        mealDBService = new Retrofit.Builder()
                .baseUrl("https://www.themealdb.com/api/json/v1/1/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(MealDBService.class);
    }

    private void buscarReceta(String id) {
        mealDBService.getMealById(id).enqueue(new Callback<RecetaResponse>() {
            @Override
            public void onResponse(Call<RecetaResponse> call, Response<RecetaResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getMeals() != null) {
                    List<Receta> recetas = response.body().getMeals();
                    if (!recetas.isEmpty()) {
                        Receta receta = recetas.get(0);
                        mostrarDetalle(receta);
                    } else {
                        Toast.makeText(getContext(), "Receta no encontrada", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Error al obtener receta", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RecetaResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("RecetasFragment", "onFailure", t);
            }
        });
    }
    
    private void mostrarDetalle(Receta receta) {
        tvNombrePlato.setText(receta.getStrMeal());
        tvCategoriaArea.setText(receta.getStrCategory() + " | " + receta.getStrArea());

        String ingredientes = "- " + receta.getStrIngredient1() + "\n" +
                "- " + receta.getStrIngredient2() + "\n" +
                "- " + receta.getStrIngredient3() + "\n";
        
        tvIngredientes.setText(ingredientes);
        tvInstrucciones.setText(receta.getStrInstructions());
    }
}
