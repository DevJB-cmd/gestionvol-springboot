package com.gestionvol.demo.ServicesImp;

import com.gestionvol.demo.Services.PersonneService;
import com.gestionvol.demo.entity.Personne;
import com.gestionvol.demo.repository.PersonneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonneServiceImp implements PersonneService {

    private final PersonneRepository personneRepository;

    public PersonneServiceImp(PersonneRepository personneRepository) {
        this.personneRepository = personneRepository;
    }

    @Override
    public Personne save(Personne personne) {
        return personneRepository.save(personne);
    }

    @Override
    public Personne update(Personne personne, long id) {

        Personne personneFind = personneRepository.findById(id).orElse(null);
        personneFind.setNom(personne.getNom());
        personneFind.setPrenom(personne.getPrenom());
        personneFind.setSexe(personne.getSexe());
        personneFind.setAdresse(personne.getAdresse());
        personneFind.setTelephone(personne.getTelephone());
        personneFind.setEmail(personne.getEmail());

        Personne update = personneRepository.save(personneFind);
        return update;
    }

    @Override
    public List<Personne> findAll() {
        return personneRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Personne personneFind = personneRepository.findById(id).orElse(null);
        personneRepository.deleteById(personneFind.getId());
    }

    @Override
    public Personne findById(long id) {
        Personne personneFind = personneRepository.findById(id).orElse(null);
        return personneFind;
    }
}
