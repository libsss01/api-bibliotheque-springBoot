package com.bibliotheque.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@RequiredArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Eleve extends Personne{
    private String ecole;
    @Enumerated(EnumType.STRING)
    private ClasseEleve classe;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "eleve")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private List<Emprunt> emprunts;

}
