package com.example.starsgallery.beans;

public class Star {
    private static int compteur = 0;
    private int id;
    private String nom;
    private int imageRes;
    private float note;

    public Star(String nom, int imageRes, float note) {
        this.id = ++compteur;
        this.nom = nom;
        this.imageRes = imageRes;
        this.note = note;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getImageRes() { return imageRes; }
    public float getNote() { return note; }

    public void setNom(String nom) { this.nom = nom; }
    public void setImageRes(int imageRes) { this.imageRes = imageRes; }
    public void setNote(float note) { this.note = note; }

    @Override
    public String toString() {
        return nom + " - " + note + " ⭐";
    }
}