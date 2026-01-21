package com.example.resto.model;

import androidx.lifecycle.LiveData;
import java.util.List;

public interface HeroRepository {

    LiveData<List<Hero>> getHeroesList();

    LiveData<Integer> getLiveHeroesCounter();

    boolean addHero(Hero hero);

    boolean delete(long id);

    boolean deleteHero(long id); // Optional: for clarity if you want both methods

    boolean updateHero(long id, Hero updatedHero);

    Hero getHero(long id);
}