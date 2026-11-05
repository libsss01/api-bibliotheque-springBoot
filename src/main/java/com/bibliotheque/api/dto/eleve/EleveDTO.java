package com.bibliotheque.api.dto.eleve;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.bibliotheque.api.model.ClasseEleve;

import java.time.LocalDate;


public class EleveDTO {
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostInput{

        @NotBlank
        private String nomEleve;
        @NotBlank
        private String prenomEleve;
        @NotNull
        private LocalDate dateNaissanceEleve;
        @NotBlank
        private String nationaliteEleve;
        @NotBlank
        private String identifiantEleve;
        @NotBlank
        private String ecoleEleve;
        @NotNull(message = "La classe est obligatoire")
        private ClasseEleve classeEleve;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostOutput{

        private Long idEleve;

        private String nomEleve;

        private String prenomEleve;

        private LocalDate dateNaissanceEleve;

        private String nationaliteEleve;

        private String identifiantEleve;

        private String ecoleEleve;

        private ClasseEleve classeEleve;

    }
}
