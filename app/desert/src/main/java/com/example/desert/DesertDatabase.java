package com.example.desert;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Desert.class}, version = 1)
public abstract class DesertDatabase extends RoomDatabase {
    public abstract DesertDAO desertDAO();
}