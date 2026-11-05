package com.bibliotheque.api.controller;

import com.bibliotheque.api.dto.livre.LivreDTO;
import com.bibliotheque.api.dto.livre.UpdateLivreDTO;
import com.bibliotheque.api.model.Livre;
import com.bibliotheque.api.service.LivreService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/livres")
@RequiredArgsConstructor
public class LivreController {

   private final LivreService service;

    @PostMapping
    public ResponseEntity<LivreDTO.PostOutput> createLivre(@Valid @RequestBody LivreDTO.PostInput input) {

        LivreDTO.PostOutput output =  service.createLivre(
                input.getReference(),
                input.getTitre(),
                input.getDescription(),
                input.getNombreExemplaires(),
                input.getLimitAge(),
                input.getIdentifiantAuteur()
        );
        return new ResponseEntity<>(output, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<Livre>> listerLivres(
            @RequestParam(required = false) boolean disponibles,
            @RequestParam(required = false) String titre,
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {

        Page<Livre> livrePage = service.getListLivres(disponibles, titre, pageable);

        return new ResponseEntity<>(livrePage, HttpStatus.OK);
    }

    @GetMapping("/{reference}")
    public  ResponseEntity<LivreDTO.PostOutput> getLivreByReference(@PathVariable String reference) {
        LivreDTO.PostOutput output = service.getLivreByReference(reference);
        return new  ResponseEntity<>(output, HttpStatus.OK);
    }

    @PutMapping("/{reference}")
    public ResponseEntity<LivreDTO.PostOutput> updateLivreByReference(@PathVariable String reference, @RequestBody @Valid UpdateLivreDTO.PostInput input) {
        LivreDTO.PostOutput output = service.updateLivreByReference(reference, input);
        return new  ResponseEntity<>(output, HttpStatus.OK);
    }

    @Transactional
    @DeleteMapping("/{reference}")
    public ResponseEntity<Void> deleteLivreByReference(@PathVariable String reference) {
        service.deleteLivreByReference(reference);
        return  ResponseEntity.noContent().build();
    }


}
