package com.example.resto.View;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.resto.ViewModel.ViewActivityViewModel;
import com.example.resto.databinding.ActivityListBinding;
import com.example.resto.model.Hero;
import com.google.android.material.snackbar.Snackbar;

public class ViewActivity extends AppCompatActivity implements HeroActionsListener {

    private ActivityListBinding binding;
    private ViewActivityViewModel viewModel;
    private HeroListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this, new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(ViewActivityViewModel.class)) {
                    return (T) new ViewActivityViewModel(getApplicationContext());
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get(ViewActivityViewModel.class);

        adapter = new HeroListAdapter(this);

        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
            binding.recyclerViewHeroes.setLayoutManager(new GridLayoutManager(this, 2));
        } else {
            binding.recyclerViewHeroes.setLayoutManager(new LinearLayoutManager(this));
        }

        binding.recyclerViewHeroes.setAdapter(adapter);

        viewModel.getHeroesList().observe(this, heroes -> adapter.submitList(heroes));

        viewModel.getDeleteResult().observe(this, success -> {
            if (success) {
                Snackbar.make(binding.getRoot(), "Hero deleted successfully", Snackbar.LENGTH_SHORT).show();
            } else {
                Snackbar.make(binding.getRoot(), "Failed to delete hero", Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void trainHero(long heroId, String newPowerLevel) {
        // Implement training logic here
        Toast.makeText(this, "Training hero...", Toast.LENGTH_SHORT).show();
        // You'll need to add a trainHero method to your ViewModel
    }

    @Override
    public void showHeroProfile(Hero hero) {
        new AlertDialog.Builder(this)
                .setTitle(hero.getName() + " - Profile")
                .setMessage("Class: " + hero.getHeroClass() + "\n" +
                        "Power Level: " + hero.getPowerLevel() + "\n" +
                        "Guild: " + hero.getGuild() + "\n" +
                        "Roles: " + getRolesString(hero))
                .setPositiveButton("OK", null)
                .show();
    }

    private String getRolesString(Hero hero) {
        StringBuilder roles = new StringBuilder();
        if (hero.isTank()) roles.append("Tank ");
        if (hero.isHealer()) roles.append("Healer ");
        if (hero.isDPS()) roles.append("DPS ");
        return roles.toString().trim();
    }

    @Override
    public void deleteHero(Hero hero) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Hero")
                .setMessage("Are you sure you want to delete " + hero.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> viewModel.deleteHero(hero.getId()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void updateHero(long id) {
        Intent intent = new Intent(this, UpdateActivity.class);
        intent.putExtra("hero_id", id);
        startActivity(intent);
    }
}