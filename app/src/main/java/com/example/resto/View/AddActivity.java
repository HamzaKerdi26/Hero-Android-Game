package com.example.resto.View;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.resto.R;
import com.example.resto.ViewModel.AddActivityViewModel;
import com.example.resto.databinding.ActivityAddBinding;
import com.example.resto.databinding.FormLayoutBinding; // Add this import
import com.example.resto.model.Hero;

public class AddActivity extends AppCompatActivity {

    private ActivityAddBinding binding;
    private FormLayoutBinding formBinding; // Add this
    private AddActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Get form binding from included layout
        formBinding = FormLayoutBinding.bind(binding.formFields.getRoot());

        viewModel = new ViewModelProvider(this, new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(AddActivityViewModel.class)) {
                    return (T) new AddActivityViewModel(getApplicationContext());
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        }).get(AddActivityViewModel.class);

        viewModel.getAddResult().observe(this, success -> {
            if (success) {
                Toast.makeText(this, "Hero recruited", Toast.LENGTH_SHORT).show();
                resetForm();
            }
        });

        binding.buttonAdd.setOnClickListener(v -> addHero());
    }

    private void addHero() {
        // Use formBinding to access fields in form_layout.xml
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
        viewModel.addHero(hero);
    }

    private void resetForm() {
        formBinding.editTextName.setText("");
        formBinding.editTextClass.setText("");
        formBinding.editTextPowerLevel.setText("");
        formBinding.editTextGuild.setText("");
        formBinding.checkBoxTank.setChecked(false);
        formBinding.checkBoxHealer.setChecked(false);
        formBinding.checkBoxDPS.setChecked(false);
        formBinding.editTextName.requestFocus();
    }
}