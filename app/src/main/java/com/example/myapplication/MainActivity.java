package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        
        // Define top-level destinations for the bottom navigation
        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.HomeFragment, R.id.ProfileFragment)
                .build();

        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.bottomNavigation, navController);

        // Handle FAB click to navigate to Templates
        binding.fab.setOnClickListener(view -> {
            navController.navigate(R.id.TemplateFragment);
        });

        // Hide FAB and BottomNav when not on Home or Profile
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (destination.getId() == R.id.HomeFragment || destination.getId() == R.id.ProfileFragment) {
                binding.bottomNavigation.setVisibility(View.VISIBLE);
                binding.fab.setVisibility(destination.getId() == R.id.HomeFragment ? View.VISIBLE : View.GONE);
            } else {
                binding.bottomNavigation.setVisibility(View.GONE);
                binding.fab.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}