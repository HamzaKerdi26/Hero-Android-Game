package com.example.resto.model;

import android.content.Context;

public class HeroFactory {
    public static final String TYPE_MEMORY = "memory";
    public static final String TYPE_SQLITE = "sqlite";
    public static final String DEFAULT_TYPE= TYPE_SQLITE;
    public static HeroRepository getRepository(Context context, String type) {
        if (TYPE_MEMORY.equals(type)) {
            return HeroMemoryRepository.getInstance();//In-memory repository
        } else if (TYPE_SQLITE.equals(type)) {
            return HeroSQLiteRepository.getInstance(context);//SQLite repository
        } else {
            throw new IllegalArgumentException("Unknown repository type");
        }
    }
    public static HeroRepository getDefaultRepository(Context context) {
        return getRepository(context,DEFAULT_TYPE);}
}
