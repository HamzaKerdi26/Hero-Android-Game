package com.example.resto.ViewModel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.resto.model.HeroFactory;
import com.example.resto.model.HeroRepository;

public class MainActivityViewModel extends ViewModel {

    private final HeroRepository repository;

    public MainActivityViewModel(Context context) {
        repository = HeroFactory.getDefaultRepository(context);
    }

    public LiveData<Integer> getLiveHeroesCounter() {
        return repository.getLiveHeroesCounter();
    }
}