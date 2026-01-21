package com.example.resto.View;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.resto.R;
import com.example.resto.ViewModel.MainActivityViewModel;
import com.example.resto.databinding.ActivityHomeBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityHomeBinding binding;
    private MainActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ✅ ViewModel with Context
        viewModel = new ViewModelProvider(this, new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(MainActivityViewModel.class)) {
                    return (T) new MainActivityViewModel(getApplicationContext());
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get(MainActivityViewModel.class);

        viewModel.getLiveHeroesCounter().observe(this, counter -> {
            String totalText = getString(R.string.total_heroes, counter);
            binding.textViewTotal.setText(totalText);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_home) {
            return true;
        } else if (id == R.id.menu_add) {
            Intent intent = new Intent(this, AddActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_view) {
            Intent intent = new Intent(this, ViewActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}