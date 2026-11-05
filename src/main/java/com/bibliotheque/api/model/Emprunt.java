package com.bibliotheque.api.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;


@Entity
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class Emprunt {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateEmprunt;
    @Column(nullable = true)
    private LocalDate dateRetour;
    private Boolean retourne;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livre_id")
    private Livre livre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id")
    @JsonManagedReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Eleve eleve;


    public void associerLivre(Livre livre) {
        this.livre = livre;
        if (livre != null) {
            if (livre.getEmprunts() == null) {
                livre.setEmprunts(new ArrayList<>());
            }
            if (!livre.getEmprunts().contains(this)) {
                livre.getEmprunts().add(this);
            }
        }
    }

    public void associerEleve (Eleve eleve){
            this.eleve = eleve;
            if (eleve != null) {
                if (eleve.getEmprunts() == null) {
                    eleve.setEmprunts(new ArrayList<>());
                }
                if (!eleve.getEmprunts().contains(this)) {
                    eleve.getEmprunts().add(this);
                }
            }


        }

    }