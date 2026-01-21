package com.example.resto.ViewModel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.resto.model.HeroFactory;
import com.example.resto.model.Hero;
import com.example.resto.model.HeroRepository;

import java.util.List;

public class ViewActivityViewModel extends ViewModel {

    private final HeroRepository repository;
    private final MutableLiveData<Boolean> deleteResult;

    public ViewActivityViewModel(Context context) {
        repository = HeroFactory.getDefaultRepository(context);
        deleteResult = new MutableLiveData<>();
    }

    public LiveData<List<Hero>> getHeroesList() {
        return repository.getHeroesList();
    }

    public LiveData<Boolean> getDeleteResult() {
        return deleteResult;
    }

    public void deleteHero(long id) {
        boolean success = repository.delete(id);
        deleteResult.setValue(success);
    }
}