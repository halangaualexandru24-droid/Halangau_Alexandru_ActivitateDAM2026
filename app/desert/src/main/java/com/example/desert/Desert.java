package com.example.desert;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Desert")
public class Desert {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "denumire")
    private String denumire;

    private double calorii;

    public Desert(String denumire, double calorii) {
        this.denumire = denumire;
        this.calorii = calorii;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public double getCalorii() {
        return calorii;
    }

    public void setCalorii(double calorii) {
        this.calorii = calorii;
    }

    @Override
    public String toString() {
        return denumire + "  •  " + calorii + " kcal";
    }
}