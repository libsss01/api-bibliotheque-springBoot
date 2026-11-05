package com.bibliotheque.api.controller;


import com.bibliotheque.api.dto.emprunt.EmpruntDTO;
import com.bibliotheque.api.model.Emprunt;
import com.bibliotheque.api.service.EmpruntService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emprunts")
@RequiredArgsConstructor
public class EmpruntController {

    private final EmpruntService service;


    @PostMapping
    public ResponseEntity<EmpruntDTO.PostOutput> createEmprunt(@RequestBody @Valid EmpruntDTO.PostInput input) {

        EmpruntDTO.PostOutput output = service.createEmprunt(
                input.getIdentifiantEleve(),
                input.getReferenceLivre()
                );

        return new ResponseEntity<>(output, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<Page<Emprunt>> listerEmprunts(
            @RequestParam(required = false) boolean retourne,
            @PageableDefault(size=20, sort = "id") Pageable pageable)
    {
        Page<Emprunt> empruntPage = service.getListEmprunts(retourne, pageable);

        return new ResponseEntity<>(empruntPage, HttpStatus.OK);
    }

    @PatchMapping("{id}/retour")
    public ResponseEntity<EmpruntDTO.PostOutput> updateEmprunt(@PathVariable Long id) {

        EmpruntDTO.PostOutput output = service.updateEmprunt(id);

        return new ResponseEntity<>(output, HttpStatus.OK);
    }

}
