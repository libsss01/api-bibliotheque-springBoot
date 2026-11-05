package com.bibliotheque.api.dto.emprunt;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


public class EmpruntDTO {
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostInput{
        @NotBlank
        private String identifiantEleve;
        @NotBlank
        private String referenceLivre;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostOutput{

        private Long idEmprunt;

        private LocalDate dateEmprunt;

        private LocalDate dateRetour;

        private Boolean retourne;

    }
}
