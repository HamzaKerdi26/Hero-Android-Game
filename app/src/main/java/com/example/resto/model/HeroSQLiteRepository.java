package com.example.resto.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

public class HeroSQLiteRepository implements HeroRepository {

    private static HeroSQLiteRepository instance;
    private final HeroDBHelper dbHelper;
    private final SQLiteDatabase db;
    private final MutableLiveData<List<Hero>> heroesLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Integer> heroesCounterLiveData = new MutableLiveData<>(0);

    private HeroSQLiteRepository(Context context) {
        dbHelper = new HeroDBHelper(context.getApplicationContext());
        db = dbHelper.getWritableDatabase();
        loadAllHeroes();
    }

    public static HeroSQLiteRepository getInstance(Context context) {
        if (instance == null) {
            instance = new HeroSQLiteRepository(context);
        }
        return instance;
    }

    @Override
    public boolean addHero(Hero hero) {
        ContentValues cv = new ContentValues();
        cv.put(HeroDBHelper.COLUMN_NAME, hero.getName());
        cv.put(HeroDBHelper.COLUMN_CLASS, hero.getHeroClass());
        cv.put(HeroDBHelper.COLUMN_POWERLEVEL, hero.getPowerLevel());
        cv.put(HeroDBHelper.COLUMN_GUILD, hero.getGuild());
        cv.put(HeroDBHelper.COLUMN_TANK, hero.isTank() ? 1 : 0);
        cv.put(HeroDBHelper.COLUMN_HEALER, hero.isHealer() ? 1 : 0);
        cv.put(HeroDBHelper.COLUMN_DPS, hero.isDPS() ? 1 : 0);

        long insertedId = db.insert(HeroDBHelper.TABLE_HEROES, null, cv);
        if (insertedId != -1) {
            hero.setId(insertedId);
            List<Hero> current = heroesLiveData.getValue();
            if (current != null) {
                current.add(hero);
                heroesLiveData.setValue(current);
                heroesCounterLiveData.setValue(current.size());
            }
            return true;
        }
        return false;
    }

    @Override
    public Hero getHero(long id) {
        Cursor cursor = db.query(
                HeroDBHelper.TABLE_HEROES,
                null,
                HeroDBHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)},
                null, null, null
        );

        Hero hero = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                hero = cursorToHero(cursor);
            }
            cursor.close();
        }
        return hero;
    }

    private Hero cursorToHero(Cursor cursor) {
        long id = cursor.getLong(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_ID));
        String name = cursor.getString(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_NAME));
        String heroClass = cursor.getString(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_CLASS));
        String powerLevel = cursor.getString(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_POWERLEVEL));
        String guild = cursor.getString(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_GUILD));
        boolean tank = cursor.getInt(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_TANK)) == 1;
        boolean healer = cursor.getInt(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_HEALER)) == 1;
        boolean dps = cursor.getInt(cursor.getColumnIndexOrThrow(HeroDBHelper.COLUMN_DPS)) == 1;

        return new Hero(id, name, heroClass, powerLevel, guild, tank, healer, dps);
    }

    @Override
    public boolean updateHero(long id, Hero updatedHero) {
        ContentValues cv = new ContentValues();
        cv.put(HeroDBHelper.COLUMN_NAME, updatedHero.getName());
        cv.put(HeroDBHelper.COLUMN_CLASS, updatedHero.getHeroClass());
        cv.put(HeroDBHelper.COLUMN_POWERLEVEL, updatedHero.getPowerLevel());
        cv.put(HeroDBHelper.COLUMN_GUILD, updatedHero.getGuild());
        cv.put(HeroDBHelper.COLUMN_TANK, updatedHero.isTank() ? 1 : 0);
        cv.put(HeroDBHelper.COLUMN_HEALER, updatedHero.isHealer() ? 1 : 0);
        cv.put(HeroDBHelper.COLUMN_DPS, updatedHero.isDPS() ? 1 : 0);

        int rows = db.update(HeroDBHelper.TABLE_HEROES, cv,
                HeroDBHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});

        if (rows == 1) {
            List<Hero> current = heroesLiveData.getValue();
            if (current != null) {
                for (int i = 0; i < current.size(); i++) {
                    if (current.get(i).getId() == id) {
                        updatedHero.setId(id);
                        current.set(i, updatedHero);
                        break;
                    }
                }
                heroesLiveData.setValue(current);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean delete(long id) {
        int rows = db.delete(HeroDBHelper.TABLE_HEROES,
                HeroDBHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});

        if (rows == 1) {
            List<Hero> current = heroesLiveData.getValue();
            if (current != null) {
                for (int i = 0; i < current.size(); i++) {
                    if (current.get(i).getId() == id) {
                        current.remove(i);
                        break;
                    }
                }
                heroesLiveData.setValue(current);
                heroesCounterLiveData.setValue(current.size());
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteHero(long id) {
        return delete(id);
    }

    @Override
    public LiveData<List<Hero>> getHeroesList() {
        return heroesLiveData;
    }

    @Override
    public LiveData<Integer> getLiveHeroesCounter() {
        return heroesCounterLiveData;
    }

    private void loadAllHeroes() {
        List<Hero> list = new ArrayList<>();
        Cursor cursor = db.query(HeroDBHelper.TABLE_HEROES,
                null, null, null, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(cursorToHero(cursor));
            }
            cursor.close();
        }
        heroesLiveData.setValue(list);
        heroesCounterLiveData.setValue(list.size());
    }
}