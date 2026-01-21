package com.example.resto.model;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.List;

public class HeroMemoryRepository implements HeroRepository {
    private static HeroMemoryRepository instance;
    private ArrayList<Hero> heroList;
    private MutableLiveData<List<Hero>> heroesLiveData;
    private MutableLiveData<Integer> heroesCounterLiveData;

    private HeroMemoryRepository() {
        heroList = new ArrayList<>();
        heroesLiveData = new MutableLiveData<>();
        heroesCounterLiveData = new MutableLiveData<>();

        heroesLiveData.setValue(new ArrayList<>(heroList));
        heroesCounterLiveData.setValue(0);
    }

    public static HeroMemoryRepository getInstance() {
        if (instance == null) {
            instance = new HeroMemoryRepository();
        }
        return instance;
    }

    @Override
    public LiveData<List<Hero>> getHeroesList() {
        return heroesLiveData;
    }

    @Override
    public LiveData<Integer> getLiveHeroesCounter() {
        return heroesCounterLiveData;
    }

    @Override
    public boolean addHero(Hero hero) {
        // Set a temporary ID for in-memory storage
        if (hero.getId() == 0) {
            hero.setId(heroList.size() + 1);
        }

        heroList.add(hero);
        heroesLiveData.setValue(new ArrayList<>(heroList));
        heroesCounterLiveData.setValue(heroList.size());
        return true;
    }

    @Override
    public boolean delete(long id) {
        return deleteHero(id);
    }

    @Override
    public boolean deleteHero(long id) {
        for (int i = 0; i < heroList.size(); i++) {
            if (heroList.get(i).getId() == id) {
                heroList.remove(i);
                heroesLiveData.setValue(new ArrayList<>(heroList));
                heroesCounterLiveData.setValue(heroList.size());
                return true;
            }
        }
        return false;
    }

    @Override
    public Hero getHero(long id) {
        for (Hero hero : heroList) {
            if (hero.getId() == id) {
                return hero;
            }
        }
        return null;
    }

    @Override
    public boolean updateHero(long id, Hero updatedHero) {
        for (int i = 0; i < heroList.size(); i++) {
            if (heroList.get(i).getId() == id) {
                Hero hero = heroList.get(i);
                hero.setName(updatedHero.getName());
                hero.setHeroClass(updatedHero.getHeroClass());
                hero.setPowerLevel(updatedHero.getPowerLevel());
                hero.setGuild(updatedHero.getGuild());
                hero.setTank(updatedHero.isTank());
                hero.setHealer(updatedHero.isHealer());
                hero.setDPS(updatedHero.isDPS());
                heroesLiveData.setValue(new ArrayList<>(heroList));
                return true;
            }
        }
        return false;
    }
}