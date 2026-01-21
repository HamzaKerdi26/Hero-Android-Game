package com.example.resto.View;

import android.content.Context;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.resto.databinding.ActivityUpdateBinding;
import com.example.resto.databinding.FormLayoutBinding; // Add this import
import com.example.resto.model.Hero;
import com.example.resto.ViewModel.UpdateActivityViewModel;
import com.google.android.material.snackbar.Snackbar;

public class UpdateActivity extends AppCompatActivity {

    private ActivityUpdateBinding binding;
    private FormLayoutBinding formBinding; // Add this
    private UpdateActivityViewModel viewModel;
    private long heroId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityUpdateBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Get form binding from included layout
        formBinding = FormLayoutBinding.bind(binding.formFields.getRoot());

        viewModel = new ViewModelProvider(this, new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(UpdateActivityViewModel.class)) {
                    return (T) new UpdateActivityViewModel(getApplicationContext());
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get(UpdateActivityViewModel.class);

        heroId = getIntent().getLongExtra("hero_id", -1);
        if (heroId == -1) {
            Toast.makeText(this, "Error: Hero not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        viewModel.loadHero(heroId);

        viewModel.getHero().observe(this, hero -> {
            if (hero != null) {
                fillForm(hero);
            }
        });

        viewModel.getUpdateResult().observe(this, success -> {
            if (success) {
                Toast.makeText(this, "Hero updated successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Snackbar.make(binding.getRoot(), "Failed to update hero", Snackbar.LENGTH_SHORT).show();
            }
        });

        binding.buttonUpdate.setOnClickListener(v -> updateHero());
    }

    private void fillForm(Hero hero) {
        formBinding.editTextName.setText(hero.getName());
        formBinding.editTextClass.setText(hero.getHeroClass());
        formBinding.editTextPowerLevel.setText(hero.getPowerLevel());
        formBinding.editTextGuild.setText(hero.getGuild());
        formBinding.checkBoxTank.setChecked(hero.isTank());
        formBinding.checkBoxHealer.setChecked(hero.isHealer());
        formBinding.checkBoxDPS.setChecked(hero.isDPS());
    }

    private void updateHero() {
        String name = formBinding.editTextName.getText().toString().trim();
        String heroClass = formBinding.editTextClass.getText().toString().trim();
        String powerLevel = formBinding.editTextPowerLevel.getText().toString().trim();
        String guild = formBinding.editTextGuild.getText().toString().trim();
        boolean tank = formBinding.checkBoxTank.isChecked();
        boolean healer = formBinding.checkBoxHealer.isChecked();
        boolean dps = formBinding.checkBoxDPS.isChecked();

        if (name.isEmpty() || heroClass.isEmpty() || powerLevel.isEmpty()) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Hero hero = new Hero(name, heroClass, powerLevel, guild, tank, healer, dps);
        viewModel.updateHero(heroId, hero);

        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
    }
}