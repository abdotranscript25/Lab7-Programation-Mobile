package com.example.starsgallery.dao;

import java.util.List;

public interface IDao<T> {
    boolean creer(T objet);
    boolean modifier(T objet);
    boolean supprimer(T objet);
    T trouverParId(int id);
    List<T> trouverTous();
}