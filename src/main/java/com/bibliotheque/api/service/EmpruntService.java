package com.bibliotheque.api.service;

import com.bibliotheque.api.dto.emprunt.EmpruntDTO;
import com.bibliotheque.api.exception.AgeRequirementNotMetException;
import com.bibliotheque.api.exception.IllegalStatusTransitionException;
import com.bibliotheque.api.exception.OutOfStockException;
import com.bibliotheque.api.exception.ResourceNotFoundException;
import com.bibliotheque.api.model.Eleve;
import com.bibliotheque.api.model.Emprunt;
import com.bibliotheque.api.model.Livre;
import com.bibliotheque.api.repository.EleveRepository;
import com.bibliotheque.api.repository.EmpruntRepository;
import com.bibliotheque.api.repository.LivreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpruntService {

    private final EmpruntRepository empruntRepository;
    private final LivreRepository livreRepository;
    private final EleveRepository eleveRepository;

    public EmpruntDTO.PostOutput createEmprunt(String identifiantEleve,  String referenceLivre) {

        if(identifiantEleve.isEmpty()|| referenceLivre.isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de l'élève ou la référence du livre sont obligatires !");
        }

        Eleve eleve  = eleveRepository.findByIdentifiant(identifiantEleve);
        Livre livre  = livreRepository.findByReference(referenceLivre);


        if(livre == null) {
            throw new ResourceNotFoundException("Ce livre n'est pas enregistré, ", "NOT_FOUND");
        }

        if(eleve == null) {
            throw new ResourceNotFoundException("Cet élève n'est pas enregistré, veuillez l'enregistrer au préalable !", "NOT_FOUND");
        }

        if(livre.getNombreExemplaires() <= 0){
            throw new OutOfStockException("Le stock de ce Livre est pour le moment épuisé !", "OUT_OF_STOCK");
        }

        if(livre.getLimitAge() <= 0  || eleve.getAge() < livre.getLimitAge()){
            throw new AgeRequirementNotMetException("Vous n'êtes pas autorisé à emprunté ce livre !", "BAD_REQUEST");
        }

        livre.setNombreExemplaires(livre.getNombreExemplaires() - 1);




        Emprunt emprunt = Emprunt.builder()
                                 .dateEmprunt(LocalDate.now())
                                 .dateRetour(null)
                                 .retourne(false)
                                 .livre(livre)
                                 .eleve(eleve)
                                 .build();

        emprunt.associerLivre(livre);
        emprunt.associerEleve(eleve);

        empruntRepository.save(emprunt);


        return EmpruntDTO.PostOutput.builder()
                                    .idEmprunt(emprunt.getId())
                                    .dateEmprunt(emprunt.getDateEmprunt())
                                    .dateRetour(emprunt.getDateRetour())
                                    .retourne(emprunt.getRetourne())
                                    .build();

    }

    public Page<Emprunt> getListEmprunts(Boolean retourne, Pageable pageable) {
            if(retourne == null){
                return empruntRepository.findAll(pageable);
            }
            return retourne ? empruntRepository.findByRetourneTrue(true, pageable) : empruntRepository.findByRetourneFalse(false, pageable);
    }

    public EmpruntDTO.PostOutput updateEmprunt(Long idEmprunt) {

        Optional<Emprunt> empruntExistant = empruntRepository.findById(idEmprunt);

        if(empruntExistant.isEmpty()) {
            throw new ResourceNotFoundException("Emprunt inexistant", "NOT_FOUND");
        }

        boolean statutEmprunt = empruntExistant.get().getRetourne();

        if(statutEmprunt) {
            throw new IllegalStatusTransitionException("Ce livre a dejà était retourné !!", "CONFLICT");
        }

        empruntExistant.get().setRetourne(true);
        empruntExistant.get().setDateRetour(LocalDate.now());

        int nombreExemplaires  = empruntExistant.get().getLivre().getNombreExemplaires();

        empruntExistant.get().getLivre().setNombreExemplaires(nombreExemplaires + 1);

        Emprunt emprunt = empruntExistant.get();
        empruntRepository.save(emprunt);

        return EmpruntDTO.PostOutput.builder()
                .idEmprunt(emprunt.getId())
                .dateEmprunt(emprunt.getDateEmprunt())
                .dateRetour(emprunt.getDateRetour())
                .retourne(emprunt.getRetourne())
                .build();

    }
}
