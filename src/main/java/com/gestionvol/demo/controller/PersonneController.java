package com.gestionvol.demo.controller;

import com.gestionvol.demo.Services.PersonneService;
import com.gestionvol.demo.entity.Personne;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/personnes/")
public class PersonneController {

    private final PersonneService personneService;

    public PersonneController(PersonneService personneService) {
        this.personneService = personneService;
    }

    @PostMapping("save")
    public ResponseEntity<Personne> create(@RequestBody Personne personne) {
        Personne saved = personneService.save(personne);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("findAll")
    public List<Personne> list() {
        return personneService.findAll();
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Personne> update(@PathVariable("id") long id,
                                           @RequestBody Personne personne) {

        Personne update = personneService.update(personne, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(update);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable("id") long id) {
        personneService.delete(id);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<Personne> getById(@PathVariable("id") long id) {
        Personne personneFind = personneService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(personneFind);
    }
}
