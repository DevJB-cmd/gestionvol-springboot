package com.gestionvol.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("UTILISATEUR")
public class Utilisateur  extends Personne{
    private String username;
    private String password;
}
