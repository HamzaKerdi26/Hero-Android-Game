package com.example.resto.View;

import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.resto.R;
import com.example.resto.databinding.ListItemBinding;
import com.example.resto.model.Hero;

public class HeroViewHolder extends RecyclerView.ViewHolder {
    private ListItemBinding binding;

    public HeroViewHolder(ListItemBinding binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    public void bind(Hero hero, HeroActionsListener listener) {
        // Set hero data - EXACT IDs from your list_item.xml
        binding.textViewName.setText(hero.getName());
        binding.textViewClass.setText(hero.getHeroClass());
        binding.textViewPowerLevel.setText(hero.getPowerLevel());
        binding.textViewGuild.setText(hero.getGuild());

        // Update button text
        binding.buttonPowerLevel.setText("Train");
        binding.buttonGuild.setText("Profile");

        // Set role icons
        if (hero.isTank()) {
            binding.iconTank.setImageResource(R.drawable.ic_tank);
        } else {
            binding.iconTank.setImageResource(R.drawable.ic_tank_disabled);
        }

        if (hero.isHealer()) {
            binding.iconHealer.setImageResource(R.drawable.ic_healer);
        } else {
            binding.iconHealer.setImageResource(R.drawable.ic_healer_disabled);
        }

        if (hero.isDPS()) {
            binding.iconDPS.setImageResource(R.drawable.ic_dps);
        } else {
            binding.iconDPS.setImageResource(R.drawable.ic_dps_disabled);
        }

        // Set button click listeners
        binding.buttonPowerLevel.setOnClickListener(v -> {
            // Train action - increase power level
            String currentPower = hero.getPowerLevel();
            String newPower = increasePowerLevel(currentPower);
            listener.trainHero(hero.getId(), newPower);
        });

        binding.buttonGuild.setOnClickListener(v -> {
            // Profile action - show hero details
            listener.showHeroProfile(hero);
        });

        binding.buttonMenu.setOnClickListener(v -> {
            binding.drawerLayout.openDrawer(GravityCompat.END);
        });

        binding.navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.menu_edit) {
                listener.updateHero(hero.getId());
                binding.drawerLayout.closeDrawer(GravityCompat.END);
                return true;
            } else if (id == R.id.menu_delete) {
                listener.deleteHero(hero);
                binding.drawerLayout.closeDrawer(GravityCompat.END);
                return true;
            }
            return false;
        });
    }

    private String increasePowerLevel(String currentPower) {
        try {
            if (currentPower.startsWith("Level ")) {
                int level = Integer.parseInt(currentPower.replace("Level ", ""));
                return "Level " + (level + 1);
            }
            return currentPower + " +";
        } catch (Exception e) {
            return currentPower + "↑";
        }
    }
}