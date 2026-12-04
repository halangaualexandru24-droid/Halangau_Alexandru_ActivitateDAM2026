package com.example.desert;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface DesertDAO {

    @Insert
    void insertDesert(Desert desert);

    @Query("SELECT * FROM Desert")
    List<Desert> getAllDeserturi();

    @Query("SELECT * FROM Desert WHERE denumire = :denumireCautata LIMIT 1")
    Desert getDesertByDenumire(String denumireCautata);

    @Update
    void update(Desert desert);

    @Delete
    void delete(Desert desert);
}