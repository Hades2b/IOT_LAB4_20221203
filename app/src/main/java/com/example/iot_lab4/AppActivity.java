package com.example.iot_lab4;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.graphics.Color;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

public class AppActivity extends AppCompatActivity {

    private NavController navController;
    private LinearLayout navCategorias, navPlatos, navRecetas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
        }

        navCategorias = findViewById(R.id.navCategorias);
        navPlatos = findViewById(R.id.navPlatos);
        navRecetas = findViewById(R.id.navRecetas);

        navCategorias.setOnClickListener(v -> {
            if (navController != null) navController.navigate(R.id.categoriasFragment);
            updateBottomNavSelection(navCategorias);
        });

        navPlatos.setOnClickListener(v -> {
            if (navController != null) navController.navigate(R.id.platosFragment);
            updateBottomNavSelection(navPlatos);
        });

        navRecetas.setOnClickListener(v -> {
            if (navController != null) navController.navigate(R.id.recetasFragment);
            updateBottomNavSelection(navRecetas);
        });
        
        if (navController != null) {
            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                int id = destination.getId();
                if (id == R.id.categoriasFragment) {
                    updateBottomNavSelection(navCategorias);
                } else if (id == R.id.platosFragment) {
                    updateBottomNavSelection(navPlatos);
                } else if (id == R.id.recetasFragment) {
                    updateBottomNavSelection(navRecetas);
                }
            });
        }
    }

    private void updateBottomNavSelection(LinearLayout selectedNav) {
        resetNavStyle(navCategorias);
        resetNavStyle(navPlatos);
        resetNavStyle(navRecetas);

        if (selectedNav != null) {
            ImageView icon = (ImageView) selectedNav.getChildAt(0);
            TextView label = (TextView) selectedNav.getChildAt(1);
            icon.setColorFilter(Color.parseColor("#000000")); // Active color
            label.setTextColor(Color.parseColor("#000000"));
        }
    }

    private void resetNavStyle(LinearLayout nav) {
        if (nav != null) {
            ImageView icon = (ImageView) nav.getChildAt(0);
            TextView label = (TextView) nav.getChildAt(1);
            icon.setColorFilter(Color.parseColor("#9AA3AF")); // Inactive color
            label.setTextColor(Color.parseColor("#9AA3AF"));
        }
    }
}