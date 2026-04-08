package com.example.starsgallery.service;

import com.example.starsgallery.beans.Star;
import com.example.starsgallery.dao.IDao;
import com.example.starsgallery.R;

import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {

    private static StarService instanceUnique;
    private List<Star> listeStars;

    private StarService() {
        listeStars = new ArrayList<>();
        remplirListe();
    }

    public static StarService getInstance() {
        if (instanceUnique == null) {
            instanceUnique = new StarService();
        }
        return instanceUnique;
    }

    private void remplirListe() {
        listeStars.add(new Star("Emma Watson", R.drawable.emma_watson, 4.5f));
        listeStars.add(new Star("Scarlett Johansson", R.drawable.scarlett_johansson, 4.8f));
        listeStars.add(new Star("Zendaya", R.drawable.zendaya, 4.7f));
        listeStars.add(new Star("Natalie Portman", R.drawable.natalie_portman, 4.6f));
        listeStars.add(new Star("Angelina Jolie", R.drawable.angelina_jolie, 4.4f));
        listeStars.add(new Star("Margot Robbie", R.drawable.margot_robbie, 4.5f));
        listeStars.add(new Star("Leonardo DiCaprio", R.drawable.leonardo_dicaprio, 4.9f));
        listeStars.add(new Star("Tom Cruise", R.drawable.tom_cruise, 4.3f));
        listeStars.add(new Star("Dwayne Johnson", R.drawable.dwayne_johnson, 4.6f));
        listeStars.add(new Star("Brad Pitt", R.drawable.brad_pitt, 4.5f));
        listeStars.add(new Star("Johnny Depp", R.drawable.johnny_depp, 4.7f));
        listeStars.add(new Star("Robert Downey Jr.", R.drawable.robert_downey_jr, 4.8f));
    }

    @Override
    public boolean creer(Star star) {
        return listeStars.add(star);
    }

    @Override
    public boolean modifier(Star starModifiee) {
        for (int i = 0; i < listeStars.size(); i++) {
            if (listeStars.get(i).getId() == starModifiee.getId()) {
                listeStars.set(i, starModifiee);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean supprimer(Star star) {
        return listeStars.remove(star);
    }

    @Override
    public Star trouverParId(int id) {
        for (Star star : listeStars) {
            if (star.getId() == id) {
                return star;
            }
        }
        return null;
    }

    @Override
    public List<Star> trouverTous() {
        return listeStars;
    }
}