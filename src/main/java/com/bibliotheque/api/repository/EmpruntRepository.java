package com.bibliotheque.api.repository;

import com.bibliotheque.api.model.Emprunt;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmpruntRepository extends JpaRepository<Emprunt,Long> {

    Optional<Emprunt> findFirstByLivreReferenceAndRetourneFalse(String reference);

    Page<Emprunt> findByRetourneTrue(boolean b, Pageable pageable);

    Page<Emprunt> findByRetourneFalse(boolean b, Pageable pageable);

}
