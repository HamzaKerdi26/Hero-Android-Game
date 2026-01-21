package com.example.resto.ViewModel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.resto.model.Hero;
import com.example.resto.model.HeroFactory;
import com.example.resto.model.HeroRepository;

public class UpdateActivityViewModel extends ViewModel {

    private final HeroRepository repository;
    private final MutableLiveData<Hero> heroLiveData;
    private final MutableLiveData<Boolean> updateResult;

    public UpdateActivityViewModel(Context context) {
        repository = HeroFactory.getDefaultRepository(context);
        heroLiveData = new MutableLiveData<>();
        updateResult = new MutableLiveData<>();
    }

    public LiveData<Hero> getHero() {
        return heroLiveData;
    }

    public void loadHero(long id) {
        Hero hero = repository.getHero(id);
        heroLiveData.setValue(hero);
    }

    public LiveData<Boolean> getUpdateResult() {
        return updateResult;
    }

    public void updateHero(long id, Hero updatedHero) {
        boolean success = repository.updateHero(id, updatedHero);
        updateResult.setValue(success);
    }
}