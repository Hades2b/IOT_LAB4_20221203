package com.example.iot_lab4.fragment;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.entity.Plato;
import com.example.iot_lab4.entity.PlatosResponse;
import com.example.iot_lab4.retrofitHelpers.MealDBService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class PlatosFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText etSearchIngredient;
    private ImageButton btnBuscarPlato;
    private String categoryName = "";

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private float lastX, lastY, lastZ;
    private boolean isFirstRead = true;

    private MealDBService mealDBService;

    public PlatosFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_platos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            categoryName = getArguments().getString("categoryName", "");
        }

        etSearchIngredient = view.findViewById(R.id.etSearchIngredient);
        btnBuscarPlato = view.findViewById(R.id.btnBuscarPlato);
        recyclerView = view.findViewById(R.id.rvPlatos);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        createRetrofitService();

        if (!categoryName.isEmpty()) {
            etSearchIngredient.setText(categoryName);
            cargarPlatosPorCategoria(categoryName);
        }

        btnBuscarPlato.setOnClickListener(v -> {
            String ingredient = etSearchIngredient.getText().toString();
            if (!ingredient.isEmpty()) {
                cargarPlatosPorIngrediente(ingredient);
            }
        });

        if (getActivity() != null) {
            sensorManager = (SensorManager) getActivity().getSystemService(Context.SENSOR_SERVICE);
            if (sensorManager != null) {
                accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            }
        }
    }

    private void createRetrofitService() {
        mealDBService = new Retrofit.Builder()
                .baseUrl("https://www.themealdb.com/api/json/v1/1/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(MealDBService.class);
    }

    private void cargarPlatosPorCategoria(String category) {
        Log.e("PlatosFragment", "Busqueda por categoria: " + category);
        mealDBService.getMealsByCategory(category).enqueue(new Callback<PlatosResponse>() {
            @Override
            public void onResponse(Call<PlatosResponse> call, Response<PlatosResponse> response) {
                manejarRespuestaPlatos(response);
            }

            @Override
            public void onFailure(Call<PlatosResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("PlatosFragment", "onFailure", t);
            }
        });
    }

    private void cargarPlatosPorIngrediente(String ingredient) {
        Log.e("PlatosFragment", "Busqueda por Ingrediente: " + ingredient);
        mealDBService.getMealsByIngredient(ingredient).enqueue(new Callback<PlatosResponse>() {
            @Override
            public void onResponse(Call<PlatosResponse> call, Response<PlatosResponse> response) {
                manejarRespuestaPlatos(response);
            }

            @Override
            public void onFailure(Call<PlatosResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void manejarRespuestaPlatos(Response<PlatosResponse> response) {
        if (response.isSuccessful() && response.body() != null && response.body().getMeals() != null) {
            List<Plato> listaPlatos = response.body().getMeals();
            PlatosAdapter adapter = new PlatosAdapter(listaPlatos, plato -> {
                Bundle bundle = new Bundle();
                bundle.putString("mealId", String.valueOf(plato.getIdMeal()));
                if (getView() != null) {
                    Navigation.findNavController(getView()).navigate(R.id.recetasFragment, bundle);
                }
            });
            recyclerView.setAdapter(adapter);
        } else {
            Toast.makeText(getContext(), "No se encontraron platos", Toast.LENGTH_SHORT).show();
            recyclerView.setAdapter(null);
        }
    }
}
