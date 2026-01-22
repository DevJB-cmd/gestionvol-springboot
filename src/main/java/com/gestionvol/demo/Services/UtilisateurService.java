package com.gestionvol.demo.Services;

import com.gestionvol.demo.entity.Utilisateur;

import java.util.List;

public interface UtilisateurService {

    Utilisateur save(Utilisateur utilisateur);

    Utilisateur update(Utilisateur utilisateur, long id);

    List<Utilisateur> findAll();

    void delete(long id);

    Utilisateur findById(long id);
}
