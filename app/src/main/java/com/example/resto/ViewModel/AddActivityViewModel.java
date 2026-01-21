package com.example.resto.ViewModel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.resto.model.HeroFactory;
import com.example.resto.model.Hero;
import com.example.resto.model.HeroRepository;

public class AddActivityViewModel extends ViewModel {

    private final HeroRepository repository;
    private final MutableLiveData<Boolean> addResult;

    public AddActivityViewModel(Context context) {
        repository = HeroFactory.getDefaultRepository(context);
        addResult = new MutableLiveData<>();
    }

    public void addHero(Hero hero) {
        boolean success = repository.addHero(hero);
        addResult.setValue(success);
    }

    public LiveData<Boolean> getAddResult() {
        return addResult;
    }
}