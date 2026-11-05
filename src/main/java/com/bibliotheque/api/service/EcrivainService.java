package com.bibliotheque.api.service;

import com.bibliotheque.api.dto.ecrivan.EcrivainDTO;
import com.bibliotheque.api.exception.CustomExceptions;
import com.bibliotheque.api.exception.DuplicateResourceException;
import com.bibliotheque.api.model.Ecrivain;
import com.bibliotheque.api.repository.EcrivainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;


import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EcrivainService {

    private final EcrivainRepository repository;


    public EcrivainDTO.PostOutput createEcrivain(String nom, String prenom, LocalDate dateNaissance, String nationalite, String identifiant, String maisonEdition, String type) {

        if(nom.isBlank() || prenom.isBlank() || nationalite.isBlank() || identifiant.isBlank() || maisonEdition.isBlank() || type.isBlank()) {
            throw new CustomExceptions("Aucun champ ne doit être vide !");
        }

        if(dateNaissance.isAfter(LocalDate.now())) {
            throw new CustomExceptions("La date de Naissance ne peut pas être antérieur à la date actuelle !");
        }

        if(repository.existsByIdentifiant(identifiant)) {
            throw new DuplicateResourceException("Les informations d'inscriptions sont invalides ou le compte existe deja.", "DUPLICATE");
        }

        Ecrivain newEcrivain = Ecrivain.builder()
                .nom(nom)
                .prenom(prenom)
                .dateNaissance(dateNaissance)
                .nationalite(nationalite)
                .identifiant(identifiant)
                .maisonEdition(maisonEdition)
                .typeEcrivain(type)
                .build();

        repository.save(newEcrivain);

        return EcrivainDTO.PostOutput.builder()
                                     .idEcrvain(newEcrivain.getId())
                                     .nomEcrivain(newEcrivain.getNom())
                                     .prenomEcrivain(newEcrivain.getPrenom())
                                     .dateNaissanceEcrivain(newEcrivain.getDateNaissance())
                                     .nationaliteEcrivain(newEcrivain.getNationalite())
                                     .identifiantEcrivain(newEcrivain.getIdentifiant())
                                     .maisonEdition(newEcrivain.getMaisonEdition())
                                     .type(newEcrivain.getTypeEcrivain())
                                     .build();
    }

    public Page<Ecrivain> getListEcrivains(String nationaliteEcrivain, Pageable pageable) {
        if(!StringUtils.hasText(nationaliteEcrivain)) {
            return repository.findAll(pageable);
        }
        return repository.findByNationalite(nationaliteEcrivain, pageable);
    }
}
