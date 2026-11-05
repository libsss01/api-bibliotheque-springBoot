package com.bibliotheque.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

import java.util.ArrayList;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@EqualsAndHashCode
public class Livre{
    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    @Column(unique = true,  nullable = false)
    private String reference;
    private String titre;
    private String description;
    @Check(constraints = "nombreExemplaires >= 0")
    private Integer nombreExemplaires;
    private Integer limitAge;

    @ManyToOne
    @JoinColumn(name = "ecrivain_id")
    private Ecrivain ecrivain;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "livre")
    private List<Emprunt> emprunts;


    public void associerEcrivain(Ecrivain ecrivain) {
        this.ecrivain = ecrivain;
        if (ecrivain != null) {
            if (ecrivain.getLivres() == null) {
                ecrivain.setLivres(new ArrayList<>());
            }
            if (!ecrivain.getLivres().contains(this)) {
                ecrivain.getLivres().add(this);
            }
        }
    }
}
