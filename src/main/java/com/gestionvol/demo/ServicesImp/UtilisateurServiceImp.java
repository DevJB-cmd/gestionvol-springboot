package com.gestionvol.demo.ServicesImp;

import com.gestionvol.demo.Services.UtilisateurService;
import com.gestionvol.demo.entity.Utilisateur;
import com.gestionvol.demo.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurServiceImp implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurServiceImp(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public Utilisateur save(Utilisateur utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur update(Utilisateur utilisateur, long id) {

        Utilisateur utilisateurFind = utilisateurRepository.findById(id).orElse(null);
        utilisateurFind.setNom(utilisateur.getNom());
        utilisateurFind.setPrenom(utilisateur.getPrenom());
        utilisateurFind.setSexe(utilisateur.getSexe());
        utilisateurFind.setAdresse(utilisateur.getAdresse());
        utilisateurFind.setTelephone(utilisateur.getTelephone());
        utilisateurFind.setEmail(utilisateur.getEmail());
        utilisateurFind.setUsername(utilisateur.getUsername());
        utilisateurFind.setPassword(utilisateur.getPassword());

        Utilisateur update = utilisateurRepository.save(utilisateurFind);
        return update;
    }

    @Override
    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Utilisateur utilisateurFind = utilisateurRepository.findById(id).orElse(null);
        utilisateurRepository.deleteById(utilisateurFind.getId());
    }

    @Override
    public Utilisateur findById(long id) {
        Utilisateur utilisateurFind = utilisateurRepository.findById(id).orElse(null);
        return utilisateurFind;
    }
}
