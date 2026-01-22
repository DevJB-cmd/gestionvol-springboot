package com.gestionvol.demo.Services;

import com.gestionvol.demo.entity.Personne;

import java.util.List;

public interface PersonneService {

    Personne save(Personne personne);

    Personne update(Personne personne, long id);

    List<Personne> findAll();

    void delete(long id);

    Personne findById(long id);
}
