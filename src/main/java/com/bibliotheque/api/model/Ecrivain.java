package com.bibliotheque.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
public class Ecrivain extends Personne{
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "ecrivain")
    private List<Livre> livres;
    String maisonEdition;
    String typeEcrivain;


}
