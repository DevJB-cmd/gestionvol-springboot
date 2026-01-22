package com.gestionvol.demo.repository;

import com.gestionvol.demo.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonneRepository extends JpaRepository<Personne, Long> {
}
