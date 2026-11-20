package com.example.seminar4;

import java.io.Serializable;

public class Haina implements Serializable {

    private String denumire;
    private String marime;
    private double pret;
    private boolean esteDisponibila;
    private boolean esteSustenabila;
    private String gen;
    private float rating;

    public Haina() {
    }

    public Haina(String denumire, String marime, double pret, boolean esteDisponibila, boolean esteSustenabila, String gen, float rating) {
        this.denumire = denumire;
        this.marime = marime;
        this.pret = pret;
        this.esteDisponibila = esteDisponibila;
        this.esteSustenabila = esteSustenabila;
        this.gen = gen;
        this.rating = rating;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getMarime() {
        return marime;
    }

    public void setMarime(String marime) {
        this.marime = marime;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public boolean isEsteDisponibila() {
        return esteDisponibila;
    }

    public void setEsteDisponibila(boolean esteDisponibila) {
        this.esteDisponibila = esteDisponibila;
    }

    public boolean isEsteSustenabila() {
        return esteSustenabila;
    }

    public void setEsteSustenabila(boolean esteSustenabila) {
        this.esteSustenabila = esteSustenabila;
    }

    public String getGen() {
        return gen;
    }

    public void setGen(String gen) {
        this.gen = gen;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return denumire + " | Mărime: " + marime + " | Preț: " + pret + " RON | Stoc: " + (esteDisponibila ? "Da" : "Nu") + " | Gen: " + gen + " | Rating: " + rating + "★";
    }
}
