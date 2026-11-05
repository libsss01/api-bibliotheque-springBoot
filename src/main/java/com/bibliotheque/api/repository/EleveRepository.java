package com.bibliotheque.api.repository;

import com.bibliotheque.api.model.ClasseEleve;
import com.bibliotheque.api.model.Eleve;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {

    boolean existsByIdentifiant(String identifiant);

    Eleve findByIdentifiant(String identifiant);

    Page<Eleve> findByEcole(String ecole, Pageable pageable);

    Page<Eleve> findByClasse(ClasseEleve classe, Pageable pageable);

    Page<Eleve> findByClasseAndEcole(ClasseEleve classe, String ecole, Pageable pageable);
}
