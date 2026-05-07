package com.example.iot_lab4.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iot_lab4.R;
import com.example.iot_lab4.entity.Categoria;
import com.example.iot_lab4.entity.CategoriasResponse;
import com.example.iot_lab4.retrofitHelpers.MealDBService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CategoriasFragment extends Fragment {

    private RecyclerView recyclerView;

    MealDBService mealDBService;


    public CategoriasFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_categorias, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.rvCategorias);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        cargarCategorias();
    }

    public void createRetrofitService() {
        mealDBService = new Retrofit.Builder()
                .baseUrl("https://www.themealdb.com/api/json/v1/1/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(MealDBService.class);
    }

    private void cargarCategorias() {
        createRetrofitService();

        mealDBService.getCategories().enqueue(new Callback<CategoriasResponse>() {
            @Override
            public void onResponse(Call<CategoriasResponse> call, Response<CategoriasResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Categoria> listaCategorias = response.body().getCategories();

                    CategoriasAdapter adapter = new CategoriasAdapter(listaCategorias, categoria -> {
                        Bundle bundle = new Bundle();
                        bundle.putString("categoryName", categoria.getStrCategory());
                        if (getView() != null) {
                            Navigation.findNavController(getView()).navigate(R.id.platosFragment, bundle);
                        }
                    });
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(getContext(), "Error al obtener categorías", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<CategoriasResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Algo pasó: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("CategoriasFragment", "onFailure", t);
                t.printStackTrace();
            }
        });
    }
}