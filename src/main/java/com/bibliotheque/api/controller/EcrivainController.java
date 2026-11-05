package com.bibliotheque.api.controller;

import com.bibliotheque.api.dto.ecrivan.EcrivainDTO;
import com.bibliotheque.api.model.Ecrivain;
import com.bibliotheque.api.service.EcrivainService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/ecrivain")
public class EcrivainController {

    private final EcrivainService service;

    @PostMapping
    public ResponseEntity<EcrivainDTO.PostOutput> createLivre(@Valid @RequestBody EcrivainDTO.PostInput input) {

        EcrivainDTO.PostOutput output =  service.createEcrivain(
                input.getNomEcrivain(),
                input.getPrenomEcrivain(),
                input.getDateNaissanceEcrivain(),
                input.getNationaliteEcrivain(),
                input.getIdentifiantEcrivain(),
                input.getMaisonEdition(),
                input.getType()
        );
        return new ResponseEntity<>(output, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<Ecrivain>> getListEcrivain(
            @RequestParam(required = false) String nationaliteEcrivain,
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {

        Page<Ecrivain> EcrivainPage = service.getListEcrivains(nationaliteEcrivain, pageable);

        return new ResponseEntity<>(EcrivainPage, HttpStatus.OK);
    }

}
