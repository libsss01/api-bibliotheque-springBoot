package com.bibliotheque.api.repository;

import com.bibliotheque.api.model.Ecrivain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EcrivainRepository extends JpaRepository<Ecrivain,Long> {

    boolean existsByIdentifiant(String identifiant);

    Page<Ecrivain> findByNationalite(String nationaliteEcrivain,  Pageable pageable);

    Ecrivain getEcrivainByIdentifiant(String identifiantAuteur);
}
