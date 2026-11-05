package com.bibliotheque.api.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;


@MappedSuperclass
@NoArgsConstructor
@Getter
@SuperBuilder
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public abstract class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateNaissance;
    private String nationalite;
    @Column(unique=true, name = "Identifiant")
    private String identifiant;



    public int getAge(){
        return LocalDate.now().getYear() - getDateNaissance().getYear();
    }

}

