package com.bibliotheque.api.service;
import com.bibliotheque.api.dto.eleve.EleveDTO;
import com.bibliotheque.api.exception.CustomExceptions;
import com.bibliotheque.api.exception.DuplicateResourceException;
import com.bibliotheque.api.model.ClasseEleve;
import com.bibliotheque.api.model.Eleve;
import com.bibliotheque.api.repository.EleveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EleveService {

    private final EleveRepository repository;

    public EleveDTO.PostOutput createEleve(String nom, String prenom, LocalDate dateNaissance, String nationalite, String identifiant, String ecole, ClasseEleve classe) {

        if(nom.isBlank() || prenom.isBlank()|| nationalite.isBlank() || identifiant.isBlank() || ecole.isBlank()){
            throw new CustomExceptions("Données entrées invalides !!");
        }

        if(!isEnumValid(String.valueOf(classe))){
            throw new CustomExceptions("Classe non définit ");
        }

        if(dateNaissance.isAfter(LocalDate.now())){
            throw new CustomExceptions("La date de naissance ne peut pas être antérieur à la date actuelle.");
        }



        if(repository.existsByIdentifiant(identifiant)) {
            throw new DuplicateResourceException("Les informations d'inscriptions sont invalides ou le compte existe deja.", "DUPLICATE");
        }

        Eleve newEleve = Eleve.builder()
                .nom(nom)
                .prenom(prenom)
                .dateNaissance(dateNaissance)
                .nationalite(nationalite)
                .identifiant(identifiant)
                .ecole(ecole)
                .classe(classe)
                .build();

        repository.save(newEleve);

        return EleveDTO.PostOutput.builder()
                .idEleve(newEleve.getId())
                .nomEleve(nom)
                .prenomEleve(prenom)
                .dateNaissanceEleve(dateNaissance)
                .nationaliteEleve(nationalite)
                .identifiantEleve(identifiant)
                .ecoleEleve(ecole)
                .classeEleve(classe)
                .build();
    }


    public Page<Eleve> getListEleve(String ecole, ClasseEleve classe, Pageable pageable) {
        if (classe == null && ecole == null) {
            System.out.println("les 2 nullllll");
            return repository.findAll(pageable);
        }

        else if(ecole == null) {
            System.out.println("ecole nullllllllllll");
            System.out.println(classe);
            return repository.findByClasse(classe,pageable);
        }
        else if(classe == null) {
            System.out.println("classe nullllllllllll");
            System.out.println(ecole);
            return repository.findByEcole(ecole, pageable);
        }

        System.out.println("perfecto");

        return repository.findByClasseAndEcole(classe, ecole,  pageable);

    }



    public static boolean isEnumValid(String classe) {
        try{
            ClasseEleve.valueOf(classe.toUpperCase().trim());
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }


    }
}
