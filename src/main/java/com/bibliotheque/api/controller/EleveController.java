package com.bibliotheque.api.controller;


import com.bibliotheque.api.dto.eleve.EleveDTO;
import com.bibliotheque.api.model.ClasseEleve;
import com.bibliotheque.api.model.Ecrivain;
import com.bibliotheque.api.model.Eleve;
import com.bibliotheque.api.service.EleveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eleves")
@RequiredArgsConstructor
public class EleveController {

    private final EleveService service;

    @PostMapping
    public ResponseEntity<EleveDTO.PostOutput> createEleve(@Valid @RequestBody EleveDTO.PostInput input) {

        EleveDTO.PostOutput output = service.createEleve(
                input.getNomEleve(),
                input.getPrenomEleve(),
                input.getDateNaissanceEleve(),
                input.getNationaliteEleve(),
                input.getIdentifiantEleve(),
                input.getEcoleEleve(),
                input.getClasseEleve()
        );
        return new ResponseEntity<>(output,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<Eleve>> getListEleve(
            @RequestParam(required = false) String ecoleEleve,
            @RequestParam(required = false) ClasseEleve classeEleve,
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {

        Page<Eleve> ElevePage = service.getListEleve(ecoleEleve, classeEleve, pageable);

        return new ResponseEntity<>(ElevePage, HttpStatus.OK);
    }



}
