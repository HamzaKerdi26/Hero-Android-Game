package com.example.resto.View;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import com.example.resto.databinding.ListItemBinding;
import com.example.resto.model.Hero;

public class HeroListAdapter extends ListAdapter<Hero, HeroViewHolder> {

    private HeroActionsListener listener;

    public HeroListAdapter(HeroActionsListener listener) {
        super(new DiffUtil.ItemCallback<Hero>() {
            @Override
            public boolean areItemsTheSame(@NonNull Hero oldItem, @NonNull Hero newItem) {
                return oldItem.getId() == newItem.getId();
            }

            @Override
            public boolean areContentsTheSame(@NonNull Hero oldItem, @NonNull Hero newItem) {
                return oldItem.getName().equals(newItem.getName()) &&
                        oldItem.getHeroClass().equals(newItem.getHeroClass()) &&
                        oldItem.getPowerLevel().equals(newItem.getPowerLevel()) &&
                        oldItem.getGuild().equals(newItem.getGuild()) &&
                        oldItem.isTank() == newItem.isTank() &&
                        oldItem.isHealer() == newItem.isHealer() &&
                        oldItem.isDPS() == newItem.isDPS();
            }
        });
        this.listener = listener;
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ListItemBinding binding = ListItemBinding.inflate(inflater, parent, false);
        return new HeroViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroViewHolder holder, int position) {
        Hero hero = getItem(position);
        holder.bind(hero, listener);
    }
}