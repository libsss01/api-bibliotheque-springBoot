package com.bibliotheque.api.service;

import com.bibliotheque.api.dto.livre.LivreDTO;
import com.bibliotheque.api.dto.livre.UpdateLivreDTO;
import com.bibliotheque.api.exception.CustomExceptions;
import com.bibliotheque.api.exception.DuplicateResourceException;
import com.bibliotheque.api.exception.ResourceNotFoundException;
import com.bibliotheque.api.model.*;
import com.bibliotheque.api.repository.EcrivainRepository;
import com.bibliotheque.api.repository.EmpruntRepository;
import com.bibliotheque.api.repository.LivreRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Data
public class LivreService {

    private final LivreRepository repository;

    private final EcrivainRepository ecrivainRepository;

    private final EmpruntRepository empruntRepository;

    public LivreDTO.PostOutput createLivre(String reference, String titre, String description, int nombreExemplaires, int limitAge, String identifiantAuteur) {
        System.out.println(titre);
        if(reference.isBlank() || titre.isBlank() || nombreExemplaires < 0 || limitAge < 0) {
            throw new CustomExceptions("Données entrées invalides !");
        }

        System.out.println(ecrivainRepository.existsByIdentifiant(identifiantAuteur));
        if(!ecrivainRepository.existsByIdentifiant(identifiantAuteur)){
            throw new ResourceNotFoundException("L'auteur référencé n'existe pas !", "NOT FOUND");
        }

        if(repository.existsByReference(reference)){
            throw new DuplicateResourceException("Les informations d'inscriptions sont invalides ou le compte existe deja.", "DUPLICATE");
        }

        Ecrivain auteur = ecrivainRepository.getEcrivainByIdentifiant(identifiantAuteur);


        System.out.println(auteur);

        Livre livre = Livre.builder()
                .reference(reference)
                .titre(titre)
                .description(description)
                .nombreExemplaires(nombreExemplaires)
                .limitAge(limitAge)
                .ecrivain(auteur)
                .build();

        livre.associerEcrivain(auteur);

        repository.save(livre);

        return LivreDTO.PostOutput.builder()
                .reference(reference)
                .titre(titre)
                .description(description)
                .nombreExemplaires(nombreExemplaires)
                .limitAge(limitAge)
                .identifiantAuteur(identifiantAuteur)
                .build();
    }

    public Page<Livre> getListLivres(boolean disponibles,String titre, Pageable pageable) {

        if(disponibles && titre != null) {
            return repository.findByTitreIsContainingIgnoreCaseAndNombreExemplairesGreaterThan(titre, 0, pageable);
        }

        if(!disponibles) {
            return repository.findByNombreExemplairesEquals(0, pageable);
        }

        return repository.findAll(pageable);
    }

    public LivreDTO.PostOutput getLivreByReference(String reference) {
        Livre livre = repository.findByReference(reference);
        if(livre == null){
            throw new ResourceNotFoundException("La référence entré n'existe pas !", "NOT FOUND");
        }

        Optional<Emprunt> emprunt = empruntRepository.findFirstByLivreReferenceAndRetourneFalse(reference);
        String idAuteur = livre.getEcrivain().getIdentifiant();

        return LivreDTO.PostOutput.builder()
                .reference(reference)
                .titre(livre.getTitre())
                .description(livre.getDescription())
                .nombreExemplaires(livre.getNombreExemplaires())
                .limitAge(livre.getLimitAge())
                .identifiantAuteur(idAuteur)
                .build();
    }


    public LivreDTO.PostOutput updateLivreByReference(String reference, UpdateLivreDTO.PostInput input) {
        if(reference.isBlank()){
            throw new CustomExceptions("La référence est obligatoire !!");
        }

        Livre livre =  repository.findByReference(reference);

        Ecrivain ecrivain = ecrivainRepository.getEcrivainByIdentifiant(input.getIdentifiantAuteur());


        livre.setTitre(input.getTitre());
        livre.setDescription(input.getDescription());
        livre.setLimitAge(input.getLimitAge());
        livre.setNombreExemplaires(input.getNombreExemplaires());
        livre.setEcrivain(ecrivain);

        repository.save(livre);

        return LivreDTO.PostOutput.builder()
                                    .reference(reference)
                                    .titre(livre.getTitre())
                                    .description(livre.getDescription())
                                    .nombreExemplaires(livre.getNombreExemplaires())
                                    .limitAge(livre.getLimitAge())
                                    .identifiantAuteur(input.getIdentifiantAuteur())
                                    .build();

    }

    @Transactional
    public void deleteLivreByReference(String reference) {
        if(reference.isBlank()){
            throw new CustomExceptions("La référence est obligatoire !");
        }
        Livre livre = repository.findByReference(reference);

        if(livre == null){
            throw new ResourceNotFoundException("Ce livre n'existe pas", "NOT FOUND");
        }
        repository.deleteByReference(reference);

    }


}
