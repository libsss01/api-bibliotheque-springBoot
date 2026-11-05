package com.bibliotheque.api.repository;

import com.bibliotheque.api.model.Livre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivreRepository extends JpaRepository<Livre,Long> {

    boolean existsByReference(String reference);

    Livre findByReference(String reference);

    Page<Livre> findByNombreExemplairesEquals(int nombreExemplaires, Pageable pageable);

    Page<Livre> findByTitreIsContainingIgnoreCaseAndNombreExemplairesGreaterThan(String lowerCase, int i, Pageable pageable);

    void deleteByReference(String reference);
}
