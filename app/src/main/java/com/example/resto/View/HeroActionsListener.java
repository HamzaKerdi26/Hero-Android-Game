package com.example.resto.View;

import com.example.resto.model.Hero;

public interface HeroActionsListener {
    void trainHero(long heroId, String newPowerLevel);
    void showHeroProfile(Hero hero);
    void deleteHero(Hero hero);
    void updateHero(long id);
}